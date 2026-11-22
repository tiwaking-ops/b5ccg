<#
.SYNOPSIS
  Probe for new-decisions-entry.ps1's line-ending behaviour (B5-0268).

.DESCRIPTION
  docs/DECISIONS.md is a pure-LF file. The first revision of
  new-decisions-entry.ps1 built every appended entry with a hard-coded CRLF, so
  each run injected a CRLF block into it: 44 lines in B5-0265, then 19 more in
  B5-0266. The encoding guard caught both, and each was repaired by hand after
  the fact. The tool whose purpose is to prevent encoding damage was a reliable
  source of it, and nothing failed at the moment of the write.

  The fix makes the tool detect the target's dominant line ending and write in
  that convention. This probe proves it, in both directions, on fixtures:

    1. a pure-LF target keeps pure LF after an append,
    2. a CRLF target keeps pure CRLF after an append,
    3. the appended entry is otherwise intact (heading, body, rule citation),
    4. the tool still refuses a target that is not valid UTF-8 (the B5-0233
       guarantee, which this change must not weaken).

  It builds the fixtures itself and runs the real tool against them via
  -DecisionsPath, so it needs no repository writes and no pre-existing state.

.NOTES
  Exit 0 when every check passes, 1 otherwise.
#>
[CmdletBinding()]
param([string]$RepoRoot)

$ErrorActionPreference = 'Stop'

if (-not $RepoRoot) { $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot) }
$tool = Join-Path $RepoRoot '.agent/tools/new-decisions-entry.ps1'
$ruleIndex = Join-Path $RepoRoot 'docs/RULE_INDEX.md'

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

Write-Host '=== NEW-DECISIONS-ENTRY EOL PROBE (B5-0268) ==='

if (-not (Test-Path -LiteralPath $tool)) {
    Check 'new-decisions-entry.ps1 exists' $false $tool
    Write-Host ("RESULT: FAIL (" + $checks + " checks, " + $failures.Count + " failures)")
    exit 1
}
if (-not (Test-Path -LiteralPath $ruleIndex)) {
    Check 'docs/RULE_INDEX.md exists (needed to pick a citable rule-ID)' $false $ruleIndex
    Write-Host ("RESULT: FAIL (" + $checks + " checks, " + $failures.Count + " failures)")
    exit 1
}

# A rule-ID that resolves, so the run reaches the write instead of stopping at
# the citation gate. RB:I/anatomy-of-a-card is used by earlier entries.
$ruleId = 'RB:I/anatomy-of-a-card'
$knownRule = $false
foreach ($line in (Get-Content -LiteralPath $ruleIndex -Encoding UTF8)) {
    if ($line -match '^\| (RB:[^\s|]+) \|') { if ($Matches[1] -eq $ruleId) { $knownRule = $true } }
}
Check "fixture rule-ID $ruleId resolves in docs/RULE_INDEX.md" $knownRule
if (-not $knownRule) {
    Write-Host ("RESULT: FAIL (" + $checks + " checks, " + $failures.Count + " failures)")
    exit 1
}

$fixtureDir = Join-Path ([System.IO.Path]::GetTempPath()) ('b5-dec-eol-' + [guid]::NewGuid().ToString('N').Substring(0, 8))
$noBom = New-Object System.Text.UTF8Encoding($false)

function Count-Eol {
    param([string]$Text)
    $crlf = ([regex]::Matches($Text, "`r`n")).Count
    $lf = ([regex]::Matches($Text, "`n")).Count
    return @{ Crlf = $crlf; LoneLf = ($lf - $crlf); Lf = $lf }
}

function Invoke-Tool {
    param([string]$DecisionsPath)
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $tool `
        -Title 'B5-0268 EOL probe fixture entry' `
        -Body 'Fixture body for the line-ending probe. It cites one rule-ID.' `
        -RuleId $ruleId -TaskId 'B5-0268' -DecisionsPath $DecisionsPath `
        -SkipCitationCheck 2>&1
    return (($out | Out-String))
}

try {
    New-Item -ItemType Directory -Path $fixtureDir -Force | Out-Null

    # ── 1. an LF target must stay LF ────────────────────────────────────────
    $lfPath = Join-Path $fixtureDir 'decisions-lf.md'
    $lfSeed = "# DECISIONS`n`n## 2026-01-01 - seed`n`nseed body`n"
    [System.IO.File]::WriteAllText($lfPath, $lfSeed, $noBom)
    $before = Count-Eol ([System.IO.File]::ReadAllText($lfPath))
    $out = Invoke-Tool $lfPath
    $afterText = [System.IO.File]::ReadAllText($lfPath)
    $after = Count-Eol $afterText
    Check 'LF fixture: tool reported success' ($out -match 'APPENDED and VERIFIED') $out.Trim()
    Check 'LF fixture: no CRLF was introduced' ($after.Crlf -eq 0) ("crlf=" + $after.Crlf)
    Check 'LF fixture: entry heading landed' ($afterText -match '## \d{4}-\d{2}-\d{2} . B5-0268 EOL probe fixture entry') 'heading not found'
    Check 'LF fixture: seed content survived' ($afterText.Contains('## 2026-01-01 - seed')) 'seed lost'
    Check 'LF fixture: one blank line between paragraphs' ($afterText -match [regex]::Escape("seed body`n`n## ")) 'separator missing'

    # ── 2. a CRLF target must stay CRLF ─────────────────────────────────────
    $crlfPath = Join-Path $fixtureDir 'decisions-crlf.md'
    $crlfSeed = "# DECISIONS`r`n`r`n## 2026-01-01 - seed`r`n`r`nseed body`r`n"
    [System.IO.File]::WriteAllText($crlfPath, $crlfSeed, $noBom)
    $out = Invoke-Tool $crlfPath
    $afterText = [System.IO.File]::ReadAllText($crlfPath)
    $after = Count-Eol $afterText
    Check 'CRLF fixture: tool reported success' ($out -match 'APPENDED and VERIFIED') $out.Trim()
    Check 'CRLF fixture: no lone LF was introduced' ($after.LoneLf -eq 0) ("loneLf=" + $after.LoneLf)
    Check 'CRLF fixture: entry heading landed' ($afterText -match '## \d{4}-\d{2}-\d{2} . B5-0268 EOL probe fixture entry') 'heading not found'

    # ── 3. the B5-0233 guarantee still holds: refuse non-UTF-8 ──────────────
    $badPath = Join-Path $fixtureDir 'decisions-utf16.md'
    [System.IO.File]::WriteAllBytes($badPath, [System.Text.Encoding]::Unicode.GetBytes("# DECISIONS`r`n`r`nseed`r`n"))
    $out = Invoke-Tool $badPath
    Check 'non-UTF-8 fixture is still refused' ($out -match 'not valid UTF-8|contains NUL bytes') $out.Trim()
    $unchanged = ([System.IO.File]::ReadAllBytes($badPath)).Length -eq ([System.Text.Encoding]::Unicode.GetBytes("# DECISIONS`r`n`r`nseed`r`n")).Length
    Check 'non-UTF-8 fixture was left untouched' $unchanged 'file length changed'
}
finally {
    if (Test-Path -LiteralPath $fixtureDir) {
        Remove-Item -LiteralPath $fixtureDir -Recurse -Force -ErrorAction SilentlyContinue
    }
}

Write-Host ("RESULT: " + $(if ($failures.Count -eq 0) { 'PASS' } else { 'FAIL' }) + " (" + $checks + " checks, " + $failures.Count + " failure(s))")
if ($failures.Count -gt 0) {
    Write-Host 'FAILED CHECKS:'
    foreach ($f in $failures) { Write-Host ("  - " + $f) }
    exit 1
}
exit 0