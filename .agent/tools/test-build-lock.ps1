<#
.SYNOPSIS
  B5-0231: the build lock must survive a FAILED acquisition.

.DESCRIPTION
  compile.sh serialises builds with an atomic `mkdir` lock and an EXIT trap.
  The trap used to call `release_lock` unconditionally, so a run that never
  acquired the lock still ran `rm -rf b5ccg_build.lock.dir` on its way out and
  deleted the lock the WINNING run was holding.

  Measured consequence (B5-0231): two compile.sh runs wrote out/ and the shared
  gate ledger at the same time. One run printed 44 gate rows but recorded only
  33, because the other run's `rm -rf` deleted its per-class logs and table, and
  the gate then exited 1 on its own accounting invariant even though every
  class that ran had passed.

  This probe holds the lock the way a live build does, then starts compile.sh
  with B5CCG_LOCK_RETRIES=0 so the acquisition fails immediately instead of
  waiting 60 s, and asserts BOTH halves of the contract:

    1. the competing run refuses to build: non-zero exit, and the message names
       the lock;
    2. the held lock is STILL THERE afterwards.

  Half 2 is the regression test. Under the old release_lock it fails, because
  the loser deleted the winner's lock on exit.

  Safety. The competing run decides it cannot proceed BEFORE it removes or
  writes out/ and before javac runs, so nothing is built and no output
  directory is touched. The lock this probe creates is removed in a finally
  block. If a lock already exists, the probe SKIPS rather than disturbing a
  live build -- holding someone else's lock is exactly the defect it tests for.

  Exits 0 when the contract holds (or when no POSIX shell exists to exercise
  it), 1 when the contract is broken.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$b5       = Join-Path $repoRoot 'b5ccg'
$compile  = Join-Path $b5 'compile.sh'
$lock     = Join-Path $b5 'b5ccg_build.lock.dir'

if (-not (Test-Path -LiteralPath $compile)) {
    Write-Output ("FAIL: compile.sh not found at {0}" -f $compile)
    exit 1
}

# POSIX shell: PATH first, then the Git-for-Windows install. compile.sh is the
# only thing under test here, so a host with no sh has nothing to test.
$sh = $null
$cmd = Get-Command sh -ErrorAction SilentlyContinue
if ($cmd) { $sh = $cmd.Source }
if (-not $sh) {
    $gitSh = 'C:\Program Files\Git\usr\bin\sh.exe'
    if (Test-Path -LiteralPath $gitSh) { $sh = $gitSh }
}
if (-not $sh) {
    Write-Output 'SKIP: no POSIX sh on this host, so the compile.sh lock cannot be exercised.'
    exit 0
}

# Invoke sh the way compile.sh expects to be run: its own directory (which holds
# dirname/sleep) on PATH, and a RELATIVE script name from the b5ccg directory, so
# the script's `cd "$(dirname "$0")"` resolves without MSYS path translation.
$shDir  = Split-Path -Parent $sh
$oldPath = $env:PATH
$env:PATH = $shDir + ';' + $oldPath

if (Test-Path -LiteralPath $lock) {
    Write-Output ("SKIP: {0} already exists; a build is running and this probe will not disturb it." -f $lock)
    exit 0
}

$failures   = @()
$created    = $false
$oldRetries = $env:B5CCG_LOCK_RETRIES
$oldOut     = $env:B5CCG_OUT_DIR

try {
    # Hold the lock exactly as a live build does.
    New-Item -ItemType Directory -Path $lock -Force | Out-Null
    $created = $true

    $env:B5CCG_LOCK_RETRIES = '0'
    $env:B5CCG_OUT_DIR      = 'out_lockprobe'

    # A child's stderr becomes a terminating error under -Stop, which would
    # hide $LASTEXITCODE; relax the preference for this call only.
    $oldPref = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        Push-Location -LiteralPath $b5
        try {
            $out  = & $sh 'compile.sh' 2>&1
            $code = $LASTEXITCODE
        }
        finally { Pop-Location }
    }
    finally {
        $ErrorActionPreference = $oldPref
    }

    $flat = ((($out | ForEach-Object { [string]$_ }) -join ' ') -replace '\s+', ' ')

    if ($code -eq 0) {
        $failures += 'a competing run built while the lock was held (exit 0); the lock is not exclusive'
    }
    if ($flat -notmatch 'Could not acquire build lock') {
        $failures += ("the refusal does not name the lock. Text: {0}" -f $flat.Trim())
    }
    if (-not (Test-Path -LiteralPath $lock)) {
        $failures += 'the FAILED acquisition deleted the lock the other run was holding: release_lock removes a lock it did not create'
    }
}
finally {
    $env:B5CCG_LOCK_RETRIES = $oldRetries
    $env:B5CCG_OUT_DIR      = $oldOut
    $env:PATH               = $oldPath
    if ($created) { Remove-Item -LiteralPath $lock -Recurse -Force -ErrorAction SilentlyContinue }
}

if ($failures.Count -gt 0) {
    Write-Output ("FAIL: {0} problem(s)" -f $failures.Count)
    foreach ($f in $failures) { Write-Output ("  - {0}" -f $f) }
    exit 1
}

Write-Output 'PASS: a failed acquisition refuses to build and leaves the holder lock in place'
exit 0
