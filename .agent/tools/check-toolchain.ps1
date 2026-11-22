<#
.SYNOPSIS
  B5-0117: JDK PATH preflight for the b5ccg cold-boot sequence.

.DESCRIPTION
  `compile.bat` / `compile.sh` call bare `javac` from PATH and do NOT read
  JAVA_HOME (owner-ruling in the B5-0019 entry: "Correct the text only"). The
  host default PATH leads with JDK 8 (1.8.0_292), which rejects --release and is
  a stop condition per 00_BOOT step 2. A staged JDK 25 lives at
  b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1 and accepts --release 8, but only when
  FIRST on PATH. This tool reports which javac would build the project and, if
  it is JDK 8, prints the exact PATH prepend command. It never edits compile.sh
  or 00_BOOT (out of scope).

.PARAMETER SelfTest
  Demonstrates both verdicts by invoking this tool as a subprocess: a green case
  (staged JDK 25, passed via -JavacExe) and a red case (synthetic JDK 8 bat).
  Portable; needs no machine-local JDK 8 on disk.

.PARAMETER JavacExe
  Probe a specific javac executable instead of PATH.

.EXIT 0  Resolved javac is JDK 9+ (accepts --release). Safe to build.
.EXIT 1  Resolved javac is JDK 8 (or absent); prints the prepend command.
#>
[CmdletBinding()]
param(
    [switch]$SelfTest,
    [string]$JavacExe
)

$ErrorActionPreference = 'Continue'
$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$stagedJdkBin = Join-Path $repoRoot 'b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1/bin'
$stagedJdkBinWin = (Get-Item $stagedJdkBin -ErrorAction SilentlyContinue).FullName
$stagedMissing = -not ($stagedJdkBinWin -and (Test-Path (Join-Path $stagedJdkBinWin 'javac.exe')))

function Parse-Major {
    param([string]$VersionLine)
    if ($VersionLine -match 'javac\s+(\d+)(\.\d+)*') {
        $major = [int]$matches[1]
        if ($major -eq 1 -and $VersionLine -match 'javac\s+1\.(\d+)\.') { $major = [int]$matches[1] }
        return $major
    }
    return $null
}

# Run a javac exe and return its combined stdout+stderr as a single string.
# Uses System.Diagnostics.Process so exe paths with spaces resolve correctly.
function Get-JavacOutput {
    param([string]$Exe)
    $psi = New-Object System.Diagnostics.ProcessStartInfo
    $psi.FileName = $Exe; $psi.Arguments = '-version'
    $psi.UseShellExecute = $false; $psi.RedirectStandardOutput = $true
    $psi.RedirectStandardError = $true; $psi.CreateNoWindow = $true
    $p = [System.Diagnostics.Process]::Start($psi)
    $so = $p.StandardOutput.ReadToEnd()
    $se = $p.StandardError.ReadToEnd()
    $p.WaitForExit()
    return ($so + $se)
}

function Get-JdkVerdict {
    # Pure: returns an object, writes nothing.
    $cmd = if ($JavacExe) { $JavacExe } else { (Get-Command javac -ErrorAction SilentlyContinue).Source }
    if (-not $cmd) {
        return [PSCustomObject]@{ ok = $false; major = $null;
            msg = "[RED] javac not found on PATH.`n    Prepend the staged JDK bin: `$env:PATH = '$stagedJdkBin'; + `$env:PATH" }
    }
    $raw = Get-JavacOutput -Exe $cmd
    $clean = $raw -replace 'Picked up JAVA_TOOL_OPTIONS:[^\r\n]*\r?\n', ''
    $major = Parse-Major -VersionLine $clean
    if ($null -eq $major -or $major -lt 9) {
        $msg = "[RED] javac is JDK $($major) ($($clean.Trim())) - it cannot build this project (--release is JDK 9+)."
        if (-not $stagedMissing) {
            $msg += "`n    The staged JDK 25 IS present at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1."
            $msg += "`n    Prepend it: `$env:PATH = '$stagedJdkBin'; + `$env:PATH"
        } else {
            $msg += "`n    The staged JDK 25 is MISSING at b5ccg/scratch/jdk25-win/jdk-25.0.4.1+1."
        }
        return [PSCustomObject]@{ ok = $false; major = $major; msg = $msg }
    }
    return [PSCustomObject]@{ ok = $true; major = $major; msg = "[GREEN] javac is JDK $($major) ($($clean.Trim())) - accepts --release; safe to build." }
}

if ($SelfTest) {
    $tool = $MyInvocation.MyCommand.Path
    $greenExe = Join-Path $stagedJdkBin 'javac.exe'
    $fail = @()
    if (-not (Test-Path -LiteralPath $greenExe)) {
        $fail += 'SelfTest: staged JDK javac.exe missing (green case cannot run)'
    } else {
        $go = & powershell -NoProfile -ExecutionPolicy Bypass -File $tool -JavacExe $greenExe 2>&1
        Write-Output "--- green case output ---"; $go | Write-Output
        if ($LASTEXITCODE -ne 0) { $fail += "SelfTest GREEN exit=$LASTEXITCODE (expected 0)" }
    }
    $td = Join-Path ([System.IO.Path]::GetTempPath()) ("jdk8fake-" + [System.Guid]::NewGuid().Guid)
    New-Item -ItemType Directory -Path $td -Force | Out-Null
    $bat = Join-Path $td 'javac.bat'
    Set-Content -Path $bat -Value '@echo javac 1.8.0_292' -Encoding ASCII
    try {
        $ro = & powershell -NoProfile -ExecutionPolicy Bypass -File $tool -JavacExe $bat 2>&1
        Write-Output "--- red case output ---"; $ro | Write-Output
        if ($LASTEXITCODE -ne 1) { $fail += "SelfTest RED exit=$LASTEXITCODE (expected 1)" }
        $combined = ($ro | Out-String)
        if ($combined -notmatch 'prepend' -or $combined -notmatch 'jdk25-win') {
            $fail += 'SelfTest RED output missing actionable prepend message'
        }
    } finally {
        Remove-Item -Recurse -Force $td -ErrorAction SilentlyContinue
    }
    if ($fail.Count -gt 0) {
        Write-Output "SELFTEST FAILED: $($fail -join '; ')"
        exit 1
    }
    Write-Output 'SELFTEST PASS: green staged-JDK exits 0; red synthetic-JDK8 exits 1 with prepend message.'
    exit 0
}

$v = Get-JdkVerdict
Write-Output $v.msg
if ($v.ok) { exit 0 } else { exit 1 }
