<#
.SYNOPSIS
  Acceptance probe for flip-ledger.ps1, built as a self-contained sandbox.
.DESCRIPTION
  B5-0044. This is the red-then-green evidence for the ledger-flip guard. It
  creates a throwaway copy of the repository layout under a temp directory and
  exercises flip-ledger.ps1 against it, so the real ledger is never touched.

  Every case asserts a REFUSAL PATH or a NO-WRITE PATH, not a happy path. That
  is deliberate. A guard is only evidence if you have seen it refuse. The
  original 13-case list was 6/9 PASS, and 6 of those passed for the wrong
  reason: they passed because the tool crashed, not because it refused
  correctly, and one of them passed while the tool had silently written to
  disk.

  The cases:
    1  a live claim held by ANOTHER agent blocks the flip
    2  a .RELEASED marker does not count as a live claim
    3  a sibling id is not blocked by a different id's claim
    4  a malformed id is rejected
    5  DONE without a report is refused
    6  a refused flip leaves NO backup and NO change
    7  -DryRun prints the diff and writes NOTHING (no ledger, no backup)
    8  exactly one line differs and CRLF is preserved
    9  an unknown parameter is rejected rather than absorbed
    10 a live claim held by the CALLER does not block the flip
    11 another agent's live claim still blocks, even when the caller names
       a different agent id
    12 a live claim on the SIBLING id does not block the parent id
    13 a claim file with no readable agent_id blocks the flip
    14 an OPEN freeze-window row blocks flipping a frozen-scope row to
       OPEN (B5-0048), and the refusal names the freeze row
    15 closing the freeze row (DONE) lifts the freeze; the same flip
       then succeeds - a guard that cannot be cleared is not a guard
    16 new-claim.ps1 refuses a claim on a frozen scope and names the
       freeze row, while the freeze row ITSELF stays claimable (case 16
       lives here because the freeze contract spans both tools and the
       sandbox is shared; the copy of new-claim.ps1 under test is the
       real tool, invoked inside the sandbox layout)
    17 new-claim.ps1 refuses a -Scope that omits a scope named in the
       target row's own Scope cell (B5-0292), and names the row cell
    18 new-claim.ps1 refuses a -Scope naming a scope outside the row
       cell (B5-0292)
    19 a claim naming EXACTLY the row's full scope set still succeeds
    20 a single-scope row claimed with that one scope still succeeds
    21 a flip on a day with no artifact creates
       ledger-backup-<date>.json as an exact PRE-flip copy, and
       test-report-required.ps1 then exits 0 (B5-0309)
    22 a second flip the same day leaves ONE byte-identical artifact
       (no duplication, no corruption) (B5-0309)
    23 a REFUSED flip creates no artifact (B5-0309; the artifact is written
       after the refusal checks, not before them)

  Exits 0 when every case holds, 1 otherwise, listing the failures.
#>
[CmdletBinding()]
param(
  [string]$SandboxRoot
)

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$tool = Join-Path $PSScriptRoot 'flip-ledger.ps1'
if (-not (Test-Path -LiteralPath $tool)) { Write-Error "flip-ledger.ps1 not found at $tool"; exit 1 }
if (-not $SandboxRoot) {
  $SandboxRoot = Join-Path ([System.IO.Path]::GetTempPath()) ("b5-flip-ledger-" + [Guid]::NewGuid().ToString('N').Substring(0,8))
}
if (Test-Path -LiteralPath $SandboxRoot) { Remove-Item -LiteralPath $SandboxRoot -Recurse -Force }
$sb = $SandboxRoot
$null = New-Item -ItemType Directory -Force -Path (Join-Path $sb '.agent/CLAIMS')
$null = New-Item -ItemType Directory -Force -Path (Join-Path $sb '.agent/REPORTS')
$null = New-Item -ItemType Directory -Force -Path (Join-Path $sb '.agent/RESCUE')
$null = New-Item -ItemType Directory -Force -Path (Join-Path $sb '.agent/tools')
Copy-Item -LiteralPath $tool -Destination (Join-Path $sb '.agent/tools/flip-ledger.ps1') -Force
$sbTool = Join-Path $sb '.agent/tools/flip-ledger.ps1'
$sbLedger = Join-Path $sb '.agent/TASK_LEDGER.md'
$sbBak = Join-Path $sb '.agent/RESCUE'

function Reset-Sandbox {
  param([bool]$WithReport)
  $rows = @(
    '| ID | Status | Task | Scope | Claim | Report |',
    '|---|---|---|---|---|---|',
    '| B5-0202 | OPEN | parent row | tooling | - | - |',
    '| B5-0202c | OPEN | sibling row | tooling | - | - |',
    '| B5-0300 | OPEN | subject row | tooling | - | - |'
  )
  [System.IO.File]::WriteAllText($sbLedger, ($rows -join "`r`n") + "`r`n", (New-Object System.Text.UTF8Encoding($false)))
  Remove-Item (Join-Path $sb '.agent/REPORTS/*') -Force -EA SilentlyContinue
  Remove-Item (Join-Path $sb '.agent/RESCUE/*') -Force -EA SilentlyContinue
  Remove-Item (Join-Path $sb '.agent/CLAIMS/*') -Force -EA SilentlyContinue
  if ($WithReport) {
    [System.IO.File]::WriteAllText((Join-Path $sb '.agent/REPORTS/2026-10-19-me-agent-01-B5-0300.md'), '# r', (New-Object System.Text.UTF8Encoding($false)))
  }
}
function Get-Status {
  param([string]$Id)
  $m = Select-String -LiteralPath $sbLedger -Pattern ("^\|\s*" + [regex]::Escape($Id) + "\s*\|")
  if ($m) { return (($m.Line -split '\|')[2]).Trim() }
  return '(none)'
}
function Set-SandboxLedger {
  # Reset-Sandbox writes the fixed three-row layout; the freeze cases need a
  # custom one (a BLOCKED subject row plus an OPEN freeze-window row).
  param([string[]]$Rows)
  [System.IO.File]::WriteAllText($sbLedger, ($Rows -join "`r`n") + "`r`n", (New-Object System.Text.UTF8Encoding($false)))
}
function Invoke-Flip {
  param([string[]]$Arguments)
  $old = $ErrorActionPreference
  $ErrorActionPreference = 'Continue'
  try {
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbTool @Arguments 2>&1
    $code = $LASTEXITCODE
  } finally { $ErrorActionPreference = $old }
  # The text is whitespace-normalised. PowerShell's Out-String WRAPS the
  # console output to the host width, and it wrapped in the middle of the
  # phrase "A parameter cannot be found" - so a literal substring match
  # against the wrapped text failed even though the message was present.
  # Collapsing runs of whitespace to a single space makes the assertion
  # independent of console width, which is what a test of this kind needs.
  $flat = (($out | ForEach-Object { [string]$_ }) -join ' ') -replace '\s+', ' '
  return @{ Code = $code; Text = $flat }
}

$failures = @()
$results = @()

function Test-BytesEqual {
    # Byte-exact comparison, so "the artifact is an exact copy" is measured and
    # not inferred from a length or a hash of a re-encoding.
    param([byte[]]$A, [byte[]]$B)
    if ($null -eq $A -or $null -eq $B) { return $false }
    if ($A.Length -ne $B.Length) { return $false }
    for ($i = 0; $i -lt $A.Length; $i++) { if ($A[$i] -ne $B[$i]) { return $false } }
    return $true
}

function Get-RescueArtifacts {
    param([string]$Dir)
    if (-not (Test-Path -LiteralPath $Dir)) { return @() }
    return @(Get-ChildItem -LiteralPath $Dir -Filter 'ledger-backup-*.json' -EA SilentlyContinue)
}

# --- case 1: a live claim by ANOTHER agent blocks the flip ---------------
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0300.json'), '{"task":"B5-0300","agent_id":"other-agent-99","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$before = [System.IO.File]::ReadAllText($sbLedger)
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE')
$after = [System.IO.File]::ReadAllText($sbLedger)
$bak = @(Get-ChildItem $sbBak -EA SilentlyContinue).Count
$ok = ($r.Code -ne 0) -and ($before -eq $after) -and ($bak -eq 0) -and ((Get-Status 'B5-0300') -eq 'OPEN')
if (-not $ok) { $failures += "case 1: live claim by another agent did NOT block the flip (exit=$($r.Code), changed=$($before -ne $after), backups=$bak)" }
$results += [pscustomobject]@{ N=1; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 2: a .RELEASED marker is not a live claim ----------------------
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0300.RELEASED.json'), '{"task":"B5-0300","agent_id":"other-agent-99","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE')
$ok = ($r.Code -eq 0) -and ((Get-Status 'B5-0300') -eq 'DONE')
if (-not $ok) { $failures += "case 2: a .RELEASED marker blocked the flip (exit=$($r.Code), status=$(Get-Status 'B5-0300'))" }
$results += [pscustomobject]@{ N=2; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 3: a sibling id is not blocked by another id's claim -----------
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0202.json'), '{"task":"B5-0202","agent_id":"other-agent-99","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$r = Invoke-Flip @('-Id','B5-0202c','-NewStatus','BLOCKED')
$ok = ($r.Code -eq 0) -and ((Get-Status 'B5-0202c') -eq 'BLOCKED')
if (-not $ok) { $failures += "case 3: sibling id was blocked by a different id's claim (exit=$($r.Code), status=$(Get-Status 'B5-0202c'))" }
$results += [pscustomobject]@{ N=3; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 4: a malformed id is rejected ----------------------------------
Reset-Sandbox $false
$r = Invoke-Flip @('-Id','NOPE','-NewStatus','BLOCKED')
$ok = ($r.Code -ne 0) -and ((Get-Status 'B5-0202') -eq 'OPEN')
if (-not $ok) { $failures += "case 4: malformed id was not rejected (exit=$($r.Code))" }
$results += [pscustomobject]@{ N=4; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 5: DONE without a report is refused ----------------------------
Reset-Sandbox $false
$r = Invoke-Flip @('-Id','B5-0202','-NewStatus','DONE')
$ok = ($r.Code -ne 0) -and ((Get-Status 'B5-0202') -eq 'OPEN')
if (-not $ok) { $failures += "case 5: DONE without a report was accepted (exit=$($r.Code), status=$(Get-Status 'B5-0202'))" }
$results += [pscustomobject]@{ N=5; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 6: a refused flip leaves NO backup and NO change ---------------
Reset-Sandbox $false
$before = [System.IO.File]::ReadAllText($sbLedger)
$r = Invoke-Flip @('-Id','B5-0202','-NewStatus','DONE')
$after = [System.IO.File]::ReadAllText($sbLedger)
$bak = @(Get-ChildItem $sbBak -EA SilentlyContinue).Count
$ok = ($r.Code -ne 0) -and ($before -eq $after) -and ($bak -eq 0)
if (-not $ok) { $failures += "case 6: refused flip left a change or a backup (changed=$($before -ne $after), backups=$bak)" }
$results += [pscustomobject]@{ N=6; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 7: -DryRun prints the diff and writes NOTHING -------------------
Reset-Sandbox $true
$before = [System.IO.File]::ReadAllText($sbLedger)
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE','-DryRun')
$after = [System.IO.File]::ReadAllText($sbLedger)
$bak = @(Get-ChildItem $sbBak -EA SilentlyContinue).Count
$ok = ($r.Code -eq 0) -and ($before -eq $after) -and ($bak -eq 0) -and ((Get-Status 'B5-0300') -eq 'OPEN') -and ($r.Text -match 'DRY RUN')
if (-not $ok) { $failures += "case 7: -DryRun wrote something (exit=$($r.Code), changed=$($before -ne $after), backups=$bak, status=$(Get-Status 'B5-0300'))" }
$results += [pscustomobject]@{ N=7; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 8: exactly one line differs; CRLF preserved --------------------
Reset-Sandbox $false
$beforeBytes = [System.IO.File]::ReadAllBytes($sbLedger)
$beforeLines = [System.IO.File]::ReadAllText($sbLedger) -split "`r`n"
$r = Invoke-Flip @('-Id','B5-0202c','-NewStatus','BLOCKED')
$afterBytes = [System.IO.File]::ReadAllBytes($sbLedger)
$afterLines = [System.IO.File]::ReadAllText($sbLedger) -split "`r`n"
$diff = 0
for ($i=0; $i -lt [Math]::Min($beforeLines.Count,$afterLines.Count); $i++) { if ($beforeLines[$i] -ne $afterLines[$i]) { $diff++ } }
$crlfBefore = @($beforeBytes | Where-Object { $_ -eq 13 }).Count
$crlfAfter = @($afterBytes | Where-Object { $_ -eq 13 }).Count
$ok = ($r.Code -eq 0) -and ($diff -eq 1) -and ($crlfBefore -eq $crlfAfter) -and ($crlfAfter -gt 0)
if (-not $ok) { $failures += "case 8: expected 1 differing line with CRLF preserved (diff=$diff, crlf $crlfBefore->$crlfAfter)" }
$results += [pscustomobject]@{ N=8; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 9: an unknown parameter is rejected ----------------------------
Reset-Sandbox $false
$r = Invoke-Flip @('-Id','B5-0202','-NewStatus','BLOCKED','-NotAParameter','x')
$ok = ($r.Code -ne 0) -and ($r.Text -match 'A parameter cannot be found')
if (-not $ok) { $failures += ("case 9: unknown parameter was not rejected (exit={0}); output was: {1}" -f $r.Code, ($r.Text.Trim() -replace '\s+', ' ')) }
$results += [pscustomobject]@{ N=9; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 10: a live claim held by the CALLER is not a blocker ------------
# The agent that holds a claim is the agent expected to close the row out,
# and this tool is how it does that. Only another agent's claim blocks.
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0300.json'), '{"task":"B5-0300","agent_id":"me-agent-01","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE','-AgentId','me-agent-01')
$ok = ($r.Code -eq 0) -and ((Get-Status 'B5-0300') -eq 'DONE')
if (-not $ok) { $failures += ("case 10: the caller's own live claim blocked the flip (exit={0}, status={1})" -f $r.Code, (Get-Status 'B5-0300')) }
$results += [pscustomobject]@{ N=10; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 11: a live claim by ANOTHER agent still blocks, even when the ----
#     caller names a different agent id -----------------------------------
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0300.json'), '{"task":"B5-0300","agent_id":"other-agent-99","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$before = [System.IO.File]::ReadAllText($sbLedger)
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE','-AgentId','me-agent-01')
$after = [System.IO.File]::ReadAllText($sbLedger)
$ok = ($r.Code -ne 0) -and ($before -eq $after) -and ((Get-Status 'B5-0300') -eq 'OPEN')
if (-not $ok) { $failures += ("case 11: another agent's live claim did not block the flip (exit={0}, status={1})" -f $r.Code, (Get-Status 'B5-0300')) }
$results += [pscustomobject]@{ N=11; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 12: a claim on the SIBLING id must not block the parent -------
# The claim filename is matched exactly. A prefix match would let B5-0202c's
# claim block a flip of B5-0202.
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0202c.json'), '{"task":"B5-0202c","agent_id":"other-agent-99","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$r = Invoke-Flip @('-Id','B5-0202','-NewStatus','BLOCKED')
$ok = ($r.Code -eq 0) -and ((Get-Status 'B5-0202') -eq 'BLOCKED')
if (-not $ok) { $failures += ("case 12: a sibling id's claim blocked the parent id (exit={0}, status={1})" -f $r.Code, (Get-Status 'B5-0202')) }
$results += [pscustomobject]@{ N=12; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 13: a claim with NO readable agent_id blocks the flip ----------
# An unknown owner must block. Treating a malformed claim as "mine" would
# guess in the unsafe direction.
Reset-Sandbox $true
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0300.json'), '{"task":"B5-0300","started_utc":"2026-10-19T18:00:00Z","ttl_min":30}', (New-Object System.Text.UTF8Encoding($false)))
$before = [System.IO.File]::ReadAllText($sbLedger)
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE')
$after = [System.IO.File]::ReadAllText($sbLedger)
$ok = ($r.Code -ne 0) -and ($before -eq $after) -and ((Get-Status 'B5-0300') -eq 'OPEN')
if (-not $ok) { $failures += ("case 13: a claim with no agent_id did not block the flip (exit={0}, status={1})" -f $r.Code, (Get-Status 'B5-0300')) }
$results += [pscustomobject]@{ N=13; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 14: an OPEN freeze-window row blocks an unblocking flip ---------
# B5-0048. Flipping a frozen-scope row to OPEN would stage a claimable row
# whose claim new-claim would then refuse; the flip itself is refused and
# must name the freeze row. A closing flip (case 15) is never blocked.
Reset-Sandbox $false
Set-SandboxLedger @(
  '| ID | Status | Task | Scope | Claim | Report |',
  '|---|---|---|---|---|---|',
  '| B5-0202 | OPEN | parent row | tooling | - | - |',
  '| B5-0202c | OPEN | sibling row | tooling | - | - |',
  '| B5-0404 | OPEN | freeze window: WP-xx cross-scope rename, no other claim may be created | tooling | - | - |',
  '| B5-0300 | BLOCKED | subject row | tooling | - | - |'
)
$before = [System.IO.File]::ReadAllText($sbLedger)
$r = Invoke-Flip @('-Id','B5-0300','-NewStatus','OPEN')
$after = [System.IO.File]::ReadAllText($sbLedger)
$bak = @(Get-ChildItem $sbBak -EA SilentlyContinue).Count
$ok = ($r.Code -ne 0) -and ($before -eq $after) -and ($bak -eq 0) -and ((Get-Status 'B5-0300') -eq 'BLOCKED') -and ($r.Text -match 'frozen') -and ($r.Text -match 'B5-0404')
if (-not $ok) { $failures += ("case 14: a freeze-window row did not block the unblocking flip (exit={0}, status={1}, backups={2})" -f $r.Code, (Get-Status 'B5-0300'), $bak) }
$results += [pscustomobject]@{ N=14; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 15: closing the freeze row lifts the freeze ---------------------
# A guard that cannot be cleared is not a guard. The freeze row's own DONE
# flip must succeed (DONE needs a matching report), and afterwards the same
# unblocking flip that case 14 refused must succeed.
Reset-Sandbox $false
Set-SandboxLedger @(
  '| ID | Status | Task | Scope | Claim | Report |',
  '|---|---|---|---|---|---|',
  '| B5-0202 | OPEN | parent row | tooling | - | - |',
  '| B5-0202c | OPEN | sibling row | tooling | - | - |',
  '| B5-0404 | OPEN | freeze window: WP-xx cross-scope rename, no other claim may be created | tooling | - | - |',
  '| B5-0300 | BLOCKED | subject row | tooling | - | - |'
)
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/REPORTS/2026-10-26-me-agent-01-B5-0404.md'), '# r', (New-Object System.Text.UTF8Encoding($false)))
$r1 = Invoke-Flip @('-Id','B5-0404','-NewStatus','DONE')
$r2 = Invoke-Flip @('-Id','B5-0300','-NewStatus','OPEN')
$ok = ($r1.Code -eq 0) -and ((Get-Status 'B5-0404') -eq 'DONE') -and ($r2.Code -eq 0) -and ((Get-Status 'B5-0300') -eq 'OPEN')
if (-not $ok) { $failures += ("case 15: closing the freeze row did not lift the freeze (done exit={0}, reopen exit={1}, statuses {2}/{3})" -f $r1.Code, $r2.Code, (Get-Status 'B5-0404'), (Get-Status 'B5-0300')) }
$results += [pscustomobject]@{ N=15; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 16: new-claim refuses a frozen scope; the freeze row itself -----
#     stays claimable ------------------------------------------------------
# The freeze contract's enforcement point is new-claim (CLAIMS/README.md
# refusal #6). The copy under test is the REAL new-claim.ps1 invoked inside
# the sandbox layout, so its $PSScriptRoot-derived ledger and claims paths
# resolve inside the sandbox, never the repository.
Reset-Sandbox $false
Set-SandboxLedger @(
  '| ID | Status | Task | Scope | Claim | Report |',
  '|---|---|---|---|---|---|',
  '| B5-0202 | OPEN | parent row | tooling | - | - |',
  '| B5-0202c | OPEN | sibling row | tooling | - | - |',
  '| B5-0404 | OPEN | freeze window: WP-xx cross-scope rename, no other claim may be created | tooling | - | - |',
  '| B5-0300 | OPEN | subject row | tooling | - | - |'
)
Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'new-claim.ps1') -Destination (Join-Path $sb '.agent/tools/new-claim.ps1') -Force
$sbNewClaim = Join-Path $sb '.agent/tools/new-claim.ps1'
$old = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
  $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbNewClaim -TaskId B5-0300 -AgentId 'other-agent-99' -Scope tooling -Javac 25.0.4.1 2>&1
  $c1 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$flat1 = (($out | ForEach-Object { [string]$_ }) -join ' ') -replace '\s+', ' '
$claimWritten = Test-Path -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0300.json')
$ok = ($c1 -ne 0) -and (-not $claimWritten) -and ($flat1 -match 'frozen') -and ($flat1 -match 'B5-0404')
if (-not $ok) { $failures += ("case 16a: new-claim did not refuse the frozen scope (exit={0}, claimWritten={1})" -f $c1, $claimWritten) }
# the freeze row itself: claimable, so its worker can hold and close it
Remove-Item (Join-Path $sb '.agent/CLAIMS/*') -Force -EA SilentlyContinue
$ErrorActionPreference = 'Continue'
try {
  $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbNewClaim -TaskId B5-0404 -AgentId 'other-agent-99' -Scope tooling -Javac 25.0.4.1 2>&1
  $c2 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$freezeClaimWritten = Test-Path -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0404.json')
$ok = $ok -and ($c2 -eq 0) -and $freezeClaimWritten
if (-not $ok) { $failures += ("case 16b: the freeze row itself was not claimable (exit={0}, claimWritten={1})" -f $c2, $freezeClaimWritten) }
$results += [pscustomobject]@{ N=16; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 17: new-claim refuses a -Scope that omits a scope in the row cell --
#     (the B5-0292 bypass) --------------------------------------------------
# The overlap guard tests -Scope against OTHER claims only; a caller could name
# just the free subset and claim a row whose full scope is partly held. Here the
# subject row B5-0300 is 'resources,docs', a live claim by another agent holds
# 'docs', and the caller names only 'resources'. Before B5-0292 this returned
# CREATED; it must now be refused and name the row cell and the missing scope.
Reset-Sandbox $false
Set-SandboxLedger @(
  '| ID | Status | Task | Scope | Claim | Report |',
  '|---|---|---|---|---|---|',
  '| B5-0202 | OPEN | parent row | tooling | - | - |',
  '| B5-0202c | OPEN | sibling row | tooling | - | - |',
  '| B5-0404 | OPEN | freeze window: WP-xx cross-scope rename, no other claim may be created | tooling | - | - |',
  '| B5-0300 | OPEN | subject row | resources,docs | - | - |'
)
# a live claim by another agent holds 'docs' on its own OPEN row
[System.IO.File]::WriteAllText((Join-Path $sb '.agent/CLAIMS/B5-0202.json'), '{"task":"B5-0202","agent_id":"other-agent-99","started_utc":"2026-10-19T18:00:00Z","ttl_min":30,"scope":["docs"],"javac":"25.0.4.1"}', (New-Object System.Text.UTF8Encoding($false)))
Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'new-claim.ps1') -Destination (Join-Path $sb '.agent/tools/new-claim.ps1') -Force
$sbNewClaim = Join-Path $sb '.agent/tools/new-claim.ps1'
$old = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
  $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbNewClaim -TaskId B5-0300 -AgentId 'claimant-17' -Scope resources -Javac 25.0.4.1 2>&1
  $c17 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$flat17 = (($out | ForEach-Object { [string]$_ }) -join ' ') -replace '\s+', ' '
$w17 = Test-Path -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0300.json')
$ok = ($c17 -ne 0) -and (-not $w17) -and ($flat17 -match 'B5-0292') -and ($flat17 -match 'docs') -and ($flat17 -match 'resources,docs')
if (-not $ok) { $failures += ("case 17: new-claim did NOT refuse a -Scope omitting a row-cell scope (exit={0}, claimWritten={1})" -f $c17, $w17) }
$results += [pscustomobject]@{ N=17; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 18: a -Scope naming a scope OUTSIDE the row cell is refused -------
# Same sandbox; B5-0300's cell is 'resources,docs' but the caller names 'model',
# which the row does not own. A claim must not hold a scope no row grants.
Reset-Sandbox $false
Set-SandboxLedger @(
  '| ID | Status | Task | Scope | Claim | Report |',
  '|---|---|---|---|---|---|',
  '| B5-0202 | OPEN | parent row | tooling | - | - |',
  '| B5-0202c | OPEN | sibling row | tooling | - | - |',
  '| B5-0404 | OPEN | freeze window: WP-xx cross-scope rename, no other claim may be created | tooling | - | - |',
  '| B5-0300 | OPEN | subject row | resources,docs | - | - |'
)
$old = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
  $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbNewClaim -TaskId B5-0300 -AgentId 'claimant-18' -Scope model -Javac 25.0.4.1 2>&1
  $c18 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$flat18 = (($out | ForEach-Object { [string]$_ }) -join ' ') -replace '\s+', ' '
$w18 = Test-Path -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0300.json')
$ok = ($c18 -ne 0) -and (-not $w18) -and ($flat18 -match 'B5-0292') -and ($flat18 -match 'model')
if (-not $ok) { $failures += ("case 18: new-claim did NOT refuse a -Scope outside the row cell (exit={0}, claimWritten={1})" -f $c18, $w18) }
$results += [pscustomobject]@{ N=18; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 19: a claim naming EXACTLY the row's full scope set still succeeds -
# The guard must not be "refuse everything". B5-0300 is 'resources,docs' and the
# caller names both: CREATED, and the claim file exists with the right scope.
Reset-Sandbox $false
Set-SandboxLedger @(
  '| ID | Status | Task | Scope | Claim | Report |',
  '|---|---|---|---|---|---|',
  '| B5-0202 | OPEN | parent row | tooling | - | - |',
  '| B5-0202c | OPEN | sibling row | tooling | - | - |',
  '| B5-0404 | OPEN | freeze window: WP-xx cross-scope rename, no other claim may be created | tooling | - | - |',
  '| B5-0300 | OPEN | subject row | resources,docs | - | - |'
)
$old = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
  $out = & powershell -NoProfile -ExecutionPolicy Bypass -Command "& '$sbNewClaim' -TaskId B5-0300 -AgentId 'claimant-19' -Scope 'resources','docs' -Javac 25.0.4.1" 2>&1
  $c19 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$w19 = Test-Path -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0300.json')
$scopes19 = @()
if ($w19) { try { $scopes19 = @((Get-Content -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0300.json') -Raw | ConvertFrom-Json).scope) } catch { $scopes19 = @() } }
$ok = ($c19 -eq 0) -and $w19 -and (($scopes19 -join ',') -eq 'resources,docs')
if (-not $ok) { $failures += ("case 19: new-claim refused a claim naming exactly the row's full scope (exit={0}, claimWritten={1}, scopes={2})" -f $c19, $w19, ($scopes19 -join ',')) }
$results += [pscustomobject]@{ N=19; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 20: a single-scope row claimed with that one scope still succeeds --
# B5-0202 is 'tooling'; -Scope tooling must still claim (the common case).
Reset-Sandbox $false
$old = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
  $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbNewClaim -TaskId B5-0202 -AgentId 'claimant-20' -Scope tooling -Javac 25.0.4.1 2>&1
  $c20 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$w20 = Test-Path -LiteralPath (Join-Path $sb '.agent/CLAIMS/B5-0202.json')
$ok = ($c20 -eq 0) -and $w20
if (-not $ok) { $failures += ("case 20: new-claim refused a single-scope row claimed with its one scope (exit={0}, claimWritten={1})" -f $c20, $w20) }
$results += [pscustomobject]@{ N=20; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 21: a flip CREATES the R2 artifact, and the checker then passes ---
# B5-0309. test-report-required.ps1 fails R2 when
# .agent/RESCUE/ledger-backup-<date>.json is absent for the ledger's mtime
# date, and before this change NOTHING created it - the checker was its only
# reference - so every ledger write needed the artifact by hand. This case
# asserts the whole chain: flip -> artifact -> checker exits 0.
Reset-Sandbox $true
$pre21 = [System.IO.File]::ReadAllBytes($sbLedger)
$r21 = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE')
$date21 = (Get-Item -LiteralPath $sbLedger).LastWriteTimeUtc.Date.ToString('yyyy-MM-dd')
$p21 = Join-Path $sb (".agent/RESCUE/ledger-backup-$date21.json")
$bytes21 = @()
if (Test-Path -LiteralPath $p21) { $bytes21 = [System.IO.File]::ReadAllBytes($p21) }
$same21 = Test-BytesEqual $pre21 $bytes21
# The real checker, copied into the sandbox layout so its $PSScriptRoot-derived
# paths resolve inside the sandbox and never against the repository.
Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'test-report-required.ps1') -Destination (Join-Path $sb '.agent/tools/test-report-required.ps1') -Force
$sbCheck = Join-Path $sb '.agent/tools/test-report-required.ps1'
$old = $ErrorActionPreference
$ErrorActionPreference = 'Continue'
try {
  $out21 = & powershell -NoProfile -ExecutionPolicy Bypass -File $sbCheck 2>&1
  $c21 = $LASTEXITCODE
} finally { $ErrorActionPreference = $old }
$flat21 = (($out21 | ForEach-Object { [string]$_ }) -join ' ') -replace '\s+', ' '
$ok = ($r21.Code -eq 0) -and $same21 -and ($c21 -eq 0) -and ($flat21 -match 'PASS R2') -and ((Get-Status 'B5-0300') -eq 'DONE')
if (-not $ok) { $failures += ("case 21: flip did not create an exact R2 artifact the checker accepts (exit={0}, exactCopy={1}, checkerExit={2}, r2pass={3})" -f $r21.Code, $same21, $c21, ($flat21 -match 'PASS R2')) }
$results += [pscustomobject]@{ N=21; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 22: a SECOND flip the same day leaves ONE byte-identical artifact -
# The artifact is written once per day and never overwritten: no duplicate, and
# no corruption by the later flip.
Reset-Sandbox $true
$pre22 = [System.IO.File]::ReadAllBytes($sbLedger)
$r22a = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE')
$p22 = Join-Path $sb (".agent/RESCUE/ledger-backup-" + (Get-Item -LiteralPath $sbLedger).LastWriteTimeUtc.Date.ToString('yyyy-MM-dd') + ".json")
$bytesA = @()
if (Test-Path -LiteralPath $p22) { $bytesA = [System.IO.File]::ReadAllBytes($p22) }
$r22b = Invoke-Flip @('-Id','B5-0202','-NewStatus','BLOCKED')
$art22 = @(Get-RescueArtifacts (Join-Path $sb '.agent/RESCUE'))
$bytesB = @()
if (Test-Path -LiteralPath $p22) { $bytesB = [System.IO.File]::ReadAllBytes($p22) }
$ok = ($r22a.Code -eq 0) -and ($r22b.Code -eq 0) -and ($art22.Count -eq 1) -and `
      (Test-BytesEqual $pre22 $bytesA) -and (Test-BytesEqual $bytesA $bytesB) -and `
      ((Get-Status 'B5-0300') -eq 'DONE') -and ((Get-Status 'B5-0202') -eq 'BLOCKED')
if (-not $ok) { $failures += ("case 22: a second same-day flip duplicated or corrupted the artifact (artifacts={0}, exactPreCopy={1}, unchangedBySecondFlip={2})" -f $art22.Count, (Test-BytesEqual $pre22 $bytesA), (Test-BytesEqual $bytesA $bytesB)) }
$results += [pscustomobject]@{ N=22; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

# --- case 23: a REFUSED flip creates NO artifact --------------------------
# The artifact is written after the refusal checks. Writing it before them is
# defect 2 in this tool's own header (a refused flip still left a backup), and
# it would leave a backup of a state the flip never changed.
Reset-Sandbox $false
$before23 = [System.IO.File]::ReadAllText($sbLedger)
$r23 = Invoke-Flip @('-Id','B5-0300','-NewStatus','DONE')
$after23 = [System.IO.File]::ReadAllText($sbLedger)
$art23 = @(Get-RescueArtifacts (Join-Path $sb '.agent/RESCUE'))
$ok = ($r23.Code -ne 0) -and ($before23 -eq $after23) -and ($art23.Count -eq 0) -and ((Get-Status 'B5-0300') -eq 'OPEN')
if (-not $ok) { $failures += ("case 23: a refused flip created an R2 artifact (exit={0}, artifacts={1}, changed={2})" -f $r23.Code, $art23.Count, ($before23 -ne $after23)) }
$results += [pscustomobject]@{ N=23; Verdict=$(if($ok){'PASS'}else{'FAIL'}) }

Write-Output '=== flip-ledger acceptance (sandboxed) ==='
foreach ($x in $results) { Write-Output ("  [{0}] case {1}" -f $x.Verdict, $x.N) }
Write-Output ''
if ($failures.Count -gt 0) {
  Write-Output ("FAIL: {0} of {1} case(s) failed" -f $failures.Count, $results.Count)
  foreach ($f in $failures) { Write-Output ("  - {0}" -f $f) }
  Remove-Item -LiteralPath $sb -Recurse -Force -EA SilentlyContinue
  exit 1
}
Write-Output ("PASS: {0}/{1} cases" -f $results.Count, $results.Count)
Remove-Item -LiteralPath $sb -Recurse -Force -EA SilentlyContinue
exit 0
