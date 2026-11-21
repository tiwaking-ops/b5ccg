<#
.SYNOPSIS
  Mixed-encoding guard for the two appends-everyone-makes-and-nobody-reads files
  (B5-0233), extended to the damage whose bytes decode cleanly (B5-0240).

.DESCRIPTION
  The 2026-11-05 DECISIONS entry was appended with PowerShell 5.1 Add-Content,
  which defaults to UTF-16LE. It landed in the middle of a UTF-8 file as an
  odd-offset block of NUL-interleaved text. Nothing failed: the gate was green
  and check-citations.ps1 simply could not see the eight rule citations inside
  it, so seven unresolvable citations sat in the decision register unremarked
  until an assessor read the file line by line.

  The first revision of this guard caught only that failure: NUL bytes, invalid
  UTF-8 and a BOM. It was blind to the other half of the problem - damage whose
  bytes decode without error. A file can carry a mojibake pair (an em dash that
  was transcoded to 'a-circumflex' plus a CP1252 punctuation byte) or a U+FFFD
  replacement character and still be valid UTF-8, and a file can mix CRLF and
  bare-LF endings. Those are exactly the defects docs/DECISIONS.md and
  .agent/TASK_LEDGER.md carry today, and the old guard passed them with exit 0
  (measured in the B5-0238 audit; row B5-0240).

  This revision detects three more classes on the watched files:

    REPLACEMENT_CHAR  a line containing U+FFFD, the loss marker a decoder
                      leaves where it could not represent a byte.
    MOJIBAKE          a line with the UTF-8-read-as-CP1252 signature: a lead
                      byte rendered as A/a-circumflex, A/a-tilde or
                      i-diaeresis, immediately followed by a byte CP1252 maps
                      into 0x80-0xBF, general punctuation or currency.
    MIXED_EOL         a file holding both CRLF and bare-LF line endings.

  Because the live tree already carries known damage, the new classes are
  gated by a baseline, .agent/ENCODING_BASELINE.txt, that records how many
  hits of each class each watched file is allowed to carry. The baseline may
  only shrink: a class count that rises above its baseline fails the guard, and
  a file|class pair the baseline does not name fails it outright. That is the
  same ratchet the citation checker uses (B5-0233), and it is what lets the
  guard fail on new damage while the existing debt is still being repaid.

  It still proves its own detectors. It builds fixtures for every class it
  claims to catch - a UTF-16LE block, a double-encoded em dash, a U+FFFD and a
  mixed-EOL file - and requires each to be rejected, and a clean UTF-8/CRLF
  fixture to pass. A guard that has only ever seen good input has not been
  tested.

.PARAMETER File
  Extra file to check, relative to the repository root. May be repeated. An
  extra file is checked strictly, with no baseline, so any hit fails.

.PARAMETER RepoRoot
  Repository root. Defaults to two levels up from this script.

.EXAMPLE
  PS> .\test-encoding-guard.ps1
  PASS  docs/DECISIONS.md encoding damage within baseline (REPLACEMENT_CHAR=9/9, MOJIBAKE=4/4, MIXED_EOL=18/18)
  PASS  .agent/TASK_LEDGER.md encoding damage within baseline (MOJIBAKE=14/14)
  PASS  detector rejects a UTF-16LE fixture
  PASS  detector rejects a double-encoded em dash (mojibake)
  PASS  detector rejects a U+FFFD fixture
  PASS  detector rejects a mixed CRLF/LF fixture
  PASS  detector accepts a clean UTF-8/CRLF fixture
  RESULT: PASS (7 checks, 0 failure(s))

.NOTES
  Exit 0 when every check passes, 1 otherwise, 2 when the baseline is missing.
#>
[CmdletBinding()]
param(
    [string]$RepoRoot,
    [string[]]$File
)

$ErrorActionPreference = 'Stop'

if (-not $RepoRoot) { $RepoRoot = Split-Path -Parent (Split-Path -Parent $PSScriptRoot) }

$watched = @('docs/DECISIONS.md', '.agent/TASK_LEDGER.md')
if ($File) { $watched += $File }

$baselinePath = Join-Path $RepoRoot '.agent/ENCODING_BASELINE.txt'
$classOrder = @('NUL', 'INVALID_UTF8', 'BOM', 'REPLACEMENT_CHAR', 'MOJIBAKE', 'MIXED_EOL')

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

# A strict decoder: any invalid byte sequence throws instead of being replaced.
$strictUtf8 = New-Object System.Text.UTF8Encoding($false, $true)
$cReplacement = [char]0xFFFD

# The UTF-8-read-as-CP1252 lead bytes. Kept identical to lint-encoding.ps1.
$leadChars = @(
    [char]0x00C2,   # A-circumflex
    [char]0x00C3,   # A-tilde
    [char]0x00E2,   # a-circumflex
    [char]0x00E5,   # a-tilde
    [char]0x00EF    # i-diaeresis
)

function Test-MojibakeLine {
    param([string]$Line)
    for ($i = 0; $i -lt $Line.Length - 1; $i++) {
        if ($leadChars -contains $Line[$i]) {
            $next = [int][char]$Line[$i + 1]
            if (($next -ge 0x80 -and $next -le 0xBF) -or
                ($next -ge 0x2010 -and $next -le 0x2027) -or
                ($next -ge 0x20A0 -and $next -le 0x20BF)) {
                return $true
            }
        }
    }
    return $false
}

# Counts each damage class in a file. Returns a hashtable class -> count.
function Get-EncodingDamage {
    param([string]$Path)

    $damage = @{ NUL = 0; INVALID_UTF8 = 0; BOM = 0; REPLACEMENT_CHAR = 0; MOJIBAKE = 0; MIXED_EOL = 0 }
    $bytes = [System.IO.File]::ReadAllBytes($Path)

    foreach ($b in $bytes) { if ($b -eq 0) { $damage['NUL']++ ; break } }
    if ($bytes.Length -ge 3 -and $bytes[0] -eq 0xEF -and $bytes[1] -eq 0xBB -and $bytes[2] -eq 0xBF) {
        $damage['BOM'] = 1
    }

    $text = $null
    try { $text = $strictUtf8.GetString($bytes) } catch { $damage['INVALID_UTF8'] = 1 }

    if ($null -ne $text) {
        $crlf = ([regex]::Matches($text, "`r`n")).Count
        $lfTotal = ([regex]::Matches($text, "`n")).Count
        $loneLf = $lfTotal - $crlf
        if ($crlf -gt 0 -and $loneLf -gt 0) { $damage['MIXED_EOL'] = $loneLf }

        foreach ($line in ($text -split "`r?`n")) {
            if ($line.IndexOf($cReplacement) -ge 0) { $damage['REPLACEMENT_CHAR']++ }
            if (Test-MojibakeLine -Line $line) { $damage['MOJIBAKE']++ }
        }
    }

    return $damage
}

function Read-EncodingBaseline {
    param([string]$Path)
    $map = @{}
    foreach ($line in (Get-Content -LiteralPath $Path -Encoding UTF8)) {
        $t = $line.Trim()
        if (-not $t -or $t.StartsWith('#')) { continue }
        if ($t -match '^(.+?)\|([A-Z_]+)\|(\d+)$') {
            $map[($Matches[1] + '|' + $Matches[2])] = [int]$Matches[3]
        }
    }
    return $map
}

Write-Host '=== ENCODING GUARD (B5-0233, extended B5-0240) ==='

if (-not (Test-Path -LiteralPath $baselinePath)) {
    Write-Output ("EXIT 2: encoding baseline not found: {0}" -f $baselinePath)
    Write-Output "[B5-0240] the baseline records the tolerated hits; without it this guard cannot tell debt from new damage."
    exit 2
}
$baseline = Read-EncodingBaseline -Path $baselinePath

foreach ($rel in $watched) {
    $path = Join-Path $RepoRoot ($rel -replace '/', '\')
    if (-not (Test-Path -LiteralPath $path)) {
        Check ("$rel exists") $false 'file not found'
        continue
    }

    $damage = Get-EncodingDamage -Path $path
    $over = @()
    $summary = @()
    foreach ($cls in $classOrder) {
        $now = [int]$damage[$cls]
        $key = $rel + '|' + $cls
        $allowed = if ($baseline.ContainsKey($key)) { [int]$baseline[$key] } else { 0 }
        if ($now -gt 0 -or $allowed -gt 0) { $summary += ("{0}={1}/{2}" -f $cls, $now, $allowed) }
        if ($now -gt $allowed) {
            $note = if ($baseline.ContainsKey($key)) { '' } else { ' (class not in baseline)' }
            $over += ("{0} {1}>{2}{3}" -f $cls, $now, $allowed, $note)
        }
    }
    $detail = if ($summary.Count -gt 0) { ($summary -join ', ') } else { 'clean' }
    Check ("$rel encoding damage within baseline ($detail)") ($over.Count -eq 0) ($over -join '; ')
}

# Prove the detectors fire. A guard whose only input has been clean is untested.
$fixtureDir = Join-Path ([System.IO.Path]::GetTempPath()) ('b5-encoding-' + [guid]::NewGuid().ToString('N').Substring(0, 8))
try {
    New-Item -ItemType Directory -Path $fixtureDir -Force | Out-Null
    $noBom = New-Object System.Text.UTF8Encoding($false)

    # 1. UTF-16LE, no BOM - exactly what Add-Content produced on 2026-11-05.
    $p = Join-Path $fixtureDir 'utf16.md'
    [System.IO.File]::WriteAllBytes($p, [System.Text.Encoding]::Unicode.GetBytes("## 2026-11-05 - fixture`r`n`r`nbody`r`n"))
    Check 'detector rejects a UTF-16LE fixture' ((Get-EncodingDamage -Path $p)['NUL'] -gt 0) 'detector found nothing wrong with a UTF-16LE file'

    # 2. A double-encoded em dash: U+2014 -> UTF-8 E2 80 94 -> read as CP1252 ->
    #    U+00E2 U+20AC U+201D. Valid UTF-8, invisible to the old guard.
    $p = Join-Path $fixtureDir 'mojibake.md'
    $emoji = [string][char]0x00E2 + [char]0x20AC + [char]0x201D
    [System.IO.File]::WriteAllText($p, ("## fixture`r`n`r`n" + $emoji + "`r`n"), $noBom)
    Check 'detector rejects a double-encoded em dash (mojibake)' ((Get-EncodingDamage -Path $p)['MOJIBAKE'] -gt 0) 'mojibake passed as clean'

    # 3. A U+FFFD replacement character. Valid UTF-8, invisible to the old guard.
    $p = Join-Path $fixtureDir 'fffd.md'
    [System.IO.File]::WriteAllText($p, ("## fixture`r`n`r`n" + $cReplacement + "`r`n"), $noBom)
    Check 'detector rejects a U+FFFD fixture' ((Get-EncodingDamage -Path $p)['REPLACEMENT_CHAR'] -gt 0) 'U+FFFD passed as clean'

    # 4. Mixed CRLF and bare LF. Valid UTF-8, invisible to the old guard.
    $p = Join-Path $fixtureDir 'mixedeol.md'
    [System.IO.File]::WriteAllText($p, "a`r`nb`nc`r`n", $noBom)
    Check 'detector rejects a mixed CRLF/LF fixture' ((Get-EncodingDamage -Path $p)['MIXED_EOL'] -gt 0) 'mixed EOL passed as clean'

    # 5. Clean UTF-8 with uniform CRLF: must pass, or the guard is a wall.
    $p = Join-Path $fixtureDir 'clean.md'
    [System.IO.File]::WriteAllText($p, "## fixture`r`n`r`nplain ASCII body`r`n", $noBom)
    $d = Get-EncodingDamage -Path $p
    $sum = 0
    foreach ($cls in $classOrder) { $sum += [int]$d[$cls] }
    Check 'detector accepts a clean UTF-8/CRLF fixture' ($sum -eq 0) ('unexpected damage: ' + (($classOrder | ForEach-Object { "$_=$($d[$_])" }) -join ', '))
}
finally {
    if (Test-Path -LiteralPath $fixtureDir) { Remove-Item -LiteralPath $fixtureDir -Recurse -Force -ErrorAction SilentlyContinue }
}

Write-Host ("RESULT: " + $(if ($failures.Count -eq 0) { 'PASS' } else { 'FAIL' }) + " (" + $checks + " checks, " + $failures.Count + " failure(s))")
if ($failures.Count -gt 0) {
    Write-Host 'FAILED CHECKS:'
    foreach ($f in $failures) { Write-Host ("  - " + $f) }
    exit 1
}
exit 0
