# colorbox.ps1 - average RGB + hue class of a crop, to classify badge-box colors.
# Scope: card-text/b34 work helper (B5-0086). Writes nothing outside .work-b34.
# Usage: powershell -NoProfile -ExecutionPolicy Bypass -File colorbox.ps1 -In <img> -X <n> -Y <n> -W <n> -H <n>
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
$r = 0; $g = 0; $b = 0; $n = 0
for ($px = $X; $px -lt ($X + $W); $px++) {
    for ($py = $Y; $py -lt ($Y + $H); $py++) {
        $c = $src.GetPixel($px, $py)
        $r += $c.R; $g += $c.G; $b += $c.B; $n++
    }
}
$src.Dispose()
$ar = [math]::Round($r / $n, 1); $ag = [math]::Round($g / $n, 1); $ab = [math]::Round($b / $n, 1)
$max = [math]::Max($ar, [math]::Max($ag, $ab)); $min = [math]::Min($ar, [math]::Min($ag, $ab))
$delta = $max - $min
$sat = if ($max -eq 0) { 0 } else { [math]::Round($delta / $max, 2) }
$class = 'gray/neutral'
if ($delta -gt 18) {
    if ($ag -ge $ar -and $ag -ge $ab) {
        if ($ar -gt $ab) { $class = 'green-to-yellow' } else { $class = 'green/cyan (GREEN badge family)' }
    } elseif ($ab -ge $ar -and $ab -ge $ag) {
        if ($ag -gt ($ab * 0.6)) { $class = 'blue (INTRIGUE badge family)' } else { $class = 'purple/violet (PSI badge family)' }
    } elseif ($ar -ge $ag -and $ar -ge $ab) {
        if ($ag -gt ($ab * 1.3)) { $class = 'orange/amber (LEADERSHIP badge family)' } else { $class = 'red' }
    }
}
Write-Output ("avg RGB " + $ar + " / " + $ag + " / " + $ab + "   sat " + $sat + "   -> " + $class)
exit 0
