<#
.SYNOPSIS
  B5-0255 probe (repointed by B5-0262, 2026-11-13): verifies that every CHARACTER
  card in b5ccg/resources/cards/premiere.json has a matching entry in the
  registered Source of Truth on all canonical fields (diplomacy, intrigue, psi,
  leadership, isAmbassador, cost), and that the SoT carries every character from
  the pool (92 total: the 4 human-scanned originals plus the 88 imported per B5-0255).

.DESCRIPTION
  The authority was moved 2026-11-13 (B5-0262, owner decision): the designated
  SoT for the PREMIERE pool is now authoritative-premiere-card-data.json
  (status Authoritative, source "HUMAN-OWNER-VERIFIED (scan-derived build; Tiwa
  Pene, 2026-11-12, v1.4)"), superseding authoritative-character-data.json.
  This probe keeps its B5-0255 red-then-green contract and simply reads the new
  SoT; its checks and strictness are unchanged.

  Exits 0 when the deployment is aligned, 1 otherwise.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

$repoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$premierePath = Join-Path $repoRoot 'b5ccg/resources/cards/premiere.json'
$authPath = Join-Path $repoRoot 'authoritative-premiere-card-data.json'
$canonicalFields = @('diplomacy', 'intrigue', 'psi', 'leadership', 'isAmbassador', 'cost')
$expectedCharacterCount = 92

$failures = @()

function Test-JsonFile {
    param([string]$Path, [string]$Label)
    if (-not (Test-Path -LiteralPath $Path)) {
        $failures += "${Label}: file not found at ${Path}"
        return $null
    }
    try {
        return Get-Content -Raw -LiteralPath $Path | ConvertFrom-Json
    } catch {
        $failures += "${Label}: invalid JSON at ${Path} -- $($_.Exception.Message)"
        return $null
    }
}

$premiere = Test-JsonFile $premierePath 'premiere.json'
$auth = Test-JsonFile $authPath 'authoritative-premiere-card-data.json'

if ($premiere -and $auth) {
    $authChars = @($auth.cards | Where-Object { $_.type -eq 'CHARACTER' })
    $depCards = @($premiere.cards | Where-Object { $_.kind -eq 'CHARACTER' -or $_.type -eq 'CHARACTER' })

    # 1. The authoritative file must carry every character from the pool.
    if ($authChars.Count -ne $expectedCharacterCount) {
        $failures += "authoritative-premiere-card-data.json carries $($authChars.Count) CHARACTER records, expected $expectedCharacterCount"
    }

    # 2. Every deployed CHARACTER card must exist in authoritative.
    $missing = @()
    foreach ($dc in $depCards) {
        $found = $authChars | Where-Object { $_.id -eq $dc.id }
        if (-not $found) {
            $missing += $dc.id
        }
    }
    if ($missing.Count -gt 0) {
        $failures += "premiere.json CHARACTER cards absent from authoritative-premiere-card-data.json: $(($missing -join ', '))"
    }

    # 3. Every deployed CHARACTER card must match authoritative on all canonical fields.
    $fieldMismatches = @()
    foreach ($dc in $depCards) {
        $ac = $authChars | Where-Object { $_.id -eq $dc.id } | Select-Object -First 1
        if (-not $ac) { continue }
        foreach ($f in $canonicalFields) {
            $av = $ac.$f
            $dv = if ($dc.PSObject.Properties.Name -contains $f) { $dc.$f } else { $null }
            $avStr = if ($av -eq $null) { 'NULL' } else { [string]$av }
            $dvStr = if ($dv -eq $null) { 'NULL' } else { [string]$dv }
            if ($avStr -ne $dvStr) {
                $fieldMismatches += "$($dc.id).${f}: auth=$avStr deployed=$dvStr"
            }
        }
    }
    if ($fieldMismatches.Count -gt 0) {
        $failures += "canonical-field mismatches between premiere.json and authoritative-premiere-card-data.json: $(($fieldMismatches -join '; '))"
    }
}

if ($failures.Count -gt 0) {
    Write-Output "[FAIL] test-data-alignment.ps1 (B5-0255 probe, repointed B5-0262)"
    foreach ($f in $failures) { Write-Output "  - $f" }
    exit 1
}

Write-Output "[PASS] test-data-alignment.ps1 (B5-0255 probe, repointed B5-0262): $($authChars.Count) authoritative CHARACTER records match all $( $depCards.Count ) deployed CHARACTER cards on canonical fields"
exit 0
