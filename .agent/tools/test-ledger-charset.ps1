<#
.SYNOPSIS
  Red-then-green probe for the B5-0288 permitted-character set in lint-ledger.ps1.

.DESCRIPTION
  lint-ledger.ps1 used to police only STRUCTURE: double lead pipe, pipe count,
  malformed id, ids out of order, rows outside the table. It had no notion of
  which characters a ledger line may contain, so a character substitution passed
  it with exit 0.

  The defect that motivated the check (B5-0288) is exactly that shape. Five lines
  of .agent/TASK_LEDGER.md had been corrupted from HEAD:

      (12×2)        ->  (12—2)           U+00D7 -> U+2014
      38 titles × 2 ->  38 titles — 2    U+00D7 -> U+2014
      (≈240× TTL)   ->  (×240— TTL)      U+2248 -> U+00D7, U+00D7 -> U+2014

  Every one of those is valid UTF-8 carrying no mojibake signature, so
  lint-encoding.ps1 and test-encoding-guard.ps1 are both green on it (measured
  2026-11-22: test-encoding-guard.ps1 exits 0 on the corrupted ledger). A closed
  permitted-character set is the only shape that separates a character OUTSIDE the
  ledger's vocabulary from one that is legitimately inside it.

  This probe builds synthetic ledger fixtures and asserts four things:

    C1  a clean fixture passes, including all six legitimate non-ASCII characters
        (U+00A7, U+00D7, U+2013, U+2014, U+2192, U+2248) and a tab
    C2  a fixture carrying U+251C (BOX DRAWINGS LIGHT VERTICAL AND HORIZONTAL) is
        REJECTED and the finding names the code point
    C3  a fixture carrying a C1 control (U+0085, NEL) is REJECTED and the finding
        names the code point
    C4  a fixture that reproduces ONLY the D6 em-dash-for-times-sign substitution
        is ACCEPTED, because both U+2014 and U+00D7 are legitimately permitted

  C4 is the load-bearing case and the one that makes this probe non-vacuous. A
  checker that rejected every non-ASCII character would pass C2 and C3 and fail
  C4; a checker that rejected nothing would pass C1 and C4 and fail C2 and C3.
  Only a checker that admits exactly the measured six passes all four.

  C5 asserts the LIVE ledger is clean, so a future corruption of the shipped file
  fails the gate rather than being discovered by a reader.

. NOTES
  Exit 0 when every check passes, 1 otherwise. Writes only into a temp directory.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$lint = Join-Path $PSScriptRoot 'lint-ledger.ps1'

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

function Invoke-Lint {
    param([string]$Path)
    $old = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $lint -LedgerPath $Path 2>&1
        $code = $LASTEXITCODE
    } finally {
        $ErrorActionPreference = $old
    }
    return [pscustomobject]@{
        Exit = $code
        Text = (($out | ForEach-Object { [string]$_ }) -join ' ')
    }
}

Write-Host '=== LEDGER PERMITTED-CHARACTER PROBE (B5-0288) ==='

if (-not (Test-Path -LiteralPath $lint)) {
    Write-Output ("FAIL: lint-ledger.ps1 not found at {0}" -f $lint)
    exit 1
}

# A synthetic ledger in the shipped shape: 6 columns -> 7 pipes, header opens the
# table, a markdown separator row, ascending ids, and no 'Future' terminator needed.
$header = '| ID | Status | Task | Scope | Claim | Report |'
$sep    = '|------|------|------|-------|--------|--------|'
$nl     = "`r`n"

# Every legitimate non-ASCII character the repaired ledger carries, plus a tab.
$allSix = [string][char]0x00A7 + [char]0x00D7 + [char]0x2013 + [char]0x2014 + [char]0x2192 + [char]0x2248
$cleanRow = '| B5-0001 | OPEN | all six: ' + $allSix + ' and a tab	inside | docs | - | - |'

$fixtureDir = Join-Path ([System.IO.Path]::GetTempPath()) ('b5-0288-' + [guid]::NewGuid().ToString('N').Substring(0, 8))
try {
    New-Item -ItemType Directory -Path $fixtureDir -Force | Out-Null
    $noBom = New-Object System.Text.UTF8Encoding($false)

    function New-Ledger([string]$name, [string[]]$rows) {
        $p = Join-Path $fixtureDir $name
        $text = ($header + $nl + $sep + $nl + ($rows -join $nl) + $nl)
        [System.IO.File]::WriteAllText($p, $text, $noBom)
        return $p
    }

    # --- C1: clean fixture, all six legitimate characters plus a tab ---------
    $p = New-Ledger 'clean.md' @($cleanRow)
    $r = Invoke-Lint -Path $p
    Check 'C1 a clean fixture carrying all six characters and a tab is accepted' `
        ($r.Exit -eq 0) ("exit=" + $r.Exit + " text=" + $r.Text)

    # --- C2: U+251C is outside the vocabulary --------------------------------
    $p = New-Ledger 'box.md' @('| B5-0001 | OPEN | box drawing ' + [char]0x251C + ' here | docs | - | - |')
    $r = Invoke-Lint -Path $p
    Check 'C2 a fixture carrying U+251C is rejected' ($r.Exit -ne 0) ("exit=" + $r.Exit)
    Check 'C2 the U+251C finding names the code point' ($r.Text -match 'U\+251C') $r.Text

    # --- C3: a C1 control is outside the vocabulary --------------------------
    $p = New-Ledger 'c1.md' @('| B5-0001 | OPEN | c1 control ' + [char]0x0085 + ' here | docs | - | - |')
    $r = Invoke-Lint -Path $p
    Check 'C3 a fixture carrying a C1 control (U+0085) is rejected' ($r.Exit -ne 0) ("exit=" + $r.Exit)
    Check 'C3 the C1 finding names the code point' ($r.Text -match 'U\+0085') $r.Text

    # --- C4: the D6 em-dash-for-times-sign substitution must still PASS ------
    # This is the negative control that makes the probe non-vacuous: both U+2014
    # and U+00D7 are legitimately permitted, so a fixture that swaps one for the
    # other is inside the vocabulary and must not be rejected.
    $d6Row = '| B5-0001 | OPEN | acceptance: 24 records (12' + [char]0x2014 + '2) have participation | docs | - | - |'
    $p = New-Ledger 'd6.md' @($d6Row)
    $r = Invoke-Lint -Path $p
    Check 'C4 the D6 em-dash-for-times-sign substitution is NOT rejected' `
        ($r.Exit -eq 0) ("exit=" + $r.Exit + " text=" + $r.Text)

    # --- C5: the live ledger is clean ---------------------------------------
    $live = Join-Path $repoRoot '.agent/TASK_LEDGER.md'
    if (Test-Path -LiteralPath $live) {
        $r = Invoke-Lint -Path $live
        Check 'C5 the live .agent/TASK_LEDGER.md passes the permitted-character check' `
            ($r.Exit -eq 0) ("exit=" + $r.Exit + " text=" + $r.Text)
    } else {
        Check 'C5 the live .agent/TASK_LEDGER.md passes the permitted-character check' $false 'ledger not found'
    }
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