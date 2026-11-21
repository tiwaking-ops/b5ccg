# pixdump.ps1 - print a native-resolution luminance grid of a crop as text.
# Scope: card-text/b34 work helper (B5-0086). Writes nothing outside .work-b34.
# Usage: powershell -NoProfile -ExecutionPolicy Bypass -File pixdump.ps1 -In <img> -X <n> -Y <n> -W <n> -H <n>
# Ramp: ' ' < 60 <= '.' < 100 <= '+' < 140 <= '#' < 190 <= '@' (lightest)
param(
    [Parameter(Mandatory = $true)][string]$In,
    [Parameter(Mandatory = $true)][int]$X,
    [Parameter(Mandatory = $true)][int]$Y,
    [Parameter(Mandatory = $true)][int]$W,
    [Parameter(Mandatory = $true)][int]$H
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$src = New-Object System.Drawing.Bitmap($In)
if (($X + $W) -gt $src.Width -or ($Y + $H) -gt $src.Height) { Write-Error "out of bounds"; exit 2 }
$ramp = @(' ', '.', '+', '#', '@')
$hdr1 = '     '
$hdr2 = '     '
for ($px = 0; $px -lt $W; $px++) {
    $tens = [math]::Floor($px / 10)
    if ($tens -eq 0) { $hdr1 += ' ' } else { $hdr1 += "$tens" }
    $hdr2 += "$($px % 10)"
}
Write-Output $hdr1
Write-Output $hdr2
for ($py = 0; $py -lt $H; $py++) {
    $row = '{0,3}: ' -f $py
    for ($px = 0; $px -lt $W; $px++) {
        $c = $src.GetPixel(($X + $px), ($Y + $py))
        $lum = 0.299 * $c.R + 0.587 * $c.G + 0.114 * $c.B
        $b = [int]($lum / 51.2)
        if ($b -gt 4) { $b = 4 }
        $row += $ramp[$b]
    }
    Write-Output $row
}
$src.Dispose()
exit 0
