param(
    [Parameter(Mandatory=$true)][string]$Image,
    [Parameter(Mandatory=$true)][string]$Out,
    [int]$Cx,
    [int]$Cy,
    [int]$Cw,
    [int]$Ch,
    [double]$Scale = 12.0,
    [double]$Contrast = 2.2,   # multiplicative stretch around mid-grey
    [int]$Offset = -55         # brightness offset applied at the end
)
# Contrast-stretched crop done with an explicit per-pixel remap
# (GDI ColorMatrix translation row blackened under negative offsets).
# remap: v' = clamp((v - 128) * Contrast - Offset)   [Offset becomes a subtracted brightness]
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing

function Clamp([double]$v) {
    if ($v -lt 0) { return 0 }
    if ($v -gt 255) { return 255 }
    return [int][math]::Round($v)
}

$src = New-Object System.Drawing.Bitmap($Image)
$dw = [int][math]::Round($Cw * $Scale)
$dh = [int][math]::Round($Ch * $Scale)

# first render the raw upscaled crop
$raw = New-Object System.Drawing.Bitmap($dw, $dh)
$g = [System.Drawing.Graphics]::FromImage($raw)
$g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
$g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
$g.DrawImage($src, (New-Object System.Drawing.Rectangle(0, 0, $dw, $dh)), $Cx, $Cy, $Cw, $Ch, [System.Drawing.GraphicsUnit]::Pixel)
$g.Dispose()

# then remap pixels
$dstPath = $Out
$final = New-Object System.Drawing.Bitmap($dw, $dh)
for ($y = 0; $y -lt $dh; $y++) {
    for ($x = 0; $x -lt $dw; $x++) {
        $p = $raw.GetPixel($x, $y)
        $r = Clamp (($p.R - 128) * $Contrast - $Offset)
        $gg = Clamp (($p.G - 128) * $Contrast - $Offset)
        $b = Clamp (($p.B - 128) * $Contrast - $Offset)
        $final.SetPixel($x, $y, [System.Drawing.Color]::FromArgb($r, $gg, $b))
    }
}
$raw.Dispose()
$final.Save($dstPath, [System.Drawing.Imaging.ImageFormat]::Png)
$final.Dispose()
$src.Dispose()
"WROTE $Out"
