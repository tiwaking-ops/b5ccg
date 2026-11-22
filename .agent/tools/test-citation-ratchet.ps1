<#
.SYNOPSIS
  Citation ratchet: unresolved rule citations may not grow (B5-0233).

.DESCRIPTION
  check-citations.ps1 already fails on an unresolvable `RB:` citation, but it
  fails the same way whether the file holds 18 of them (all historical) or 19
  (one added today). With 18 pre-existing failures in the tree, "the checker
  fails" stopped carrying information, which is how seven invented citations
  survived inside the 2026-11-05 DECISIONS entry - and, until the encoding was
  fixed, could not even be seen by the checker.

  This ratchet compares the current failures against .agent/CITATION_BASELINE.txt:

    * the total may not exceed the baseline count, and
    * every current file|ref pair must already appear in the baseline, so
      fixing one and breaking another cannot keep the total level.

  It also requires the files the repair added - docs/CENSUS_TO_RULE_MAP.md and
  the starter-deck proposal - to hold zero unresolved citations, because a new
  file has no history to excuse it.

.EXAMPLE
  PS> .\test-citation-ratchet.ps1
  PASS  count 18 does not exceed the baseline of 18
  PASS  every current citation is a known baseline citation
  PASS  docs/CENSUS_TO_RULE_MAP.md has no unresolved citations
  RESULT: PASS (4 checks, 0 failure(s))

.NOTES
  Exit 0 when the ratchet holds, 1 otherwise, 2 when the baseline is missing.
#>
[CmdletBinding()]
param(
    [string]$RepoRoot,
    [string]$BaselinePath
)

$ErrorActionPreference = 'Stop'

if (-not $RepoRoot) { $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot) }
if (-not $BaselinePath) { $BaselinePath = Join-Path $RepoRoot '.agent/CITATION_BASELINE.txt' }

$checker = Join-Path $RepoRoot '.agent/tools/check-citations.ps1'
if (-not (Test-Path -LiteralPath $BaselinePath)) {
    Write-Output ("FAIL: citation baseline not found: {0}" -f $BaselinePath)
    exit 2
}

$failures = @()
$checks = 0

function Check {
    param([string]$What, [bool]$Ok, [string]$Detail = '')
    $script:checks++
    if ($Ok) {
        Write-Host ("PASS  " + $What)
    } else {
        $script:failures += $What
        Write-Host ("FAIL  " + $What + $(if ($Detail) { " - " + $Detail } else { '' }))
    }
}

function Get-CitationReport {
    param([string[]]$Source)

    $argv = @()
    if ($Source) { $argv += @('-Source') + $Source }
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $checker @argv 2>&1
    $text = $out -join "`n"

    $pairs = New-Object System.Collections.Generic.List[string]
    $cur = $null
    foreach ($line in ($text -split "`n")) {
        $m = [regex]::Match($line, '^\s{2}(\S+\.md):(\d+)\s*$')
        if ($m.Success) { $cur = $m.Groups[1].Value; continue }
        $m = [regex]::Match($line, '^\s+ref\s+:\s+(RB:\S+)\s*$')
        if ($m.Success -and $cur) { $pairs.Add(($cur + '|' + $m.Groups[1].Value)) }
    }

    $m = [regex]::Match($text, '\[WP-18b\] unresolved RB: refs: (\d+)')
    $count = if ($m.Success) { [int]$m.Groups[1].Value } else { $pairs.Count }

    return [pscustomobject]@{ Count = $count; Pairs = @($pairs) }
}

# ------------------------------------------------------------------ baseline --
function Read-Baseline {
    param([string]$Path)
    $count = -1
    $pairs = @{}
    foreach ($line in (Get-Content -LiteralPath $Path -Encoding UTF8)) {
        $t = $line.Trim()
        if (-not $t -or $t.StartsWith('#')) { continue }
        if ($t -match '^count\|(\d+)$') { $count = [int]$Matches[1]; continue }
        if ($t -match '^(\S+\|RB:\S+)$') {
            if ($pairs.ContainsKey($Matches[1])) { $pairs[$Matches[1]]++ } else { $pairs[$Matches[1]] = 1 }
        }
    }
    return [pscustomobject]@{ Count = $count; Pairs = $pairs }
}

# Returns the breaches of the ratchet, so the same comparison can be run against
# a known-bad baseline below rather than trusted.
function Compare-Ratchet {
    param($Report, $Baseline)
    $breaches = New-Object System.Collections.Generic.List[string]
    if ($Report.Count -gt $Baseline.Count) {
        $breaches.Add(("count {0} exceeds baseline {1}" -f $Report.Count, $Baseline.Count))
    }
    $current = @{}
    foreach ($p in $Report.Pairs) { if ($current.ContainsKey($p)) { $current[$p]++ } else { $current[$p] = 1 } }
    foreach ($p in $current.Keys) {
        if (-not $Baseline.Pairs.ContainsKey($p)) { $breaches.Add(("new citation not in baseline: {0}" -f $p)) }
    }
    return ,$breaches
}

function Get-FixedPairs {
    param($Report, $Baseline)
    $current = @{}
    foreach ($p in $Report.Pairs) { if ($current.ContainsKey($p)) { $current[$p]++ } else { $current[$p] = 1 } }
    return @($Baseline.Pairs.Keys | Where-Object { -not $current.ContainsKey($_) } | Sort-Object)
}

$baseline = Read-Baseline -Path $BaselinePath
if ($baseline.Count -lt 0) {
    Write-Output 'FAIL: baseline has no count line'
    exit 2
}

Write-Host '=== CITATION RATCHET (B5-0233) ==='

$report = Get-CitationReport
$breaches = Compare-Ratchet -Report $report -Baseline $baseline
Check ("unresolved count {0} does not exceed the baseline of {1}" -f $report.Count, $baseline.Count) ($breaches.Count -eq 0) (($breaches | Select-Object -First 5) -join '; ')

$fixed = Get-FixedPairs -Report $report -Baseline $baseline
if ($fixed.Count -gt 0) {
    Write-Host ("INFO  {0} baseline citation(s) no longer unresolved; lower the count in CITATION_BASELINE.txt: {1}" -f $fixed.Count, (($fixed | Select-Object -First 6) -join ', '))
}

# The ratchet has to be able to fire. Feed it a baseline that claims zero
# historical failures and a synthetic report that still carries one bad
# citation, and require it to call that a breach.
#
# The synthetic report matters: until the tree reached 0 (2026-11-06, B5-0234)
# this check fed the *live* report in, so the probe only proved itself while the
# tree was still red -- reaching zero turned the self-test into a false FAIL.
# The comparison is now exercised against a report built here, so the probe
# holds whether the tree has failures or not.
$strict = [pscustomobject]@{ Count = 0; Pairs = @{} }
$synthetic = [pscustomobject]@{ Count = 1; Pairs = @('docs/DECISIONS.md|RB:IX/synthetic-not-a-real-id') }
$selfTest = Compare-Ratchet -Report $synthetic -Baseline $strict
Check 'self-test: a zero-count baseline is reported as breached' ($selfTest.Count -gt 0) 'the comparison produced no breach for a report holding an unknown citation'

# ------------------------------------------------- new files have no history --
$fresh = @('docs/CENSUS_TO_RULE_MAP.md',
           'docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md')
foreach ($rel in $fresh) {
    if (-not (Test-Path -LiteralPath (Join-Path $RepoRoot ($rel -replace '/', '\')))) {
        Check ("$rel exists") $false 'file not found'
        continue
    }
    $r = Get-CitationReport -Source @($rel)
    Check ("$rel has no unresolved citations") ($r.Count -eq 0) (($r.Pairs | Select-Object -First 5) -join ', ')
    if ($rel -eq 'docs/CENSUS_TO_RULE_MAP.md') {
        # A map with no citations would pass the line above by being empty.
        $text = Get-Content -LiteralPath (Join-Path $RepoRoot ($rel -replace '/', '\')) -Raw -Encoding UTF8
        $cited = @([regex]::Matches($text, 'RB:[A-Za-z]+/[a-z0-9-]+') | ForEach-Object { $_.Value })
        Check ("$rel actually cites rule IDs ({0})" -f $cited.Count) ($cited.Count -ge 8)
    }
}

Write-Host ("RESULT: " + $(if ($failures.Count -eq 0) { 'PASS' } else { 'FAIL' }) + " (" + $checks + " checks, " + $failures.Count + " failure(s))")
if ($failures.Count -gt 0) {
    Write-Host 'FAILED CHECKS:'
    foreach ($f in $failures) { Write-Host ("  - " + $f) }
    exit 1
}
exit 0
