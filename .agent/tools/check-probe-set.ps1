<#
.SYNOPSIS
  Fail when the gate's tooling-probe set is incomplete (B5-0244).

.DESCRIPTION
  b5ccg/compile.sh declares its PowerShell probes in TOOL_PROBES and then ran
  them like this:

      for probe in $TOOL_PROBES; do
        [ -f "$probe" ] || continue
        ...
      done
      echo "Tooling probes: $TOOL_PASS passed, $TOOL_FAIL failed"
      if [ "$TOOL_FAIL" -gt 0 ]; then exit 1; fi

  A listed probe whose file was missing was skipped silently, and a probe
  removed from the list was never seen at all. Either way the gate printed
  "Tooling probes: 11 passed, 0 failed" and exited 0. The gate could not tell a
  complete probe run from a silently shrunk one, so a probe could be retired by
  accident and nothing would say so.

  This checker is the invariant that was missing: every declared probe file
  must exist, and the number declared must equal -Expected. compile.sh calls it
  before running any probe, so an incomplete set fails the gate instead of
  passing it. Adding or retiring a probe means updating TOOL_PROBE_EXPECTED in
  compile.sh in the same edit; the message says so.

.PARAMETER ProbeList
  The declared probe paths, space-separated. compile.sh passes $TOOL_PROBES.

.PARAMETER Expected
  The number of probes the gate is supposed to run (TOOL_PROBE_EXPECTED).

.PARAMETER RepoRoot
  Directory the relative probe paths are resolved against. Defaults to the
  current directory. compile.sh runs from b5ccg/, so it passes $PWD.

.PARAMETER Quiet
  Suppress the PASS line.

.EXAMPLE
  PS> .\check-probe-set.ps1 -ProbeList '../.agent/tools/a.ps1 ../.agent/tools/b.ps1' -Expected 2
  PASS: 2 probes declared, all present, equal to the expected 2.

.NOTES
  Exit 0 when the set is complete, 1 when it is not, 2 on bad input.
#>
[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)][string]$ProbeList,
    [Parameter(Mandatory = $true)][int]$Expected,
    [string]$RepoRoot,
    [switch]$Quiet
)

$ErrorActionPreference = 'Stop'

if (-not $RepoRoot) { $RepoRoot = (Get-Location).Path }
if ($Expected -lt 1) {
    Write-Output ("FAIL: -Expected must be at least 1 (got {0}); a gate with no probes cannot guard anything." -f $Expected)
    exit 2
}

$probes = @($ProbeList -split '\s+' | Where-Object { $_ -ne '' })
if ($probes.Count -eq 0) {
    Write-Output 'FAIL: the declared probe list is empty.'
    exit 2
}

$missing = @()
foreach ($p in $probes) {
    $full = if ([System.IO.Path]::IsPathRooted($p)) { $p } else { Join-Path $RepoRoot $p }
    if (-not (Test-Path -LiteralPath $full -PathType Leaf)) { $missing += $p }
}

$problems = @()
if ($missing.Count -gt 0) {
    $problems += ('{0} declared probe file(s) missing from disk: {1}' -f $missing.Count, ($missing -join ', '))
}
if ($probes.Count -ne $Expected) {
    $problems += ('{0} probe(s) declared but {1} expected; update TOOL_PROBE_EXPECTED and this count together' -f $probes.Count, $Expected)
}

if ($problems.Count -gt 0) {
    Write-Output ('FAIL: ' + ($problems -join '; '))
    exit 1
}

if (-not $Quiet) {
    Write-Output ('PASS: {0} probes declared, all present, equal to the expected {0}.' -f $probes.Count)
}
exit 0
