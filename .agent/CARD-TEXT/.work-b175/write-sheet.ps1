# B5-0175: seal one canonical read sheet from a transcription body file.
# The front matter (scan path, full SHA-256) is stamped from read-plan.csv by
# sheet name - never hand-typed by the agent - so the sheet's hash is bound to
# the exact bytes read.
param(
    [Parameter(Mandatory = $true)][string]$Sheet,     # e.g. char_adira_tyree.md or char_gkar-V.md
    [Parameter(Mandatory = $true)][string]$BodyFile,  # UTF-8 text file with the transcription body
    [string]$AgentId = 'opencode-glm-5-3-flash-free-18',
    [string]$ReadDir,
    [string]$Plan
)
$ErrorActionPreference = 'Stop'
if (-not $ReadDir) { $ReadDir = Join-Path $PSScriptRoot 'read' }
if (-not $Plan)    { $Plan = Join-Path $PSScriptRoot 'read-plan.csv' }
$allRows = Import-Csv $Plan
$row = @($allRows | Where-Object { $_.sheet -eq $Sheet -and $_.shared -eq 'fresh' })
if (-not $row) { $row = @($allRows | Where-Object { $_.sheet -eq $Sheet }) }
if (-not $row) { throw "no plan row for sheet: $Sheet" }
if ($row[0].shared -eq 'dup') { throw "sheet is a dup row, refusing to seal: $Sheet" }
$row = $row[0]
$body = Get-Content -LiteralPath $BodyFile -Raw -Encoding UTF8
# Normalise any CR introduced by editing; the canonical store is LF.
$body = $body -replace "`r`n", "`n"

$out = Join-Path $ReadDir $Sheet
$content = "---`nsheet: `"$($row.sheet)`"`nscan: `"$($row.scan)`"`nhash_sha256: $($row.hash)`nauthor_llm: `"$AgentId`"`nread_date: 2026-10-31`npool_blind: true`n---`n`n$body"
# LF canonical write
[System.IO.File]::WriteAllText($out, $content, [System.Text.UTF8Encoding]::new($false))
Write-Host "sealed $out ($((Get-Item -LiteralPath $out).Length) bytes)"
