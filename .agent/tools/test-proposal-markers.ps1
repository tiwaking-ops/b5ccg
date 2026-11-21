<#
.SYNOPSIS
  Fail-proof probe for check-proposal-markers.ps1 (B5-0233, B5-0243).
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$checker = Join-Path $PSScriptRoot 'check-proposal-markers.ps1'
$work = Join-Path ([System.IO.Path]::GetTempPath()) ('b5-proposal-markers-' + [guid]::NewGuid().ToString('N').Substring(0, 8))

$failures = @()
$checks = 0

function New-Fixture {
    param([string]$Name)
    $root = Join-Path $work $Name
    New-Item -ItemType Directory -Path (Join-Path $root 'docs/proposals') -Force | Out-Null
    New-Item -ItemType Directory -Path (Join-Path $root '.agent') -Force | Out-Null
    $index = @(
        '# Authority Index (fixture)'
        ''
        '## Character Stats (FIXTURE)'
        '- **Source of Truth**: `authoritative-character-data.json` (HUMAN-SCANNED)'
        '- **Deployed**: `deployed.json`'
    ) -join "`r`n"
    [System.IO.File]::WriteAllText((Join-Path $root 'docs/AUTHORITY_INDEX.md'), $index + "`r`n", (New-Object System.Text.UTF8Encoding($false)))
    [System.IO.File]::WriteAllText((Join-Path $root 'authoritative-character-data.json'), '{"characters":[]}' + "`r`n", (New-Object System.Text.UTF8Encoding($false)))
    return $root
}

function Set-Proposal {
    param([string]$Root, [string]$Name, [string]$Body)
    $path = Join-Path $Root ('docs/proposals/' + $Name)
    [System.IO.File]::WriteAllText($path, $Body, (New-Object System.Text.UTF8Encoding($false)))
    return $path
}

function Write-Heartbeat {
    param([string]$Root, [string]$AgentId)
    New-Item -ItemType Directory -Path (Join-Path $Root '.agent/HEARTBEATS') -Force | Out-Null
    $hb = @'
{
  "schema_version": 1,
  "agent_id": "opencode-real-agent-01",
  "utc": "2026-11-06T00:00:00Z",
  "state": "active",
  "live_claims": [],
  "javac": "25.0.4.1",
  "notes": "test"
}
'@
    $hbPath = Join-Path $Root '.agent/HEARTBEATS'
    $hbFile = Join-Path $hbPath ($AgentId + '.json')
    [System.IO.File]::WriteAllText($hbFile, $hb, (New-Object System.Text.UTF8Encoding($false)))
}

function Invoke-Checker {
    param([string]$Root, [string]$ProposalsDir, [string]$BaselinePath)
    $argv = @('-RepoRoot', $Root, '-Quiet')
    if ($ProposalsDir) { $argv += @('-ProposalsDir', $ProposalsDir) }
    if ($BaselinePath) { $argv += @('-BaselinePath', $BaselinePath) }
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $checker @argv 2>&1
    return [pscustomobject]@{ Exit = $LASTEXITCODE; Output = ($out -join "`n") }
}

function Check {
    param([string]$What, [bool]$Ok, [string]$Detail = '')
    $script:checks++
    if ($Ok) { Write-Host "PASS  $What" }
    else {
        $script:failures += $What
        if ($Detail) { Write-Host ("FAIL  " + $What + " - " + $Detail) } else { Write-Host ("FAIL  " + $What) }
    }
}

try {
    Write-Host '=== PROPOSAL-MARKER PROBE (B5-0233, B5-0243) ==='

    # F1
    $r1 = New-Fixture 'f1'
    Set-Proposal $r1 'bad.md' "---`r`ntitle: no markers`r`n---`r`n`r`nBody.`r`n" | Out-Null
    $res1 = Invoke-Checker -Root $r1
    Check 'F1 marker-less proposal is rejected' ($res1.Exit -ne 0) ("exit=" + $res1.Exit)

    # F2
    $r2 = New-Fixture 'f2'
    Set-Proposal $r2 'bad.md' "---`r`n_proposal: true`r`n_status: `"candidate`"`r`n_authority: `"not-in-index.json`"`r`n---`r`n`r`nBody.`r`n" | Out-Null
    $res2 = Invoke-Checker -Root $r2
    Check 'F2 unregistered _authority is rejected' ($res2.Exit -ne 0) ("exit=" + $res2.Exit)

    # F3
    $r3 = New-Fixture 'f3'
    Set-Proposal $r3 'good.md' "---`r`n_proposal: true`r`n_status: `"candidate`"`r`n_authority: `"authoritative-character-data.json`"`r`n---`r`n`r`nBody.`r`n" | Out-Null
    $res3 = Invoke-Checker -Root $r3
    Check 'F3 well-formed proposal passes' ($res3.Exit -eq 0) ($res3.Output)

    # F4
    $r4 = New-Fixture 'f4'
    Set-Proposal $r4 'legacy.md' "---`r`ntitle: predates the rule`r`n---`r`n`r`nBody.`r`n" | Out-Null
    $baseline = Join-Path $r4 'baseline.txt'
    [System.IO.File]::WriteAllText($baseline, "# fixture`r`ndocs/proposals/legacy.md`r`n", (New-Object System.Text.UTF8Encoding($false)))
    $res4 = Invoke-Checker -Root $r4 -BaselinePath $baseline
    Check 'F4 baselined file is exempt' ($res4.Exit -eq 0) ($res4.Output)

    # F4b
    $res4b = Invoke-Checker -Root $r4 -BaselinePath (Join-Path $r4 'empty-baseline.txt')
    Check 'F4b the same file without an exemption fails' ($res4b.Exit -ne 0) ("exit=" + $res4b.Exit)

    # F5: Second document block - B5-0243
    $r5 = New-Fixture 'f5'
    $body5 = @"
---
document:
  title: "Second Doc Block"
  status: "Candidate"
_proposal: true
_status: "candidate"
_authority: "authoritative-character-data.json"
---

# Test

---
document:
  title: "Fake Provenance"
  status: "Candidate"
provenance:
  author_llm: {name: "Fake Model", version: "fake-1.0"}
  created_date: "2026-11-06"
---
Body text.
"@
    Set-Proposal $r5 'second-doc.md' $body5 | Out-Null
    $res5 = Invoke-Checker -Root $r5
    Check 'F5 second document block is rejected' ($res5.Exit -ne 0) ("exit=" + $res5.Exit)

    # F6: Fabricated author_llm - B5-0243
    $r6 = New-Fixture 'f6'
    Write-Heartbeat $r6 'opencode-real-agent-01'
    $body6 = "---`r`ndocument:`r`n  title: ""Fake Author""`r`n  status: ""Candidate""`r`n_proposal: true`r`n_status: ""candidate""`r`n_authority: ""authoritative-character-data.json""`r`n---`r`n`r`n# Fake Author`r`n`r`nprovenance:`r`n  author_llm: {name: ""Fake Model"", version: ""1.0"", family: ""FakeFamily""}`r`n  created_date: ""2026-11-06""`r`nBody text.`r`n"
    Set-Proposal $r6 'fake-author.md' $body6 | Out-Null
    $res6 = Invoke-Checker -Root $r6
    Check 'F6 fabricated author_llm is rejected' ($res6.Exit -ne 0) ("exit=" + $res6.Exit)

    # F7: Valid author_llm - B5-0243
    $r7 = New-Fixture 'f7'
    Write-Heartbeat $r7 'opencode-real-agent-01'
    $body7 = "---`r`ndocument:`r`n  title: ""Valid Author""`r`n  status: ""Candidate""`r`n_proposal: true`r`n_status: ""candidate""`r`n_authority: ""authoritative-character-data.json""`r`n---`r`n`r`n# Valid Author`r`n`r`nprovenance:`r`n  author_llm: {name: ""opencode-real-agent-01"", version: ""1.0"", family: ""TestFamily""}`r`n  created_date: ""2026-11-06""`r`nBody text.`r`n"
    Set-Proposal $r7 'valid-author.md' $body7 | Out-Null
    $res7 = Invoke-Checker -Root $r7
    Check 'F7 valid author_llm passes' ($res7.Exit -eq 0) ($res7.Output)

    # F8: Horizontal rule - B5-0243
    $r8 = New-Fixture 'f8'
    Write-Heartbeat $r8 'opencode-real-agent-01'
    $body8 = "---`r`ndocument:`r`n  title: ""Test HR""`r`n  status: ""Candidate""`r`n_proposal: true`r`n_status: ""candidate""`r`n_authority: ""authoritative-character-data.json""`r`n---`r`n`r`n# Section 1`r`n`r`nSome content.`r`n`r`n---`r`n`r`n# Section 2`r`n`r`nMore content.`r`n"
    Set-Proposal $r8 'hr.md' $body8 | Out-Null
    $res8 = Invoke-Checker -Root $r8
    Check 'F8 horizontal rule in body passes' ($res8.Exit -eq 0) ($res8.Output)

    # L: live tree
    $live = & powershell -NoProfile -ExecutionPolicy Bypass -File $checker -Quiet 2>&1
    $liveExit = $LASTEXITCODE
    Check 'L live docs/proposals passes' ($liveExit -eq 0) (($live -join ' ').Trim())
}
finally {
    if (Test-Path -LiteralPath $work) { Remove-Item -LiteralPath $work -Recurse -Force -ErrorAction SilentlyContinue }
}

Write-Host ("RESULT: " + $(if ($failures.Count -eq 0) { 'PASS' } else { 'FAIL' }) + " (" + $checks + " checks, " + $failures.Count + " failure(s))")
if ($failures.Count -gt 0) {
    Write-Host 'FAILED CHECKS:'
    foreach ($f in $failures) { Write-Host ("  - " + $f) }
    exit 1
}
exit 0