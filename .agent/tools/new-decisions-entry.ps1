<#
.SYNOPSIS
  Append a docs/DECISIONS.md entry as UTF-8, and prove it landed (B5-0233).

.DESCRIPTION
  AGENTS.md section 5 forbids hand-appending the ledger because a lost write is
  silent. DECISIONS.md had the same hazard plus one worse: PowerShell 5.1
  Add-Content and Out-File default to UTF-16LE, so the obvious way to append an
  entry writes a block that nothing else can read. That is exactly how the
  2026-11-05 entry was created, and it hid eight citations from check-citations
  for a day.

  This tool is the DECISIONS counterpart of .agent/tools/append-ledger.ps1. It:

    1. refuses to touch a file that is not already valid UTF-8 with no NUL bytes,
    2. refuses a body with no rule-ID, and refuses any rule-ID that does not
       resolve in docs/RULE_INDEX.md,
    3. writes UTF-8 without a BOM, never via Add-Content or Out-File,
    4. re-reads the file and verifies the heading, the byte delta and the encoding,
    5. rolls the file back if check-citations reports a new unresolved citation.

.PARAMETER Title
  Entry heading text after the date. The date is added for you.

.PARAMETER Body
  Entry body, Markdown. Use -BodyFile for anything long.

.PARAMETER BodyFile
  File holding the body. Either -Body or -BodyFile is required.

.PARAMETER RuleId
  Rule-ID the entry interprets, e.g. RB:IV/aftermath-cards. Must resolve in
  docs/RULE_INDEX.md. If omitted, the body must contain at least one such ID.

.PARAMETER TaskId
  Task the entry belongs to, recorded in the tool output.

.EXAMPLE
  PS> .\new-decisions-entry.ps1 -Title 'Starter-deck scope' -RuleId RB:IV/aftermath-cards -Body 'Text.'
  [B5-0233] APPENDED and VERIFIED: 2026-11-06 - Starter-deck scope (281 bytes)
  [B5-0233] citation check: no new unresolved citations.

.NOTES
  Exit 0 on success, 1 on any refusal or verification failure, 2 on bad input.
#>
[CmdletBinding()]
param(
    [Parameter(Mandatory = $true)][string]$Title,
    [string]$Body,
    [string]$BodyFile,
    [string[]]$RuleId,
    [string]$TaskId = '-',
    [string]$RepoRoot,
    [string]$DecisionsPath,
    [switch]$SkipCitationCheck
)

$ErrorActionPreference = 'Stop'
$tag = '[B5-0233]'

if (-not $RepoRoot) { $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot) }
if (-not $DecisionsPath) { $DecisionsPath = Join-Path $RepoRoot 'docs/DECISIONS.md' }
$baselinePath = Join-Path $RepoRoot '.agent/CITATION_BASELINE.txt'

if ($BodyFile) {
    if ($Body) { Write-Output "$tag FAIL: give -Body or -BodyFile, not both."; exit 2 }
    if (-not (Test-Path -LiteralPath $BodyFile)) { Write-Output "$tag FAIL: body file not found: $BodyFile"; exit 2 }
    $Body = Get-Content -LiteralPath $BodyFile -Raw -Encoding UTF8
}
if (-not $Body -or -not $Body.Trim()) { Write-Output "$tag FAIL: a body is required (-Body or -BodyFile)."; exit 2 }
if (-not (Test-Path -LiteralPath $DecisionsPath)) { Write-Output "$tag FAIL: target not found: $DecisionsPath"; exit 2 }

# --- 1. the target must already be sane -------------------------------------
$strictUtf8 = New-Object System.Text.UTF8Encoding($false, $true)
$original = [System.IO.File]::ReadAllBytes($DecisionsPath)
if (($original | Where-Object { $_ -eq 0 }).Count -gt 0) {
    Write-Output "$tag FAIL: $DecisionsPath contains NUL bytes; it is not UTF-8 text. Refusing to append."
    exit 1
}
try { [void]$strictUtf8.GetString($original) } catch {
    Write-Output "$tag FAIL: $DecisionsPath is not valid UTF-8. Refusing to append."
    exit 1
}

# --- 2. the entry must cite something that resolves --------------------------
$indexPath = Join-Path $RepoRoot 'docs/RULE_INDEX.md'
if (-not (Test-Path -LiteralPath $indexPath)) { Write-Output "$tag FAIL: rule index not found: $indexPath"; exit 2 }
$known = @{}
foreach ($line in (Get-Content -LiteralPath $indexPath -Encoding UTF8)) {
    $m = [regex]::Match($line, '^\| (RB:[^\s|]+) \|')
    if ($m.Success) { $known[$m.Groups[1].Value] = $true }
}

$cited = @()
if ($RuleId) { $cited += $RuleId }
$cited += @([regex]::Matches($Body, 'RB:[A-Za-z]+(?:/[a-z0-9-]+)?(?:#\d+)?') | ForEach-Object { $_.Value })
$cited = @($cited | Sort-Object -Unique)
if ($cited.Count -eq 0) {
    Write-Output "$tag FAIL: the entry cites no rule-ID. AGENTS.md section 4(3) requires at least one."
    exit 1
}
$unresolved = @($cited | Where-Object { -not $known.ContainsKey($_) })
if ($unresolved.Count -gt 0) {
    Write-Output "$tag FAIL: cited rule-ID(s) not in docs/RULE_INDEX.md: $($unresolved -join ', ')"
    exit 1
}

# --- 3. build and append, UTF-8 without a BOM --------------------------------
$date = (Get-Date).ToString('yyyy-MM-dd')
$emDash = [char]0x2014
$normalisedBody = ($Body -replace "`r`n", "`n") -replace "`r", "`n"
$normalisedBody = $normalisedBody.TrimEnd("`n")

# The target's own convention wins. docs/DECISIONS.md is a pure-LF file; the
# first revision of this tool built the entry with a hard-coded CRLF and so
# appended a CRLF block into it (44 lines in B5-0265, 19 in B5-0266). The
# encoding guard caught both, and each was repaired by hand afterwards - a
# tool whose job is to prevent encoding damage was a reliable source of it.
$text = $strictUtf8.GetString($original)
$crlfCount = ([regex]::Matches($text, "`r`n")).Count
$lfCount = ([regex]::Matches($text, "`n")).Count
$nl = if ($crlfCount -gt 0 -and $crlfCount -eq $lfCount) { "`r`n" } else { "`n" }
$entry = "## $date $emDash $Title$nl$nl" + $normalisedBody + $nl

if (-not $text.EndsWith($nl)) { $text += $nl }
$text += $nl + $entry

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText($DecisionsPath, $text, $utf8NoBom)

# --- 4. verify on re-read -----------------------------------------------------
$after = [System.IO.File]::ReadAllBytes($DecisionsPath)
$problems = @()
if (($after | Where-Object { $_ -eq 0 }).Count -gt 0) { $problems += 'NUL bytes after write' }
try { [void]$strictUtf8.GetString($after) } catch { $problems += 'not valid UTF-8 after write' }
$reread = $strictUtf8.GetString($after)
$heading = "## $date $emDash $Title"
if (-not $reread.Contains($heading)) { $problems += 'heading not found on re-read' }
if (-not $reread.EndsWith($entry)) { $problems += 'appended block not found at end of file' }

if ($problems.Count -gt 0) {
    [System.IO.File]::WriteAllBytes($DecisionsPath, $original)
    Write-Output "$tag FAIL: verification failed and the file was rolled back: $($problems -join '; ')"
    exit 1
}
Write-Output "$tag APPENDED and VERIFIED: $heading ($($entry.Length) chars, +$($after.Length - $original.Length) bytes)  task=$TaskId"

# --- 5. no new unresolved citations ------------------------------------------
if (-not $SkipCitationCheck) {
    if (-not (Test-Path -LiteralPath $baselinePath)) {
        Write-Output "$tag WARN: no citation baseline; skipping the citation check."
    } else {
        $baseline = -1
        foreach ($line in (Get-Content -LiteralPath $baselinePath -Encoding UTF8)) {
            if ($line.Trim() -match '^count\|(\d+)$') { $baseline = [int]$Matches[1] }
        }
        $out = & powershell -NoProfile -ExecutionPolicy Bypass -File (Join-Path $RepoRoot '.agent/tools/check-citations.ps1') -Source @('docs/DECISIONS.md') 2>&1
        $text2 = $out -join "`n"
        $m = [regex]::Match($text2, '\[WP-18b\] unresolved RB: refs: (\d+)')
        $now = if ($m.Success) { [int]$m.Groups[1].Value } else { 0 }
        if ($baseline -ge 0 -and $now -gt $baseline) {
            [System.IO.File]::WriteAllBytes($DecisionsPath, $original)
            Write-Output "$tag FAIL: the entry added unresolved citations ($now > baseline $baseline). File rolled back."
            exit 1
        }
        Write-Output "$tag citation check: $now unresolved (baseline $baseline); no new unresolved citations."
    }
}

exit 0
