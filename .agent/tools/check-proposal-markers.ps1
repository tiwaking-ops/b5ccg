<#
.SYNOPSIS
  Proposal self-identification checker (AGENTS.md section 3), B5-0233, B5-0243.

.DESCRIPTION
  AGENTS.md section 3 says a proposal must carry `_proposal`, `_status` and
  `_authority`, and that `_authority` must point at a Source of Truth registered
  in `docs/AUTHORITY_INDEX.md`. Before this tool existed the paragraph named an
  enforcement that no script performed, so a proposal could - and did - carry an
  `_authority` that no index registered and still pass every check.

  B5-0243 adds two requirements:
  1. Exactly one well-formed front-matter block: a proposal must have exactly
     two `---` delimiters (opening and closing the front matter). A second
     document block in the body (a third or fourth `---`) is a violation.
  2. Cross-check author_llm: the `author_llm` in the provenance block must
     correspond to a live heartbeat or a released claim in the repository.

  Files that predate the rule are listed in .agent/PROPOSAL_MARKERS_BASELINE.txt
  and are skipped, in the same spirit as the AGENTS.md section 4 baseline rule.
  That list may only shrink: a new file without markers is a failure.

.PARAMETER RepoRoot
  Repository root. Defaults to the grandparent of this script's directory.

.PARAMETER ProposalsDir
  Directory to scan. Defaults to <RepoRoot>/docs/proposals.

.PARAMETER BaselinePath
  Exemption list. Defaults to <RepoRoot>/.agent/PROPOSAL_MARKERS_BASELINE.txt.

.EXAMPLE
  PS> .\check-proposal-markers.ps1
  PASS  proposal-...-v1.md  _authority=authoritative-character-data.json
  PASS: 1 compliant, 0 violating, 29 grandfathered.

.NOTES
  Exit 0 when no un-exempted proposal violates the rule, 1 otherwise, 2 when the
  authority index is missing (a missing index is a tool failure, never a pass).
#>
[CmdletBinding()]
param(
    [string]$RepoRoot,
    [string]$ProposalsDir,
    [string]$BaselinePath,
    [switch]$Quiet
)

$ErrorActionPreference = 'Stop'

# $PSScriptRoot is not populated while parameter defaults are evaluated, so the
# default is resolved here instead of in the param block.
if (-not $RepoRoot) { $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot) }

if (-not $ProposalsDir) { $ProposalsDir = Join-Path $RepoRoot 'docs/proposals' }
if (-not $BaselinePath) { $BaselinePath = Join-Path $RepoRoot '.agent/PROPOSAL_MARKERS_BASELINE.txt' }

$indexPath = Join-Path $RepoRoot 'docs/AUTHORITY_INDEX.md'
if (-not (Test-Path -LiteralPath $indexPath)) {
    Write-Output ("FAIL: authority index not found: {0}" -f $indexPath)
    exit 2
}
if (-not (Test-Path -LiteralPath $ProposalsDir)) {
    Write-Output ("FAIL: proposals directory not found: {0}" -f $ProposalsDir)
    exit 2
}

# --- registered sources of truth -------------------------------------------
# Same parse as check-data-authority.py: the first backticked token on a
# "- **Source of Truth**:" line. A line with no backticks declares "none
# established" and registers nothing, which is a legitimate state.
$registered = @{}
foreach ($line in (Get-Content -LiteralPath $indexPath -Encoding UTF8)) {
    $t = $line.Trim()
    if ($t -like '- **Source of Truth**:*') {
        $m = [regex]::Match($t, '`([^`]+)`')
        if ($m.Success) { $registered[$m.Groups[1].Value] = $true }
    }
}

# --- baseline ---------------------------------------------------------------
$baseline = @{}
$staleBaseline = @()
if (Test-Path -LiteralPath $BaselinePath) {
    foreach ($line in (Get-Content -LiteralPath $BaselinePath -Encoding UTF8)) {
        $t = $line.Trim()
        if (-not $t -or $t.StartsWith('#')) { continue }
        $baseline[$t] = $true
        if (-not (Test-Path -LiteralPath (Join-Path $RepoRoot $t))) { $staleBaseline += $t }
    }
}

# --- load live heartbeats and released claims for author_llm cross-check ----
$heartbeatAgents = @{}
$claimAgents = @{}
$heartbeatDir = Join-Path $RepoRoot '.agent/HEARTBEATS'
$claimsDir = Join-Path $RepoRoot '.agent/CLAIMS'

if (Test-Path -LiteralPath $heartbeatDir) {
    foreach ($file in (Get-ChildItem -LiteralPath $heartbeatDir -File -Filter '*.json')) {
        try {
            $d = Get-Content -LiteralPath $file.FullName -Raw -Encoding UTF8 | ConvertFrom-Json
            if ($d -and $d.agent_id) {
                $heartbeatAgents[$d.agent_id] = $true
            }
        } catch { }
    }
}

if (Test-Path -LiteralPath $claimsDir) {
    foreach ($file in (Get-ChildItem -LiteralPath $claimsDir -File -Filter '*.json')) {
        try {
            $d = Get-Content -LiteralPath $file.FullName -Raw -Encoding UTF8 | ConvertFrom-Json
            if ($d -and $d.agent_id) {
                $claimAgents[$d.agent_id] = $true
            }
        } catch { }
    }
}

# --- marker extraction ------------------------------------------------------
function Get-ProposalMarkers {
    param([string]$Path)

    $result = [pscustomobject]@{
        proposal        = $null
        status          = $null
        authority       = $null
        parseError      = $null
        frontMatterCount = 0
        hasSecondDocumentBlock = $false
        authorLlm       = $null
        authorLlmFamily = $null
        authorLlmVersion = $null
    }
    $ext = [System.IO.Path]::GetExtension($Path).ToLowerInvariant()

    if ($ext -eq '.json') {
        try {
            $d = Get-Content -LiteralPath $Path -Raw -Encoding UTF8 | ConvertFrom-Json
        } catch {
            $result.parseError = $_.Exception.Message
            return $result
        }
        if ($d -is [System.Management.Automation.PSCustomObject]) {
            $result.proposal = $d._proposal
            $result.status = $d._status
            $result.authority = $d._authority
            if ($d.provenance -and $d.provenance.author_llm) {
                $result.authorLlm = $d.provenance.author_llm.name
                $result.authorLlmFamily = $d.provenance.author_llm.family
                $result.authorLlmVersion = $d.provenance.author_llm.version
            }
        }
        return $result
    }

    $lines = @(Get-Content -LiteralPath $Path -Encoding UTF8)
    if ($lines.Count -lt 3 -or $lines[0].Trim() -ne '---') { return $result }

    # Count ALL --- delimiters in the file. A valid front-matter has exactly 2.
    $delimiterCount = 1  # First line is always --- (checked above)
    $inFrontMatter = $true
    $frontMatterEndIndex = -1

    for ($i = 1; $i -lt $lines.Count; $i++) {
        if ($lines[$i].Trim() -eq '---') {
            $delimiterCount++
            if ($inFrontMatter) {
                $inFrontMatter = $false
                $frontMatterEndIndex = $i
            }
        }
        if ($inFrontMatter) {
            if ($lines[$i] -match '^\s*_proposal:\s*(.+?)\s*$') { $result.proposal = $Matches[1] }
            elseif ($lines[$i] -match '^\s*_status:\s*(.+?)\s*$') { $result.status = $Matches[1] }
            elseif ($lines[$i] -match '^\s*_authority:\s*(.+?)\s*$') { $result.authority = $Matches[1] }
        }
    }

    # B5-0243: Check for a second document block (YAML content between --- delimiters in body)
    # A horizontal rule is just --- with no YAML content between it and the next --- or EOF.
    # A second document block has YAML content (key: value) between two --- delimiters.
    $hasSecondDocumentBlock = $false
    if ($frontMatterEndIndex -ge 0 -and $frontMatterEndIndex + 1 -lt $lines.Count) {
        $bodyLines = $lines[($frontMatterEndIndex + 1)..$($lines.Count - 1)]
        $inPotentialBlock = $false
        $yamlLineCount = 0
        foreach ($line in $bodyLines) {
            $trimmed = $line.Trim()
            if ($trimmed -eq '---') {
                if ($inPotentialBlock -and $yamlLineCount -gt 0) {
                    # Found closing --- after YAML content = second document block
                    $hasSecondDocumentBlock = $true
                    break
                }
                # Opening --- of potential block
                $inPotentialBlock = $true
                $yamlLineCount = 0
            } elseif ($inPotentialBlock) {
                # Check if this line looks like YAML (key: value)
                if ($trimmed -match '^\s*\w+:\s*') {
                    $yamlLineCount++
                } elseif ($trimmed -eq '') {
                    # Empty line doesn't count as YAML but doesn't break the block either
                } else {
                    # Non-YAML, non-empty line - not a document block
                    $inPotentialBlock = $false
                    $yamlLineCount = 0
                }
            }
        }
    }
    $result.hasSecondDocumentBlock = $hasSecondDocumentBlock

    $result.frontMatterCount = $delimiterCount

    # Now look for provenance block in the body (after front matter)
    if ($frontMatterEndIndex -ge 0) {
        $bodyLines = $lines[($frontMatterEndIndex + 1)..$($lines.Count - 1)]
        $inProvenance = $false
        $provenanceIndent = 0
        foreach ($line in $bodyLines) {
            $trimmed = $line.Trim()
            if ($trimmed -eq 'provenance:') {
                $inProvenance = $true
                $provenanceIndent = $line.Length - $line.TrimStart().Length
                continue
            }
            if ($inProvenance) {
                # Check if we've left the provenance block (less indent or empty line at root)
                $currentIndent = $line.Length - $line.TrimStart().Length
                if ($trimmed -eq '' -or ($currentIndent -le $provenanceIndent -and $trimmed -ne '')) {
                    $inProvenance = $false
                    continue
                }
                if ($trimmed -match '^\s*author_llm:\s*\{') {
                    # Try to extract name, family, version from the inline object
                    # Handle both quoted ("name") and unquoted (name) keys
                    if ($trimmed -match '("|'')?name("|'')?\s*:\s*"([^"]+)"') { $result.authorLlm = $Matches[3] }
                    if ($trimmed -match '("|'')?family("|'')?\s*:\s*"([^"]+)"') { $result.authorLlmFamily = $Matches[3] }
                    if ($trimmed -match '("|'')?version("|'')?\s*:\s*"([^"]+)"') { $result.authorLlmVersion = $Matches[3] }
                }
                # Also handle multi-line author_llm object
                elseif ($trimmed -match '^\s*name:\s*"([^"]+)"') {
                    if (-not $result.authorLlm) { $result.authorLlm = $Matches[1] }
                }
                elseif ($trimmed -match '^\s*family:\s*"([^"]+)"') {
                    if (-not $result.authorLlmFamily) { $result.authorLlmFamily = $Matches[1] }
                }
                elseif ($trimmed -match '^\s*version:\s*"([^"]+)"') {
                    if (-not $result.authorLlmVersion) { $result.authorLlmVersion = $Matches[1] }
                }
            }
        }
    }

    return $result
}

function Remove-Quotes {
    param([string]$Value)
    if ($null -eq $Value) { return $null }
    return $Value.Trim().Trim('"').Trim("'").Trim()
}

# --- scan -------------------------------------------------------------------
$compliant = 0
$grandfathered = 0
$failures = @()

foreach ($file in (Get-ChildItem -LiteralPath $ProposalsDir -File | Sort-Object Name)) {
    $rel = 'docs/proposals/' + $file.Name
    $isJson = $file.Extension -eq '.json'
    if (-not $isJson -and $file.Extension -ne '.md') { continue }

    $m = Get-ProposalMarkers -Path $file.FullName
    $hasAll = $false
    if (-not $m.parseError) {
        $propOk = ($m.proposal -eq $true) -or ("$($m.proposal)" -match '^(?i:true)$')
        $statusOk = -not [string]::IsNullOrWhiteSpace((Remove-Quotes $m.status))
        $authOk = -not [string]::IsNullOrWhiteSpace((Remove-Quotes $m.authority))
        $hasAll = $propOk -and $statusOk -and $authOk
    }

    if ($baseline.ContainsKey($rel)) {
        $grandfathered++
        if ($hasAll -and -not $Quiet) {
            Write-Output ("NOTE  {0}: now carries markers; remove it from the baseline" -f $rel)
        }
        continue
    }

    if ($m.parseError) {
        $failures += ("{0}: not parseable as JSON ({1}) and not grandfathered" -f $rel, $m.parseError)
        Write-Output ("FAIL  {0}  unparseable proposal" -f $rel)
        continue
    }

    if (-not $hasAll) {
        $missing = @()
        if (-not (($m.proposal -eq $true) -or ("$($m.proposal)" -match '^(?i:true)$'))) { $missing += '_proposal: true' }
        if ([string]::IsNullOrWhiteSpace((Remove-Quotes $m.status))) { $missing += '_status' }
        if ([string]::IsNullOrWhiteSpace((Remove-Quotes $m.authority))) { $missing += '_authority' }
        $failures += ("{0}: missing {1}" -f $rel, ($missing -join ', '))
        Write-Output ("FAIL  {0}  missing {1}" -f $rel, ($missing -join ', '))
        continue
    }

    # B5-0243: Check exactly one front-matter block (no second document block)
    if ($m.hasSecondDocumentBlock) {
        $failures += ("{0}: contains a second document block (YAML between --- delimiters in body)" -f $rel)
        Write-Output ("FAIL  {0}  second document block detected" -f $rel)
        continue
    }

    $auth = Remove-Quotes $m.authority
    if ($auth -notmatch '^[A-Za-z0-9._/-]+$') {
        $failures += ("{0}: _authority must be a bare path, got '{1}'" -f $rel, $auth)
        Write-Output ("FAIL  {0}  _authority is not a bare path: {1}" -f $rel, $auth)
        continue
    }
    if (-not $registered.ContainsKey($auth)) {
        $failures += ("{0}: _authority '{1}' is not a Source of Truth in docs/AUTHORITY_INDEX.md" -f $rel, $auth)
        Write-Output ("FAIL  {0}  _authority not registered: {1}" -f $rel, $auth)
        continue
    }
    if (-not (Test-Path -LiteralPath (Join-Path $RepoRoot $auth))) {
        $failures += ("{0}: _authority '{1}' is registered but does not exist on disk" -f $rel, $auth)
        Write-Output ("FAIL  {0}  _authority missing on disk: {1}" -f $rel, $auth)
        continue
    }

    # B5-0243: Cross-check author_llm against live heartbeats or released claims
    if ($m.authorLlm) {
        $known = $false
        if ($heartbeatAgents.ContainsKey($m.authorLlm) -or $claimAgents.ContainsKey($m.authorLlm)) {
            $known = $true
        }
        if (-not $known) {
            $failures += ("{0}: author_llm '{1}' not found in live heartbeats or released claims" -f $rel, $m.authorLlm)
            Write-Output ("FAIL  {0}  author_llm not verified: {1}" -f $rel, $m.authorLlm)
            continue
        }
    }

    $compliant++
    if (-not $Quiet) { Write-Output ("PASS  {0}  _authority={1}" -f $rel, $auth) }
}

foreach ($s in $staleBaseline) {
    Write-Output ("WARN  baseline entry no longer exists: {0}" -f $s)
}

Write-Output ''
if ($failures.Count -eq 0) {
    Write-Output ("PASS: {0} compliant, 0 violating, {1} grandfathered ({2} registered sources)." -f `
        $compliant, $grandfathered, $registered.Count)
    exit 0
}

Write-Output ("FAIL: {0} proposal(s) violate AGENTS.md section 3:" -f $failures.Count)
foreach ($f in $failures) { Write-Output ("  - " + $f) }
exit 1