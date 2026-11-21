<#
.SYNOPSIS
  Red-then-green probe for the B5-0169 -NoPool switch on find-card-scan.ps1.
.DESCRIPTION
  find-card-scan.ps1 resolves a card id to its scan, and until B5-0169 it printed
  the card's pool values (every stat, trait, rules text) directly ABOVE the read
  an agent is about to transcribe. B5-0167 recorded the pool visible in both of
  its passes; the pool is measured to diverge from print, so what the tool printed
  was an answer key, not context.

  This probe is hermetic: it never touches the pre-fork scan repository and never
  relies on a real MAPPING.json. It builds a temp `sorted\MAPPING.json` naming a
  real pool card, draws a 40x30 image next to it, and points the tool at that root
  with -ScanRoot. So the assertions are about the TOOL's output, not about which
  scans happen to exist on the machine.

  Cases:
    1. -NoPool exits 0 and prints the scan path, file name, bytes and pixel
       dimensions -- in the synthetic 40x30 image's real dimensions.
    2. -NoPool output carries no pool-derived value: no stat name, no pool field
       marker, no card text, and no digit on any line except the data lines
       (file name, path, bytes, pixels).
    3. The default output is unchanged: it still names the pool record and still
       prints the stat digits. (Case 2 is vacuous if the tool printed nothing at
       all, which is why this control exists.)
    4. -NoPool combined with -Json is REFUSED loudly: non-zero exit, an error
       naming both switches, and no pool record in the output.

  Exits 0 when all four hold, 1 otherwise.
#>
[CmdletBinding()]
param()

$ErrorActionPreference = 'Stop'

# The same title in both pools exercises the production wrapped Premiere and
# top-level Deluxe formats against a single synthetic scan.
$cardId = 'char_delenn'
$cardTitle = 'Delenn'
$expectedWidth = 40
$expectedHeight = 30

$tool = Join-Path $PSScriptRoot 'find-card-scan.ps1'
$failures = @()
$checks = 0

function Check {
    param([string]$What, [bool]$Ok)
    $script:checks++
    Write-Output ("  [{0}] {1}" -f $(if ($Ok) { 'PASS' } else { 'FAIL' }), $What)
    if (-not $Ok) { $script:failures += $What }
}

function Invoke-Tool {
    param([string[]]$Arguments)
    # The child writes to stderr on refusal; with $ErrorActionPreference='Stop'
    # in THIS script a native stderr line becomes a terminating error before
    # $LASTEXITCODE can be read, so the preference is relaxed for the call only
    # and the child's stderr is folded into its stdout.
    $old = $ErrorActionPreference
    $ErrorActionPreference = 'Continue'
    try {
        $text = & powershell -NoProfile -ExecutionPolicy Bypass -File $tool @Arguments 2>&1 | Out-String
        $code = $LASTEXITCODE
    }
    finally {
        $ErrorActionPreference = $old
    }
    return [pscustomobject]@{ Text = $text; Code = $code }
}

# ── the hermetic scan root ───────────────────────────────────────────────────
$root = Join-Path (Join-Path (Split-Path -Parent (Split-Path -Parent $PSScriptRoot)) 'b5ccg/scratch') ('b5-find-card-scan-' + [guid]::NewGuid().ToString('N'))
$sorted = Join-Path $root 'sorted'
New-Item -ItemType Directory -Path $sorted -Force | Out-Null

try {
    Add-Type -AssemblyName System.Drawing
    $bmp = New-Object System.Drawing.Bitmap($expectedWidth, $expectedHeight)
    $g = [System.Drawing.Graphics]::FromImage($bmp)
    $g.Clear([System.Drawing.Color]::White)
    $g.Dispose()
    # .gif keeps the extension the card scans actually use.
    $bmp.Save((Join-Path $sorted 'Delenn.gif'), [System.Drawing.Imaging.ImageFormat]::Gif)
    $bmp.Dispose()

    $mapping = [ordered]@{
        mapping = [ordered]@{
            $cardTitle = [ordered]@{
                id    = $cardId
                set   = 'PREMIERE'
                files = @('Delenn.gif')
            }
        }
        user_supplied = [ordered]@{}
    }
    $mapping | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $sorted 'MAPPING.json') -Encoding UTF8

    $full = Join-Path $sorted 'Delenn.gif'
    $bytes = (Get-Item -LiteralPath $full).Length

    # ── case 1 + 2: -NoPool prints location facts and nothing else ───────────
    Write-Output '== case 1/2: -NoPool output =='
    $np = Invoke-Tool -Arguments @('-CardId', $cardId, '-ScanRoot', $root, '-NoPool')
    Check '-NoPool exits 0 on a resolvable card' ($np.Code -eq 0)
    Check '-NoPool prints the scan path' ($np.Text -match [regex]::Escape($full))
    Check '-NoPool prints the file name' ($np.Text -match 'Delenn\.gif')
    Check ("-NoPool prints the byte size ({0})" -f $bytes) ($np.Text -match ([regex]::Escape([string]$bytes)))
    Check ("-NoPool prints the real pixel dimensions ({0}x{1})" -f $expectedWidth, $expectedHeight) `
          ($np.Text -match ("{0}x{1}" -f $expectedWidth, $expectedHeight))

    $forbidden = @(
        'diplomacy', 'intrigue', 'leadership', 'psi=', 'isAmbassador', 'traits=',
        'POOL RECORD', 'TITLE(S)', 'MAPPED TO', 'FIELDS TO COMPARE', 'text:',
        'type=', 'cost='
    )
    foreach ($token in $forbidden) {
        Check ("-NoPool prints no '{0}'" -f $token) (-not ($np.Text -match [regex]::Escape($token)))
    }

    # No digit may appear except on the four data lines. A path or file name may
    # legitimately carry a digit (some scans are named 13.jpg.gif); a stat may not.
    $leaked = @()
    foreach ($line in ($np.Text -split "`r?`n")) {
        if ($line -notmatch '^\s*(FILE NAME|PATH|BYTES|PIXELS)\s*:') {
            if ($line -match '\d') { $leaked += $line }
        }
    }
    Check ("-NoPool carries no digit outside the data lines (leaked: {0})" -f `
            $(if ($leaked.Count -eq 0) { 'none' } else { ($leaked -join ' / ') })) `
          ($leaked.Count -eq 0)

    # ── case 3: the default output is unchanged ──────────────────────────────
    Write-Output '== case 3: default output (control) =='
    $dflt = Invoke-Tool -Arguments @('-CardId', $cardId, '-ScanRoot', $root)
    Check 'default run exits 0' ($dflt.Code -eq 0)
    Check 'default output still names the pool record' ($dflt.Text -match 'POOL RECORD\(S\)')
    Check 'default output still prints a stat digit' ($dflt.Text -match 'diplomacy=\d+')
    Check 'default output still prints the file under SCAN FILE(S)' ($dflt.Text -match 'SCAN FILE\(S\)')

    # The same scan must resolve from the Deluxe top-level array as well.
    Write-Output '== case 4: Deluxe and pool-blind line contract =='
    foreach ($id in @('char_delenn', 'de_char_delenn')) {
        $result = Invoke-Tool -Arguments @('-CardId', $id, '-ScanRoot', $root, '-NoPool')
        Check ("{0} pool-blind lookup succeeds" -f $id) ($result.Code -eq 0)
        Check ("{0} resolves the expected scan" -f $id) ($result.Text -match [regex]::Escape($full))
        $unexpected = @($result.Text -split "`r?`n" | Where-Object {
            $_ -ne '' -and $_ -notmatch '^(-NoPool \(pool values quarantined\): scan path, file name, bytes, pixel dimensions only\.|SCAN FILE|\s*(FILE NAME|PATH|BYTES|PIXELS)\s*:.*)$'
        })
        Check ("{0} output contains only permitted file-fact lines" -f $id) ($unexpected.Count -eq 0)
        $json = Invoke-Tool -Arguments @('-CardId', $id, '-ScanRoot', $root, '-Json')
        Check ("{0} JSON output contains the correct set" -f $id) `
              ($json.Code -eq 0 -and $json.Text -match $(if ($id -like 'de_*') { '"set"\s*:\s*"deluxe"' } else { '"set"\s*:\s*"premiere"' }))
    }

    # ── case 5: -NoPool with a card-printing switch is refused ───────────────
    Write-Output '== case 5: -NoPool -Json is refused =='
    $bad = Invoke-Tool -Arguments @('-CardId', $cardId, '-ScanRoot', $root, '-NoPool', '-Json')
    Check '-NoPool -Json exits non-zero' ($bad.Code -ne 0)
    Check '-NoPool -Json names -NoPool in the error' ($bad.Text -match 'NoPool')
    Check '-NoPool -Json names -Json in the error' ($bad.Text -match 'Json')
    Check '-NoPool -Json prints no pool record' (-not ($bad.Text -match 'pool_records'))
}
finally {
    if (Test-Path -LiteralPath $root) { Remove-Item -LiteralPath $root -Recurse -Force -ErrorAction SilentlyContinue }
}

Write-Output ''
if ($failures.Count -gt 0) {
    Write-Output ("FAIL: {0} of {1} checks" -f $failures.Count, $checks)
    foreach ($f in $failures) { Write-Output ("  - {0}" -f $f) }
    exit 1
}

Write-Output ("PASS: {0} checks -- -NoPool leaks no pool value and the default output is unchanged" -f $checks)
exit 0
