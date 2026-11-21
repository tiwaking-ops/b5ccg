# Test script to debug rule-coverage.ps1 issue
[CmdletBinding()]
param()

Set-StrictMode -Version Latest
$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$GateLogDir = Join-Path $repoRoot 'b5ccg/out_gate'

function Read-EvidenceLines {
    param([string] $Path)
    $lines = @()
    try {
        $fs = [System.IO.File]::Open($Path, [System.IO.FileMode]::Open,
                                     [System.IO.FileAccess]::Read,
                                     [System.IO.FileShare]::ReadWrite)
        try {
            $sr = New-Object System.IO.StreamReader($fs)
            try { $lines = @($sr.ReadToEnd() -split "`r?`n") } finally { $sr.Dispose() }
        } finally { $fs.Dispose() }
    } catch {
        $lines = @()
    }
    return $lines
}

$logSources = @()
if (Test-Path -LiteralPath $GateLogDir) {
    foreach ($f in (Get-ChildItem -LiteralPath $GateLogDir -Filter '*.log' -File |
                    Sort-Object Name)) {
        $null = $logSources.Add([pscustomobject]@{
            Path = $f.FullName; Name = $f.Name; Group = $f.DirectoryName; Run = $f.Name
            Stamp = $f.LastWriteTimeUtc
        })
    }
}

Write-Output "Found " $logSources.Count " log files"

foreach ($src in $logSources) {
    Write-Output "Processing: " $src.Name
    $checks = @{}
    foreach ($line in (Read-EvidenceLines $src.Path)) {
        if ($line -match '^\s*\[.*?\]\s+.*?:\s*(PASS|FAIL)\s*$') {
            $name = $Matches[1].Trim()
            $verdict = $Matches[2]
            $checks[$name] = $verdict
            Write-Output "  Found check: $name = $verdict"
        }
    }
    Write-Output "  Total checks in this file: " $checks.Count
}