<#
.SYNOPSIS
  Lint for TASK_LEDGER.md row defects: double lead pipe, wrong pipe count,
  malformed id, ids out of order, and B5- rows sitting outside the table.
.DESCRIPTION
  Exits 1 on any defect, 0 on clean.

  Two defects in an earlier revision are fixed here:
   1. The default path was built as (parent-of-.agent/tools) + '.agent/TASK_LEDGER.md',
      which resolved to '.agent/.agent/TASK_LEDGER.md' and threw DirectoryNotFound.
      The parent of $PSScriptRoot IS .agent already.
   2. $ErrorActionPreference was 'Continue', so the tool exited 0 after throwing.
      The exit code is the contract (AGENTS.md section 5); a crash must be red.
#>
[CmdletBinding()]
param([string]$LedgerPath)

$ErrorActionPreference = 'Stop'

# B5-0288: the permitted character set, MEASURED from the repaired ledger rather
# than guessed, and written here as a named constant so there is exactly one place
# to change it.
#
# How it was measured (2026-11-22, on the repaired .agent/TASK_LEDGER.md): every
# distinct code point above 0x7E in the file was enumerated, and exactly those are
# admitted. Printable ASCII 0x20-0x7E and tab (0x09) are always permitted.
#
#   U+00A7  SECTION SIGN            §
#   U+00D7  MULTIPLICATION SIGN     ×
#   U+2013  EN DASH                 –
#   U+2014  EM DASH                 —
#   U+2192  RIGHTWARDS ARROW        →
#   U+2248  ALMOST EQUAL TO         ≈
#
# Why a closed set. The defect this replaced (B5-0288) is a character
# substitution that no existing check could see: the em-dash-for-times-sign
# corruption (12×2 became 12—2) is valid UTF-8 with no mojibake signature, so
# lint-encoding.ps1 passes it, and test-encoding-guard.ps1 is green on it. A closed
# permitted set is the only shape that catches a character genuinely outside the
# vocabulary (U+251C, a C1 control) while still allowing the legitimate six.
#
# Note the deliberate consequence: BOTH U+00D7 and U+2014 are permitted, so this
# check does NOT catch the D6 em-dash-for-times-sign substitution itself. That is
# required by the row, and it is why the repaired bytes matter - the lint enforces
# the vocabulary, not the semantics of which member of it a line uses.
$PermittedNonAscii = @(0x00A7, 0x00D7, 0x2013, 0x2014, 0x2192, 0x2248)

$PermittedNonAsciiSet = New-Object 'System.Collections.Generic.HashSet[int]'
foreach ($cp in $PermittedNonAscii) { [void]$PermittedNonAsciiSet.Add([int]$cp) }

# Returns the offending code points in one line, or $null when every character is
# permitted. Applied PER LINE, after the line split, never to the raw file text:
# the ledger is CRLF and a raw-text scan would flag U+000D on every line.
function Get-UnpermittedCharacters {
    param([string]$Line)
    $bad = New-Object 'System.Collections.Generic.List[string]'
    for ($i = 0; $i -lt $Line.Length; $i++) {
        $cp = [int][char]$Line[$i]
        if ($cp -eq 0x09) { continue }                    # tab
        if ($cp -ge 0x20 -and $cp -le 0x7E) { continue }  # printable ASCII
        if ($PermittedNonAsciiSet.Contains($cp)) { continue }
        $bad.Add(('U+{0:X4}' -f $cp))
    }
    if ($bad.Count -eq 0) { return $null }
    return ($bad | Select-Object -Unique)
}

# $PSScriptRoot is EMPTY while param defaults are evaluated in an advanced
# function, which is what [CmdletBinding()] makes this script. A default of
# (Join-Path (Split-Path -Parent $PSScriptRoot) 'TASK_LEDGER.md') therefore
# throws "Cannot bind argument to parameter 'Path' because it is an empty
# string" before the body runs. The default is resolved here instead, in the
# body, where $PSScriptRoot is populated. See B5-0044.
if (-not $LedgerPath) {
    $LedgerPath = Join-Path (Split-Path -Parent $PSScriptRoot) 'TASK_LEDGER.md'
}

if (-not (Test-Path -LiteralPath $LedgerPath)) {
    Write-Error ("ledger not found: {0}" -f $LedgerPath)
    exit 1
}

$content = [System.IO.File]::ReadAllText($LedgerPath)
$lines = $content -split "`r?`n"
$exit = 0
# Findings are collected with Write-Output, not Write-Error: with
# ErrorActionPreference='Stop' a Write-Error terminates the run and reports
# only the FIRST defect. A lint must list every defect it found in one pass.
$findings = New-Object System.Collections.Generic.List[string]
function Add-Finding([string]$m) { $findings.Add($m) | Out-Null; $script:exit = 1 }

$inTable = $false
$tableClosed = $false
$ids = @()

for ($i = 0; $i -lt $lines.Count; $i++) {
    $line = $lines[$i]

    # B5-0288: permitted-character check. Runs on EVERY line, before any of the
    # table tests below, because those tests `continue` and would otherwise skip
    # prose lines - and the corruption this replaced was in prose (the reaping
    # notes), not in a table row.
    $unpermitted = Get-UnpermittedCharacters -Line $line
    if ($unpermitted) {
        Add-Finding ("unpermitted character(s) {0} at line {1}: {2}" -f `
            ($unpermitted -join ', '), ($i + 1), $line.Trim())
    }

    # Table header opens the region we police.
    if ($line -match '^\|\s*ID\s*\|') { $inTable = $true; $tableClosed = $false; continue }

    # The 'Future' paragraph closes it. Everything after is prose.
    if ($inTable -and $line -match '^Future') { $inTable = $false; $tableClosed = $true; continue }

    if (-not $inTable) {
        # A B5- row after the table closed is the defect the ledger repair
        # B5-0011 was written to prevent: the row parses but a human cannot
        # read it in place, so the row is invisible to anyone scanning the file.
        if ($tableClosed -and $line -match '^\|+\s*B5-\d{4}') {
            Add-Finding ("row outside table at line {0}: {1}" -f ($i + 1), $line.Trim())
        }
        continue
    }

    if ($line -notmatch '^\|') { continue }

    # The markdown separator row under the header is not a data row.
    if ($line -match '^\|[\s\-\|:]+\|\s*$') { continue }

    if ($line.StartsWith('||')) {
        Add-Finding ("double lead pipe at line {0}" -f ($i + 1))
    }

    # 6 columns -> 7 pipes.
    $pipes = ([regex]::Matches($line, '\|')).Count
    if ($pipes -ne 7) {
        Add-Finding ("pipe count {0} (expected 7) at line {1}" -f $pipes, ($i + 1))
    }

    $m = [regex]::Match($line, '^\|\s*(B5-\d{4})\s*\|')
    if (-not $m.Success) {
        Add-Finding ("bad or missing B5-nnnn id at line {0}: {1}" -f ($i + 1), $line.Trim())
        continue
    }
    $ids += $m.Groups[1].Value
}

# Ids must ascend. B5-0021 and B5-0031 are known gaps, not disorder: a gap is
# a missing number, and only a DECREASING number is malformed.
for ($i = 1; $i -lt $ids.Count; $i++) {
    $nA = [int]($ids[$i - 1] -replace '^B5-', '')
    $nB = [int]($ids[$i] -replace '^B5-', '')
    if ($nB -le $nA) {
        Add-Finding ("ids out of order: {0} then {1} (table index {2})" -f $ids[$i - 1], $ids[$i], $i)
    }
}

if ($exit -ne 0) {
    Write-Output ("=== LEDGER LINT FAILED: {0} defect(s) ===" -f $findings.Count)
    $findings | ForEach-Object { Write-Output ("  - {0}" -f $_) }
    exit 1
}
Write-Output ("=== LEDGER LINT PASS ({0} rows in table) ===" -f $ids.Count)
exit 0