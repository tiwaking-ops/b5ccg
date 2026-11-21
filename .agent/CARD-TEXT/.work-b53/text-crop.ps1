param(
    [Parameter(Mandatory=$true)][string]$Image,
    [Parameter(Mandatory=$true)][string]$Out,
    [int]$Cx = 55,
    [int]$Cy = 330,
    [int]$Cw = 190,
    [int]$Ch = 75,
    [double]$Scale = 6.0
)
# Session-local body-text crop helper for the B5-0171 rescan.
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$src = New-Object System.Drawing.Bitmap($Image)
$dw = [int][math]::Round($Cw * $Scale)
$dh = [int][math]::Round($Ch * $Scale)
$bmp = New-Object System.Drawing.Bitmap($dw, $dh)
$g = [System.Drawing.Graphics]::FromImage($bmp)
$g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
$g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
$g.DrawImage($src, (New-Object System.Drawing.Rectangle(0, 0, $dw, $dh)), $Cx, $Cy, $Cw, $Ch, [System.Drawing.GraphicsUnit]::Pixel)
$g.Dispose()
$bmp.Save($Out, [System.Drawing.Imaging.ImageFormat]::Png)
$bmp.Dispose()
$src.Dispose()
"WROTE $Out"
