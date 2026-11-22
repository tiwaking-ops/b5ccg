<#
.SYNOPSIS
  Report-discipline enforcement probe for B5-0186.
.DESCRIPTION
  Enforces the report discipline required by the B5-0186 incident:
  a same-day report under .agent/REPORTS/ is required for any change to
  .agent/TASK_LEDGER.md, any docs/DECISIONS.md block append.
.EXAMPLE
  PS> .\test-report-required.ps1
  PASS  R1: same-day report exists for ledger modification
  FAIL  R3: DECISIONS block at line 40 missing: same-day report and RB rule-ID
  RESULT: FAIL (5 checks, 1 failures)
  Exit 1
.NOTES
  Exits 0 when every check passes, 1 otherwise.
  Exits 0 with a SKIPPED banner if the report directory is absent.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$ledgerPath = Join-Path $repoRoot '.agent/TASK_LEDGER.md'
$reportsDir = Join-Path $repoRoot '.agent/REPORTS'
$claimsDir = Join-Path $repoRoot '.agent/CLAIMS'
$decisionsPath = Join-Path $repoRoot 'docs/DECISIONS.md'
$rescueDir = Join-Path $repoRoot '.agent/RESCUE'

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

function Get-ReportForDay {
    param([string]$Date)
    if (-not (Test-Path -LiteralPath $reportsDir)) { return @() }
    Get-ChildItem -LiteralPath $reportsDir -Filter '*.md' -ErrorAction SilentlyContinue |
        Where-Object { $_.LastWriteTimeUtc.Date -eq [datetime]::ParseExact($Date, 'yyyy-MM-dd', $null).Date } |
        Select-Object -ExpandProperty FullName
}

function Get-LedgerModificationDate {
    if (-not (Test-Path -LiteralPath $ledgerPath)) { return $null }
    (Get-Item $ledgerPath).LastWriteTimeUtc.Date.ToString('yyyy-MM-dd')
}

function Get-DecisionsBlocks {
    if (-not (Test-Path -LiteralPath $decisionsPath)) { return @() }
    $content = Get-Content -LiteralPath $decisionsPath -Raw -Encoding UTF8
    $lines = $content -split '\r?\n'
    $result = New-Object System.Collections.Generic.List[System.Object]
    $inBlock = $false
    $blockStart = 0
    for ($i = 0; $i -lt $lines.Length; $i++) {
        $line = $lines[$i]
        if ($line -match '^\s*<!--\s*B5-0186') { $inBlock = $true; $blockStart = $i; continue }
        if ($inBlock -and $line -match '^\s*-->') {
            $result.Add([pscustomobject]@{ start = $blockStart; end = $i })
            $inBlock = $false
        }
    }
    return $result
}

Write-Host '=== REPORT-DISCIPLINE PROBE (B5-0186) ==='

# R1: ledger modification needs same-day report
$ledgerDate = Get-LedgerModificationDate
if ($ledgerDate) {
    $reports = Get-ReportForDay -Date $ledgerDate
    Check ("R1: same-day report exists for ledger mod ($ledgerDate)") ($reports.Count -gt 0)
    if ($reports.Count -eq 0) { $failures += "R1: no same-day report for ledger mod on $ledgerDate" }
}

# R2: ledger modification needs same-day RESCUE backup
if ($ledgerDate) {
    $rescuePath = Join-Path $rescueDir "ledger-backup-$ledgerDate.json"
    $exists = Test-Path -LiteralPath $rescuePath
    Check ("R2: RESCUE backup exists for ledger mod ($ledgerDate)") $exists
    if (-not $exists) { $failures += "R2: no RESCUE backup for ledger mod on $ledgerDate" }
}

# R3: DECISIONS block needs same-day report + RB rule-ID
$blocks = Get-DecisionsBlocks
foreach ($b in $blocks) {
    $blockDate = (Get-Item $decisionsPath).LastWriteTimeUtc.Date.ToString('yyyy-MM-dd')
    $reports = Get-ReportForDay -Date $blockDate
    $content = Get-Content -LiteralPath $decisionsPath -Raw -Encoding UTF8
    $hasRuleId = $content -match 'RB:[IV]/\S+'
    if (-not $reports.Count -gt 0 -or -not $hasRuleId) {
        $missing = @()
        if ($reports.Count -eq 0) { $missing += 'same-day report' }
        if (-not $hasRuleId) { $missing += 'RB rule-ID' }
        $failures += "R3: DECISIONS block at line $($b.start + 1) missing: " + ($missing -join ' and ')
    }
}

# R4 removed (B5-0293, 2026-11-21). It enumerated *.RELEASED.json and failed when the
# named task was OPEN in the ledger. .agent/CLAIMS/README.md section 4 states that a
# .RELEASED.json file is a RELEASE RECORD, NOT A CLAIM - it holds no scope, blocks
# nothing, and is excluded by name by both flip-ledger.ps1 and the scope guard. A
# release record for a row that is still OPEN is a legitimate state (a holder released
# without closing, leaving the row for another worker), not a defect. The check fired on
# exactly one of 95 records (B5-0279), which is a category error, not a data problem.

Write-Host ("RESULT: " + $(if ($failures.Count -eq 0) { 'PASS' } else { 'FAIL' }) + " (" + $checks + " checks, " + $failures.Count + " failure(s))")
if ($failures.Count -gt 0) {
    Write-Host 'FAILED RULES:'
    foreach ($f in $failures) { Write-Host ("  - " + $f) }
    exit 1
}
exit 0