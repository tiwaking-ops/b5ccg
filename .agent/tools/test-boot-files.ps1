<#
.SYNOPSIS
  B5-0106: gate probe for the fleet operating files the fork left behind.

.DESCRIPTION
  Verifies that the files this fork was missing are present, that the bare-
  cmdlet detector works on the required targets, and that the run-queue prompt
  no longer points at the non-existent AGENT_LOOP.md.

  Exit 0 = all checks pass. Exit 1 = any check fails.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'
$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)

$fail = @()
function Fail($msg) { $fail += $msg; Write-Host "[FAIL] $msg" }

# 1. Required files exist
$detector = Join-Path $repoRoot '.agent/tools/detect-bare-powershell-cmdlet.ps1'
$claimsReadme = Join-Path $repoRoot '.agent/CLAIMS/README.md'
if (-not (Test-Path -LiteralPath $detector)) { Fail 'missing .agent/tools/detect-bare-powershell-cmdlet.ps1' }
if (-not (Test-Path -LiteralPath $claimsReadme)) { Fail 'missing .agent/CLAIMS/README.md' }

# 2. Detector passes on .agent and on .agent/CARD-TEXT/README.md
if (Test-Path -LiteralPath $detector) {
    & powershell -NoProfile -ExecutionPolicy Bypass -File $detector | Out-Null
    if ($LASTEXITCODE -ne 0) { Fail "detect-bare-powershell-cmdlet.ps1 exited $LASTEXITCODE on default root" }

    & powershell -NoProfile -ExecutionPolicy Bypass -File $detector -Root (Join-Path $repoRoot '.agent/CARD-TEXT') | Out-Null
    if ($LASTEXITCODE -ne 0) { Fail "detect-bare-powershell-cmdlet.ps1 exited $LASTEXITCODE on .agent/CARD-TEXT" }

    & powershell -NoProfile -ExecutionPolicy Bypass -File $detector -SelfTest | Out-Null
    if ($LASTEXITCODE -ne 0) { Fail "detect-bare-powershell-cmdlet.ps1 -SelfTest exited $LASTEXITCODE" }
}

# 3. run-queue prompts must not reference AGENT_LOOP.md
$rq = Join-Path $repoRoot '.agent/run-queue.ps1'
if (Test-Path -LiteralPath $rq) {
    $rqText = [IO.File]::ReadAllText($rq, [System.Text.Encoding]::UTF8)
    if ($rqText -match 'AGENT_LOOP') { Fail 'run-queue.ps1 still references AGENT_LOOP.md' }
}

# 4. CLAIMS/README.md states the claim contract the tools implement
if (Test-Path -LiteralPath $claimsReadme) {
    $crText = [IO.File]::ReadAllText($claimsReadme, [System.Text.Encoding]::UTF8)
    if ($crText -notmatch 'new-claim\.ps1') { Fail 'CLAIMS/README.md does not reference new-claim.ps1' }
    if ($crText -notmatch 'three-signal') { Fail 'CLAIMS/README.md does not state the three-signal rule' }
}

if ($fail.Count -gt 0) {
    Write-Host "FAILED $($fail.Count) check(s)"
    exit 1
}
Write-Host "PASS: boot files present, detector clean on .agent and .agent/CARD-TEXT, run-queue points to existing docs"
exit 0
