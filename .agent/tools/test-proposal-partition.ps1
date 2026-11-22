<#
.SYNOPSIS
  Fail-proof probe for check-proposal-partition.ps1 (B5-0233).

.DESCRIPTION
  The pass-2 review found the proposal stating 102 transcription ids while the
  ledger encoded the live 91, and nothing complained. The checker that now
  compares them is only worth its runtime if it fails when they disagree, so
  this probe corrupts a copy of the real proposal in four independent ways and
  requires a non-zero exit for each, then requires zero on the real tree.

  Cases:
    R1  an id removed from Appendix A            -> must FAIL (P1, P6)
    R2  a section 4.1 count inflated by one      -> must FAIL (P8)
    R3  an id removed from a section 4.1 row     -> must FAIL (P6, P10)
    R4  the Appendix A heading count changed     -> must FAIL (P4)
    G   the live proposal and ledger             -> must PASS

.NOTES
  Exits 0 when every expectation holds, 1 otherwise. Hermetic: fixtures are
  copies under the system temp directory, removed afterwards. The live ledger
  and card data are read but never written.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$checker = Join-Path $PSScriptRoot 'check-proposal-partition.ps1'
$liveProposal = Join-Path $repoRoot 'docs/proposals/proposal-starter-deck-card-transcription-and-implementation-v1.md'
$work = Join-Path ([System.IO.Path]::GetTempPath()) ('b5-partition-' + [guid]::NewGuid().ToString('N').Substring(0, 8))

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

function Invoke-Checker {
    param([string]$ProposalPath)
    $out = & powershell -NoProfile -ExecutionPolicy Bypass -File $checker -ProposalPath $ProposalPath -Quiet 2>&1
    return [pscustomobject]@{ Exit = $LASTEXITCODE; Output = ($out -join ' | ') }
}

function New-Mutation {
    param([string]$Name, [string]$Old, [string]$New)

    $text = Get-Content -LiteralPath $liveProposal -Raw -Encoding UTF8
    if ($text.IndexOf($Old) -lt 0) {
        throw ("fixture '{0}': anchor not found in the live proposal - the probe needs updating: {1}" -f $Name, $Old)
    }
    $mutated = $text.Replace($Old, $New)
    $path = Join-Path $work ($Name + '.md')
    [System.IO.File]::WriteAllText($path, $mutated, (New-Object System.Text.UTF8Encoding($false)))
    return $path
}

try {
    New-Item -ItemType Directory -Path $work -Force | Out-Null
    Write-Host '=== PROPOSAL-PARTITION PROBE (B5-0233) ==='

    # R1: Appendix A loses one id
    $p1 = New-Mutation 'r1' "| ``aftermath_approval_of_the_grey`` |" ''
    $res1 = Invoke-Checker -ProposalPath $p1
    Check 'R1 an id removed from Appendix A is caught' ($res1.Exit -ne 0) ("exit=" + $res1.Exit)

    # R2: a section 4.1 count inflated by one
    $p2 = New-Mutation 'r2' '| B5-0206 | aftermath (part 1) | 10 |' '| B5-0206 | aftermath (part 1) | 11 |'
    $res2 = Invoke-Checker -ProposalPath $p2
    Check 'R2 an inflated section 4.1 count is caught' ($res2.Exit -ne 0) ("exit=" + $res2.Exit)

    # R3: an id removed from a section 4.1 row
    $p3 = New-Mutation 'r3' '`aftermath_approval_of_the_grey` ' ''
    $res3 = Invoke-Checker -ProposalPath $p3
    Check 'R3 an id removed from a section 4.1 row is caught' ($res3.Exit -ne 0) ("exit=" + $res3.Exit)

    # R4: the Appendix A heading count
    $p4 = New-Mutation 'r4' '## Appendix A - starter cards missing from `scan-data.json` (35)' '## Appendix A - starter cards missing from `scan-data.json` (34)'
    $res4 = Invoke-Checker -ProposalPath $p4
    Check 'R4 a stale Appendix A heading count is caught' ($res4.Exit -ne 0) ("exit=" + $res4.Exit)

    # G: the live tree
    $resG = Invoke-Checker -ProposalPath $liveProposal
    Check 'G the live proposal and ledger pass' ($resG.Exit -eq 0) ($resG.Output)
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
