<#
.SYNOPSIS
  Proposal/ledger partition checker (B5-0233).

.DESCRIPTION
  The starter-deck proposal states sets. A set stated in prose goes stale the
  moment the data underneath it moves, and nothing noticed when it did: the
  proposal said 102 transcription ids while the ledger encoded the live 91, and
  both documents were "checked" by a green compile.

  This tool recomputes the proposal's sets from live data and compares them with
  the text and with the ledger:

    A  = starter-deck ids with no scan-data.json record
    B  = starter ids that are behaviour-bearing (census class not VANILLA or
         TRAIT_ONLY) and not yet covered

  Checks:
    P1  Appendix A set equals computed A
    P2  Appendix B set equals computed B
    P3  every Appendix B row's census class matches the census
    P4  Appendix A heading count equals |A|
    P5  Appendix B heading count equals |B|
    P6  section 4.1 union equals Appendix A
    P7  no id appears in two section 4.1 rows
    P8  each section 4.1 row's stated count equals its id count
    P9  no section 4.1 row exceeds 15 ids
    P10 each live section 4.1 row equals its ledger row's id set
    P11 the ledger implementation rows union to Appendix B

.PARAMETER RepoRoot
  Repository root. Defaults to the grandparent of this script's directory.

.PARAMETER ProposalPath
  Proposal to check. Defaults to the starter-deck proposal.

.PARAMETER LedgerPath
  Ledger to check. Defaults to <RepoRoot>/.agent/TASK_LEDGER.md.

.EXAMPLE
  PS> .\check-proposal-partition.ps1
  PASS  P1 Appendix A equals computed A (91)
  ...
  PASS: 11 checks, no failures.

.NOTES
  Exit 0 when every check passes, 1 otherwise, 2 when an input is missing.
#>
[CmdletBinding()]
param(
    [string]$RepoRoot,
    [string]$ProposalPath,
    [string]$LedgerPath,
    [switch]$Quiet
)

$ErrorActionPreference = 'Stop'

if (-not $RepoRoot) { $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot) }
if (-not $ProposalPath) { $ProposalPath = Join-Path $RepoRoot 'docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md' }
if (-not $LedgerPath) { $LedgerPath = Join-Path $RepoRoot '.agent/TASK_LEDGER.md' }

foreach ($p in @($ProposalPath, $LedgerPath)) {
    if (-not (Test-Path -LiteralPath $p)) {
        Write-Output ("FAIL: input not found: {0}" -f $p)
        exit 2
    }
}

$failures = @()
$checks = 0

function Check {
    param([string]$What, [bool]$Ok, [string]$Detail = '')
    $script:checks++
    if ($Ok) {
        Write-Output ("PASS  " + $What)
    } else {
        $script:failures += $What
        Write-Output ("FAIL  " + $What + $(if ($Detail) { " - " + $Detail } else { '' }))
    }
}

function Read-JsonFile {
    param([string]$Path)
    return Get-Content -LiteralPath $Path -Raw -Encoding UTF8 | ConvertFrom-Json
}

function Names-Of {
    param($Object)
    return @($Object.PSObject.Properties | ForEach-Object { $_.Name })
}

function Diff-Set {
    param([string[]]$Left, [string[]]$Right)
    $l = @{}; foreach ($x in $Left) { $l[$x] = $true }
    $r = @{}; foreach ($x in $Right) { $r[$x] = $true }
    $onlyLeft = @($l.Keys | Where-Object { -not $r.ContainsKey($_) } | Sort-Object)
    $onlyRight = @($r.Keys | Where-Object { -not $l.ContainsKey($_) } | Sort-Object)
    return [pscustomobject]@{ OnlyLeft = $onlyLeft; OnlyRight = $onlyRight }
}

function Format-Diff {
    param($Diff)
    $parts = @()
    if ($Diff.OnlyLeft.Count -gt 0) { $parts += ('text-only: ' + (($Diff.OnlyLeft | Select-Object -First 6) -join ', ')) }
    if ($Diff.OnlyRight.Count -gt 0) { $parts += ('data-only: ' + (($Diff.OnlyRight | Select-Object -First 6) -join ', ')) }
    return ($parts -join '; ')
}

# ---------------------------------------------------------------- live data --
$starterRows = Read-JsonFile (Join-Path $RepoRoot 'b5ccg/resources/decks/premiere-starter-decks.json')
$starterIds = @($starterRows | ForEach-Object { $_.id } | Sort-Object -Unique)
if ($starterIds.Count -eq 0) { Write-Output 'FAIL: starter deck roster is empty'; exit 2 }

$scan = Read-JsonFile (Join-Path $RepoRoot 'scan-data.json')
$scanIds = @{}
foreach ($n in (Names-Of $scan)) { $scanIds[$n] = $true }

$census = Read-JsonFile (Join-Path $RepoRoot 'b5ccg/resources/census/effect-census.json')
$censusRecords = @($census.records)
$prem = Read-JsonFile (Join-Path $RepoRoot 'b5ccg/resources/cards/premiere.json')
$premCards = @($prem.cards)
$titleById = @{}
foreach ($c in $premCards) { $titleById[$c.id] = $c.title }

$recordByTitle = @{}
foreach ($r in $censusRecords) {
    if (-not $recordByTitle.ContainsKey($r.title)) { $recordByTitle[$r.title] = $r }
}

$trivial = @{ 'VANILLA' = $true; 'TRAIT_ONLY' = $true }
function Get-Record {
    param([string]$Id)
    $t = $titleById[$Id]
    if (-not $t) { return $null }
    if (-not $recordByTitle.ContainsKey($t)) { return $null }
    return $recordByTitle[$t]
}

$setA = @($starterIds | Where-Object { -not $scanIds.ContainsKey($_) })
$setB = @($starterIds | Where-Object {
    $rec = Get-Record $_
    if ($null -eq $rec) { return $false }
    (-not $trivial.ContainsKey($rec.class)) -and (-not $rec.covered)
})

# ----------------------------------------------------------------- proposal --
$text = Get-Content -LiteralPath $ProposalPath -Raw -Encoding UTF8
$iA = $text.IndexOf('## Appendix A')
$iB = $text.IndexOf('## Appendix B')
$iEnd = $text.IndexOf('End of proposal')
if ($iA -lt 0 -or $iB -lt 0 -or $iB -lt $iA) {
    Write-Output 'FAIL: proposal is missing Appendix A or Appendix B'
    exit 2
}
if ($iEnd -lt 0) { $iEnd = $text.Length }
$partA = $text.Substring($iA, $iB - $iA)
$partB = $text.Substring($iB, $iEnd - $iB)

$textA = @([regex]::Matches($partA, '(?m)^\|\s*`([a-z0-9_]+)`\s*\|') | ForEach-Object { $_.Groups[1].Value })
$textB = @{}
$classMismatch = @()
foreach ($m in [regex]::Matches($partB, '(?m)^\|\s*`([a-z0-9_]+)`\s*\|\s*([^|\r\n]*?)\s*\|\s*([A-Z_]+)\s*\|')) {
    $id = $m.Groups[1].Value
    $cls = $m.Groups[3].Value
    $textB[$id] = $true
    $rec = Get-Record $id
    if ($null -eq $rec -or $rec.class -ne $cls) {
        $actual = if ($null -eq $rec) { 'no census record' } else { $rec.class }
        $classMismatch += ("{0}: text={1} census={2}" -f $id, $cls, $actual)
    }
}

$textBIds = @($textB.Keys | Sort-Object)

$headA = [regex]::Match($partA, '## Appendix A[^\r\n]*\((\d+)\)')
$headB = [regex]::Match($partB, '## Appendix B[^\r\n]*\((\d+)\)')

# ------------------------------------------------------------------ section 4.1
$i41 = $text.IndexOf('### 4.1')
$i41end = if ($i41 -ge 0) { $text.IndexOf("`r`n## ", $i41) } else { -1 }
$part41 = if ($i41 -ge 0 -and $i41end -gt $i41) { $text.Substring($i41, $i41end - $i41) } else { '' }
if ($i41 -lt 0) { Write-Output 'FAIL: proposal has no section 4.1 batch partition'; exit 2 }

$tableRows = [ordered]@{}
foreach ($m in [regex]::Matches($part41, '(?m)^\|\s*(B5-\d{4})\s*\|([^|]*)\|([^|]*)\|([^\r\n]*)\|')) {
    $tid = $m.Groups[1].Value
    $countText = $m.Groups[3].Value.Trim()
    $ids = @([regex]::Matches($m.Groups[4].Value, '`([a-z0-9_]+)`') | ForEach-Object { $_.Groups[1].Value })
    $tableRows[$tid] = [pscustomobject]@{ Count = $countText; Ids = $ids }
}

$union = New-Object System.Collections.Generic.List[string]
foreach ($k in $tableRows.Keys) { foreach ($i in $tableRows[$k].Ids) { $union.Add($i) } }
$unionArr = @($union | Sort-Object)
$unionUnique = @($union | Sort-Object -Unique)

# --------------------------------------------------------------------- ledger
$ledgerText = Get-Content -LiteralPath $LedgerPath -Raw -Encoding UTF8
$ledger = @{}
foreach ($line in ($ledgerText -split "`r?`n")) {
    if ($line -match '^\| (B5-\d{4}) \|') {
        $cells = $line.Split('|')
        if ($cells.Count -lt 7) { continue }
        $ledger[$Matches[1]] = [pscustomobject]@{
            Status = $cells[2].Trim()
            Task   = $cells[3]
            Claim  = $cells[5].Trim()
        }
    }
}

$idPattern = '\b((?:aftermath|agenda|char|conf|enh|event|fleet|group|loc|mark|state)_[a-z0-9_]+)\b'
function Get-LedgerIds {
    param([string]$TaskId)
    if (-not $ledger.ContainsKey($TaskId)) { return @() }
    $task = $ledger[$TaskId].Task
    if ($task -match 'MERGED INTO PRIMARY BATCHES') { return @() }
    return @([regex]::Matches($task, $idPattern) | ForEach-Object { $_.Groups[1].Value } | Sort-Object -Unique)
}

# --------------------------------------------------------------------- checks
Write-Output '=== PROPOSAL PARTITION CHECK (B5-0233) ==='
Write-Output ("live: starters={0} A={1} B={2} overlap={3}" -f $starterIds.Count, $setA.Count, $setB.Count, (@($setA | Where-Object { $setB -contains $_ })).Count)
Write-Output ''

$d1 = Diff-Set -Left $textA -Right $setA
Check ('P1 Appendix A equals computed A ({0})' -f $setA.Count) ($d1.OnlyLeft.Count -eq 0 -and $d1.OnlyRight.Count -eq 0 -and $textA.Count -eq $setA.Count) (Format-Diff $d1)

$d2 = Diff-Set -Left $textBIds -Right $setB
Check ('P2 Appendix B equals computed B ({0})' -f $setB.Count) ($d2.OnlyLeft.Count -eq 0 -and $d2.OnlyRight.Count -eq 0 -and $textBIds.Count -eq $setB.Count) (Format-Diff $d2)

Check 'P3 every Appendix B census class matches the census' ($classMismatch.Count -eq 0) (($classMismatch | Select-Object -First 6) -join '; ')

Check ('P4 Appendix A heading states {0}' -f $setA.Count) ($headA.Success -and [int]$headA.Groups[1].Value -eq $setA.Count) $(if ($headA.Success) { 'heading says ' + $headA.Groups[1].Value } else { 'no count in heading' })
Check ('P5 Appendix B heading states {0}' -f $setB.Count) ($headB.Success -and [int]$headB.Groups[1].Value -eq $setB.Count) $(if ($headB.Success) { 'heading says ' + $headB.Groups[1].Value } else { 'no count in heading' })

$d6 = Diff-Set -Left $unionUnique -Right $textA
Check ('P6 section 4.1 union equals Appendix A ({0})' -f $textA.Count) ($d6.OnlyLeft.Count -eq 0 -and $d6.OnlyRight.Count -eq 0) (Format-Diff $d6)

Check 'P7 no id appears in two section 4.1 rows' ($unionArr.Count -eq $unionUnique.Count) ("{0} ids, {1} unique" -f $unionArr.Count, $unionUnique.Count)

$countBad = @()
foreach ($k in $tableRows.Keys) {
    $c = $tableRows[$k].Count
    if ($c -ne '' -and [int]$c -ne $tableRows[$k].Ids.Count) {
        $countBad += ("{0}: says {1}, lists {2}" -f $k, $c, $tableRows[$k].Ids.Count)
    }
}
Check 'P8 every section 4.1 row count equals its id count' ($countBad.Count -eq 0) (($countBad | Select-Object -First 6) -join '; ')

$over = @($tableRows.Keys | Where-Object { $tableRows[$_].Ids.Count -gt 15 })
Check 'P9 no section 4.1 row exceeds 15 ids' ($over.Count -eq 0) ($over -join ', ')

$mismatch = @()
foreach ($k in $tableRows.Keys) {
    $want = @($tableRows[$k].Ids | Sort-Object -Unique)
    if ($want.Count -eq 0) { continue }
    if (-not $ledger.ContainsKey($k)) { $mismatch += ("{0}: no ledger row" -f $k); continue }
    $have = Get-LedgerIds $k
    $d = Diff-Set -Left $want -Right $have
    if ($d.OnlyLeft.Count -gt 0 -or $d.OnlyRight.Count -gt 0) {
        $mismatch += ("{0}: {1}" -f $k, (Format-Diff $d))
    }
}
Check 'P10 every section 4.1 row equals its ledger row' ($mismatch.Count -eq 0) (($mismatch | Select-Object -First 6) -join '; ')

$implIds = New-Object System.Collections.Generic.List[string]
foreach ($k in $ledger.Keys) {
    if ($ledger[$k].Task -match 'Appendix B') {
        foreach ($i in (Get-LedgerIds $k)) { $implIds.Add($i) }
    }
}
$d11 = Diff-Set -Left @($implIds | Sort-Object -Unique) -Right $setB
Check ('P11 ledger implementation rows union to Appendix B ({0})' -f $setB.Count) ($d11.OnlyLeft.Count -eq 0 -and $d11.OnlyRight.Count -eq 0) (Format-Diff $d11)

Write-Output ''
if ($failures.Count -eq 0) {
    Write-Output ("PASS: {0} checks, no failures." -f $checks)
    exit 0
}
Write-Output ("FAIL: {0} of {1} checks failed." -f $failures.Count, $checks)
foreach ($f in $failures) { Write-Output ("  - " + $f) }
exit 1
