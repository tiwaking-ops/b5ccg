<#
.SYNOPSIS
  Fail-proof probe for check-probe-set.ps1 and the gate invariant it enforces (B5-0244).

.DESCRIPTION
  The gate used to skip a missing probe with `[ -f "$probe" ] || continue` and
  exit 0 as long as the probes it did run passed, so it printed
  "Tooling probes: 11 passed, 0 failed" for a set of 12. A completeness check
  that has never been seen to fail proves nothing, so this probe:

    * runs the real checker against the live declared set and requires PASS;
    * removes one entry, over-counts, and points at a missing file three ways,
      requiring a non-zero exit each time;
    * reads b5ccg/compile.sh and requires that it actually calls the checker,
      that the declared count equals TOOL_PROBE_EXPECTED, and that the old
      silent-skip line is gone.

  Cases:
    G   live declared list + live expected count              -> checker PASS
    R1  one entry removed from the list                       -> checker FAIL
    R2  expected count inflated by one                        -> checker FAIL
    R3  an extra, nonexistent probe appended                  -> checker FAIL
    R4  a real entry replaced by a nonexistent path           -> checker FAIL
    S1  compile.sh calls check-probe-set.ps1                  -> true
    S2  live declared count equals TOOL_PROBE_EXPECTED        -> true
    S3  compile.sh no longer silently skips a missing probe   -> true

.NOTES
  Exits 0 when every expectation holds, 1 otherwise. The checker is invoked as
  a real process; nothing outside the checker is written.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$checker = Join-Path $PSScriptRoot 'check-probe-set.ps1'
$compileSh = Join-Path $repoRoot 'b5ccg/compile.sh'
$buildDir = Join-Path $repoRoot 'b5ccg'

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

function Invoke-Checker {
    param([string]$List, [int]$Expected)
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $checker -ProbeList $List -Expected $Expected -RepoRoot $buildDir -Quiet 2>&1
    return [pscustomobject]@{ Exit = $LASTEXITCODE; Output = ($out -join ' | ') }
}

Write-Host '=== PROBE-SET COMPLETENESS PROBE (B5-0244) ==='

if (-not (Test-Path -LiteralPath $compileSh)) {
    Write-Output ("FAIL: compile.sh not found at {0}" -f $compileSh)
    exit 1
}

$text = Get-Content -LiteralPath $compileSh -Raw -Encoding UTF8

$mList = [regex]::Match($text, 'TOOL_PROBES="([^"]*)"')
$mExp = [regex]::Match($text, 'TOOL_PROBE_EXPECTED=(\d+)')
if (-not $mList.Success -or -not $mExp.Success) {
    Write-Output 'FAIL: could not read TOOL_PROBES / TOOL_PROBE_EXPECTED from compile.sh'
    exit 1
}

$live = @($mList.Groups[1].Value -split '\s+' | Where-Object { $_ -ne '' })
$expected = [int]$mExp.Groups[1].Value

# --- G: the live set passes -------------------------------------------------
$g = Invoke-Checker -List ($live -join ' ') -Expected $expected
Check ("G live set of {0} passes (expected {1})" -f $live.Count, $expected) ($g.Exit -eq 0) $g.Output

# --- R1: one entry removed --------------------------------------------------
if ($live.Count -gt 1) {
    $shrunk = @($live | Select-Object -Skip 1)
    $r1 = Invoke-Checker -List ($shrunk -join ' ') -Expected $expected
    Check 'R1 a probe removed from the list is caught' ($r1.Exit -ne 0) ("exit=" + $r1.Exit)
} else {
    Check 'R1 a probe removed from the list is caught' $false 'live list too short to mutate'
}

# --- R2: expected count inflated --------------------------------------------
$r2 = Invoke-Checker -List ($live -join ' ') -Expected ($expected + 1)
Check 'R2 an inflated expected count is caught' ($r2.Exit -ne 0) ("exit=" + $r2.Exit)

# --- R3: extra nonexistent probe --------------------------------------------
$r3 = Invoke-Checker -List (($live + '../.agent/tools/no-such-probe-b50244.ps1') -join ' ') -Expected ($expected + 1)
Check 'R3 a nonexistent probe appended to the list is caught' ($r3.Exit -ne 0) ("exit=" + $r3.Exit)

# --- R4: a real entry replaced by a missing path ----------------------------
if ($live.Count -gt 1) {
    $swapped = @('../.agent/tools/no-such-probe-b50244.ps1') + @($live | Select-Object -Skip 1)
    $r4 = Invoke-Checker -List ($swapped -join ' ') -Expected $expected
    Check 'R4 a missing probe file is caught even at the right count' ($r4.Exit -ne 0) ("exit=" + $r4.Exit)
} else {
    Check 'R4 a missing probe file is caught even at the right count' $false 'live list too short to mutate'
}

# --- S: the gate actually uses the checker ----------------------------------
Check 'S1 compile.sh calls check-probe-set.ps1' ($text.Contains('check-probe-set.ps1'))
Check ("S2 live declared count {0} equals TOOL_PROBE_EXPECTED {1}" -f $live.Count, $expected) ($live.Count -eq $expected) 'a probe was added or retired without updating TOOL_PROBE_EXPECTED'

$silentSkip = '[ -f "$probe" ] || continue'
Check 'S3 the silent missing-probe skip is gone from compile.sh' (-not $text.Contains($silentSkip)) 'the old skip line is still present'

Write-Host ("RESULT: " + $(if ($failures.Count -eq 0) { 'PASS' } else { 'FAIL' }) + " (" + $checks + " checks, " + $failures.Count + " failure(s))")
if ($failures.Count -gt 0) {
    Write-Host 'FAILED CHECKS:'
    foreach ($f in $failures) { Write-Host ("  - " + $f) }
    exit 1
}
exit 0
