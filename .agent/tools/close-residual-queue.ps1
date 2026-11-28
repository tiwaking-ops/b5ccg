<#
.SYNOPSIS
  Drive the b5ccg claim -> gate -> flip -> release -> heartbeat cycle for rows
  whose work is already delivered, and report on rows that need a decision.

.DESCRIPTION
  For each named row this script: reopens BLOCKED -> OPEN through
  flip-ledger.ps1, writes the R1 report and R2 backup, claims the row with
  new-claim.ps1, runs the verification gate, rewrites the report verdict,
  flips DONE (or BLOCKED on red), releases the claim, and refreshes the
  heartbeat. It uses the SHIPPED tools only - it never edits the ledger by
  hand and never writes a claim file itself.

  Safety posture:
    * Default is DRY RUN. Nothing is written unless -Execute is passed.
    * Refuses to run at all unless javac on PATH is 9+ (AGENTS.md section 2)
      and Git Bash is present (bare `bash` on Windows resolves to WSL).

  PowerShell traps this script works around - do not "simplify" these:
    1. The Invoke-Tool parameter is $Params, NOT $Args. $Args is an automatic
       variable; the collision silently empties the splat and every mandatory
       parameter arrives unbound, so the tool prompts interactively.
    2. Tools are invoked with a HASHTABLE splat, never an array. An array splat
       passes elements POSITIONALLY, so '-AgentId' is not honoured as a name and
       its value lands on the 4th positional parameter (TtlMinutes).
    3. R1/R2 are written BEFORE the gate, not after. The gate itself runs
       test-report-required.ps1, which checks them against the ledger's mtime
       date; writing them afterwards makes the gate fail on its own precondition.
    4. The release sits in a `finally` so a failed flip cannot orphan a claim.
    5. $LASTEXITCODE is reset before each tool call: flip-ledger.ps1 ends with
       Write-Output and no `exit 0`, so a stale code could fail a success.

  This script is a DRIVER, not an authority. It promotes nothing; every row it
  touches remains subject to the normal gate and DECISIONS rules.

.PARAMETER AgentId
  Letters, digits and hyphens only (AGENTS.md section 2).

.PARAMETER Javac
  The version string you ACTUALLY recorded from `javac -version`.

.EXAMPLE
  .\close-residual-queue.ps1 -AgentId "opencode-ernie-5-5-flash-preview-13" `
      -Javac "25.0.4.1" -RepoRoot "C:\temp\projects\b5ccg"

.EXAMPLE
  .\close-residual-queue.ps1 -AgentId "opencode-ernie-5-5-flash-preview-13" `
      -Javac "25.0.4.1" -RepoRoot "C:\temp\projects\b5ccg" -Execute -Only B5-0292
#>
[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)][string]$AgentId,
    [Parameter(Mandatory = $true)][string]$Javac,
    [Parameter(Mandatory = $true)][string]$RepoRoot,
    [string[]]$Only = @(),
    [switch]$Execute
)

$ErrorActionPreference = 'Stop'

if ($AgentId -notmatch '^[A-Za-z0-9-]+$') {
    Write-Host "[REFUSED] agent id '$AgentId' must be letters, digits and hyphens only."
    exit 1
}

$toolsDir = Join-Path $RepoRoot '.agent/tools'
$reports  = Join-Path $RepoRoot '.agent/REPORTS'
$ledger   = Join-Path $RepoRoot '.agent/TASK_LEDGER.md'
$mode     = if ($Execute) { 'EXECUTE' } else { 'DRY RUN' }
$bash     = 'C:\Program Files\Git\bin\bash.exe'

function Invoke-Tool {
    # Two traps, both verified 2026-11-28:
    #  1. Do NOT name the parameter $Args - that is a PowerShell automatic
    #     variable; the collision silently empties the splat and every mandatory
    #     parameter arrives unbound, so the tool prompts interactively.
    #  2. Splatting an ARRAY passes elements POSITIONALLY, so '-AgentId' is not
    #     honoured as a name and its value lands on the 4th positional parameter
    #     (TtlMinutes) -> "Cannot convert ... to System.Int32". A HASHTABLE
    #     splat binds by name and is the only correct form here.
    param([string]$Script, [hashtable]$Params)
    # Reset first: a .ps1 that ends without `exit N` leaves $LASTEXITCODE at
    # its previous value, so a stale code could fail a call that succeeded.
    $global:LASTEXITCODE = 0
    & (Join-Path $toolsDir $Script) @Params
    if ($LASTEXITCODE -ne 0) { throw "$Script exited $LASTEXITCODE" }
}

# Release = rename to <id>.RELEASED.json. The writer never deletes a claim
# (CLAIMS/README.md section 4), so neither does this script.
function Release-Claim {
    param([string]$Id)
    $claim = Join-Path $RepoRoot ".agent/CLAIMS/$Id.json"
    if (-not (Test-Path $claim)) { Write-Host "[dry] no claim to release for $Id"; return }
    $stamp = (Get-Date).ToUniversalTime().ToString('yyyyMMddHHmmss')
    $dest = "$claim.RELEASED-$stamp.json"
    Move-Item -LiteralPath $claim -Destination $dest
    Write-Host "[ok] released claim -> $(Split-Path -Leaf $dest)"
}

function Get-RowStatus {
    param([string]$Id)
    $line = Select-String -Path $ledger -Pattern "^\|\s*$([regex]::Escape($Id))\s*\|" |
            Select-Object -First 1
    if (-not $line) { return $null }
    (($line.Line -split '\|')[2]).Trim()
}

# R2 artifact. Nothing in the repo creates this file - only
# test-report-required.ps1 names it - so it is written here.
function Write-RescueBackup {
    param([string]$Date)
    $dir = Join-Path $RepoRoot '.agent/RESCUE'
    if (-not (Test-Path $dir)) { New-Item -ItemType Directory -Path $dir | Out-Null }
    $dest = Join-Path $dir "ledger-backup-$Date.json"
    if (-not (Test-Path $dest)) {
        Copy-Item $ledger $dest
        Write-Host "[ok] R2 backup $dest"
    } else {
        Write-Host "[ok] R2 backup already present"
    }
}

# R1 artifact. Written BEFORE the gate, because the gate itself runs
# test-report-required.ps1 and would otherwise fail on its own precondition.
function Write-RowReport {
    param([string]$Id, [string]$Date, [string]$GateVerdict, [string]$GateLog)
    $path = Join-Path $reports "$Date-$AgentId-$Id.md"
    $body = @"
---
document:
  title: "$Id - close-out (residual queue pass)"
  status: "Report (observation, no authority)"
provenance:
  author_llm: {name: "$AgentId", version: "$AgentId"}
  created_date: "$Date"
  last_modified_date: "$Date"
  last_modified_by_llm: {name: "$AgentId", version: "$AgentId"}
  assessor_llm: none
---

# $Id - close-out

**Row type:** close-out of an already-delivered row. No new behaviour ships from
this pass; the row's own report carries the technical content.

**What this pass did.** Claimed $Id, ran the verification gate
(``RUN_TESTS=1 sh compile.sh`` on JDK 25), and flipped the row on the result.

**Gate verdict:** $GateVerdict
**Gate log:** ``$GateLog``

**Independence.** Authored by $AgentId. No ``assessor_llm`` entry is claimed:
this is an editorial/close-out pass, not an independent assessment (AGENTS.md
section 1). A different-family assessment is outstanding.
"@
    # Windows PowerShell 5.1 has no utf8NoBOM, and -Encoding utf8 ADDS a BOM -
    # the exact defect B5-0040 had to strip. Write the bytes explicitly.
    $text = $body -replace "`r`n", "`n"
    [System.IO.File]::WriteAllText($path, $text, (New-Object System.Text.UTF8Encoding($false)))
    Write-Host "[ok] R1 report $path"
}

function Test-RowReport {
    param([string]$Id)
    [bool](Get-ChildItem -LiteralPath $reports -Filter "*$Id*.md" -ErrorAction SilentlyContinue)
}

# ---- Gate: JDK 9+ on PATH, else stop (00_BOOT step 2) ----------------------
$javacVer = ''
try {
    $prev = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    # The JAVA_TOOL_OPTIONS banner can be the LAST line and contains digits
    # (e.g. "-Dsun.stdout.encoding=UTF-8"), so select the javac line itself.
    $lines = & cmd /c "javac -version 2>&1"
    $line = $lines | Where-Object { $_ -match 'javac\s+\d' } | Select-Object -First 1
    $javacVer = "$line".Trim() -replace '^javac\s+', ''
    $ErrorActionPreference = $prev
} catch { $javacVer = '' }
if ($javacVer -notmatch '^(\d+)') { Write-Host "[REFUSED] cannot parse javac version."; exit 1 }
if ([int]$Matches[1] -lt 9) {
    Write-Host "[REFUSED] javac $javacVer on PATH is 8 or older; --release is unsupported."
    Write-Host "          Put the staged JDK 25 on PATH first (AGENTS.md section 2)."
    exit 1
}
Write-Host "[ok] javac $javacVer on PATH (recorded -Javac '$Javac')"

if (-not (Test-Path $bash)) {
    Write-Host "[REFUSED] Git Bash not found at $bash; the gate cannot run."
    exit 1
}

# ---- Row table -------------------------------------------------------------
$rows = @(
    @{ Id = 'B5-0292'; Scope = 'tooling' }
    @{ Id = 'B5-0277'; Scope = 'model,engine,docs' }
    @{ Id = 'B5-0263'; Scope = 'engine,resources,docs' }
)

foreach ($r in $rows) {
    if ($Only.Count -gt 0) {
        # -Only B5-0277,B5-0263 binds as ONE string and would match nothing, so
        # split on commas and trim. An id that matches no row is a silent no-op,
        # which is the dangerous kind - say so instead.
        $wanted = @($Only | ForEach-Object { $_ -split ',' } | ForEach-Object { $_.Trim() } | Where-Object { $_ })
        if ($r.Id -notin $wanted) { continue }
    }

    Write-Host ""
    Write-Host "=== $($r.Id) ==="

    if (-not (Test-RowReport -Id $r.Id)) {
        Write-Host "[REFUSED] $($r.Id): no *$($r.Id)*.md report under .agent/REPORTS/."
        Write-Host "          flip-ledger.ps1 refuses DONE without a report."
        continue
    }
    Write-Host "[ok] report present"

    # A claim requires an OPEN row (B5-0622): claiming a BLOCKED row creates an
    # ORPHAN no runner will ever offer. Reopen first, through the shipped tool.
    $status = Get-RowStatus -Id $r.Id
    if ($null -eq $status) {
        Write-Host "[REFUSED] $($r.Id): row not found in the ledger."
        continue
    }
    if ($status -eq 'DONE') {
        Write-Host "[skip] $($r.Id) is already DONE."
        continue
    }
    if ($status -ne 'OPEN') {
        if ($status -ne 'BLOCKED') {
            Write-Host "[REFUSED] $($r.Id): row reads $status; only BLOCKED is reopened here."
            continue
        }
        if ($mode -eq 'DRY RUN') {
            Write-Host "[dry] would flip $($r.Id) BLOCKED -> OPEN, then claim."
            continue
        }
        Invoke-Tool 'flip-ledger.ps1' @{ Id = $r.Id; NewStatus = 'OPEN'; AgentId = $AgentId }
        Write-Host "[ok] reopened $($r.Id) -> OPEN"
    }

    if ($mode -eq 'DRY RUN') {
        Write-Host "[dry] would claim $($r.Id) ($($r.Scope)), run the gate, flip DONE, release."
        continue
    }

    $gateLog = Join-Path $RepoRoot "b5ccg/scratch/gate-$($r.Id).log"
    $today = (Get-Date).ToUniversalTime().ToString('yyyy-MM-dd')

    # R1/R2 BEFORE the gate: the gate runs test-report-required.ps1, which
    # checks them against the ledger mtime date. The verdict is rewritten after.
    Write-RescueBackup -Date $today
    Write-RowReport -Id $r.Id -Date $today -GateVerdict 'pending (gate not yet run)' -GateLog $gateLog

    # new-claim refuses when the file already exists (existence IS the claim).
    # A leftover claim from a crashed run is reported, not fatal.
    $claimPath = Join-Path $RepoRoot ".agent/CLAIMS/$($r.Id).json"
    if (Test-Path $claimPath) {
        $holder = try { (Get-Content $claimPath -Raw | ConvertFrom-Json).agent_id } catch { 'unknown' }
        Write-Host "[SKIP] $($r.Id): claim already exists (holder $holder). Release it, then re-run."
        continue
    }

    Invoke-Tool 'new-claim.ps1' @{
        TaskId  = $r.Id
        AgentId = $AgentId
        Scope   = @($r.Scope -split ',' | ForEach-Object { $_.Trim() } | Where-Object { $_ })
        Javac   = $Javac
    }
    Write-Host "[ok] claimed"

    # Bare `bash` on this host resolves to WSL, which fails with
    # "execvpe(/bin/bash) failed" - hence the pinned $bash above.
    Push-Location (Join-Path $RepoRoot 'b5ccg')
    try {
        $env:RUN_TESTS = '1'
        # javac/java write "Picked up JAVA_TOOL_OPTIONS" to STDERR; under Stop
        # that becomes a terminating error and the gate never runs.
        $prevEAP = $ErrorActionPreference
        $ErrorActionPreference = 'Continue'
        & $bash compile.sh *>&1 | Tee-Object -FilePath $gateLog | Out-Null
        $gateExit = $LASTEXITCODE
        $ErrorActionPreference = $prevEAP
    } catch {
        $gateExit = 1
        Write-Host "[BLOCKED] $($r.Id): gate could not run: $_"
    } finally { Pop-Location }

    if ($gateExit -ne 0) {
        Write-Host "[BLOCKED] $($r.Id): gate exit $gateExit. Mark BLOCKED, release, stop."
        Write-RowReport -Id $r.Id -Date $today -GateVerdict "FAILED (exit $gateExit)" -GateLog $gateLog
        # Release the claim even if the flip throws - a live claim left behind by
        # a failed flip is an orphan that blocks the row's scopes (B5-0622).
        try {
            Invoke-Tool 'flip-ledger.ps1' @{ Id = $r.Id; NewStatus = 'BLOCKED'; AgentId = $AgentId }
        } catch {
            Write-Host "[WARN] $($r.Id): flip to BLOCKED failed: $_"
        } finally {
            Release-Claim -Id $r.Id
            try {
                Invoke-Tool 'new-heartbeat.ps1' @{ AgentId = $AgentId; State = 'idle'; LiveClaims = @(); Javac = $Javac }
            } catch { Write-Host "[WARN] heartbeat update failed: $_" }
        }
        continue
    }
    Write-Host "[ok] gate exit 0"

    Write-RowReport -Id $r.Id -Date $today -GateVerdict 'exit 0 (all gate classes and tooling probes passed)' -GateLog $gateLog

    Invoke-Tool 'flip-ledger.ps1' @{ Id = $r.Id; NewStatus = 'DONE'; AgentId = $AgentId }
    Release-Claim -Id $r.Id
    Invoke-Tool 'new-heartbeat.ps1' @{ AgentId = $AgentId; State = 'idle'; LiveClaims = @(); Javac = $Javac }
    Write-Host "[done] $($r.Id) -> DONE"
}

# ---- B5-0026: take the reading, compare, do NOT auto-flip ------------------
Write-Host ""
Write-Host "=== B5-0026 (process-tax reading) ==="
$measurement = Join-Path $reports 'measurements/process-tax-2026-11-01.json'
$baseline    = Join-Path $reports 'measurements/process-tax-2026-10-22.json'
if (-not (Test-Path $measurement)) {
    Write-Host "[skip] no reading at $measurement"
} else {
    $m = Get-Content $measurement -Raw | ConvertFrom-Json
    $b = Get-Content $baseline    -Raw | ConvertFrom-Json

    # The two captures use different shapes: 2026-10-22 nests the readings under
    # .targets, 2026-11-01 puts them at top level with .targets holding only the
    # raw design constants. Read whichever carries the value; fail loudly if
    # neither does rather than reporting a silent 0.
    function Get-Kpi {
        param($Obj, [string]$Name)
        if ($Obj.PSObject.Properties.Name -contains $Name) { return $Obj.$Name }
        if ($Obj.targets -and ($Obj.targets.PSObject.Properties.Name -contains $Name)) {
            return $Obj.targets.$Name
        }
        return $null
    }

    $target = 1.2
    $kpiA  = Get-Kpi $m 'kpi_a'
    $kpiB  = Get-Kpi $m 'kpi_b_bytes'
    $kpiC  = Get-Kpi $m 'kpi_c_gate_green_commits_per_day'
    $baseA = Get-Kpi $b 'kpi_a'
    if ($null -eq $kpiA) {
        Write-Host "[REFUSED] cannot read kpi_a from $measurement; schema unrecognised."
    } else {
        $verdict = if ([double]$kpiA -le $target) { 'MET' } else { 'NOT MET' }
        Write-Host "kpi_a        = $kpiA  (target <= $target)  -> $verdict"
        Write-Host "kpi_a base   = $baseA  (2026-10-22 reading)"
        Write-Host "kpi_b        = $kpiB B"
        Write-Host "kpi_c        = $kpiC/day"
        Write-Host ""
        if ($verdict -eq 'MET') {
            Write-Host "[action] claim B5-0026 (docs,tooling), re-run the tool, flip DONE."
        } else {
            Write-Host "[action] kpi_a missed. The row says 'flip DONE or record the miss':"
            Write-Host "         record the miss in the B5-0026 report and DECISIONS, then"
            Write-Host "         flip DONE with the miss stated. Do not re-baseline silently."
        }
    }
}

# ---- B5-0281: readiness only (real engine work, not scriptable) ------------
Write-Host ""
Write-Host "=== B5-0281 (Gunboat Diplomacy surfaces) ==="
Write-Host "[info] dependency B5-0279 is DONE; nothing external blocks this row."
Write-Host "[info] three surfaces, one at a time, red-then-green each:"
Write-Host "       TARGET_RACE_INFLUENCE_LOSS, SWAP_ON_FAIL, FLEET_ATTACK_CONSEQUENCE"
Write-Host "[info] not automated: each surface needs a failing probe before the fix."

Write-Host ""
Write-Host "mode=$mode  agent=$AgentId  rows=$($rows.Count)"