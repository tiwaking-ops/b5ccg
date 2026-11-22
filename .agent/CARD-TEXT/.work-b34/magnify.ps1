# magnify.ps1 - crop + upscale a card scan region to PNG for reading by eye.
# Scope: card-text/b34 work helper (B5-0086). Writes nothing outside .work-b34.
# Usage: powershell -NoProfile -ExecutionPolicy Bypass -File magnify.ps1 -In <img> -Out <png>
#        [-Scale 6] [-X 0] [-Y 0] [-W 0] [-H 0]   (W/H 0 = whole image)
param(
    [Parameter(Mandatory = $true)][string]$In,
    [Parameter(Mandatory = $true)][string]$Out,
    [int]$Scale = 6,
    [int]$X = 0,
    [int]$Y = 0,
    [int]$W = 0,
    [int]$H = 0,
    [ValidateSet('png','jpg')][string]$Format = 'jpg',
    [int]$Quality = 85,
    [ValidateSet('bilinear','nearest')][string]$Filter = 'bilinear',
    [switch]$Binarize,
    [int]$Threshold = 128
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$src = New-Object System.Drawing.Bitmap($In)
if ($W -le 0) { $W = $src.Width; $X = 0 }
if ($H -le 0) { $H = $src.Height; $Y = 0 }
if (($X + $W) -gt $src.Width -or ($Y + $H) -gt $src.Height -or $X -lt 0 -or $Y -lt 0) {
    Write-Error "crop out of bounds: img $($src.Width)x$($src.Height) rect $X,$Y,$W,$H"
    exit 2
}
$rect = New-Object System.Drawing.Rectangle($X, $Y, $W, $H)
$crop = $src.Clone($rect, $src.PixelFormat)
if ($Binarize) {
    $gray = New-Object System.Drawing.Bitmap($W, $H)
    for ($px = 0; $px -lt $W; $px++) {
        for ($py = 0; $py -lt $H; $py++) {
            $c = $crop.GetPixel($px, $py)
            $lum = [int](0.299 * $c.R + 0.587 * $c.G + 0.114 * $c.B)
            if ($lum -ge $Threshold) { $v = [System.Drawing.Color]::White } else { $v = [System.Drawing.Color]::Black }
            $gray.SetPixel($px, $py, $v)
        }
    }
    $crop.Dispose()
    $crop = $gray
}
$dstW = $W * $Scale
$dstH = $H * $Scale
$dst = New-Object System.Drawing.Bitmap($dstW, $dstH)
$g = [System.Drawing.Graphics]::FromImage($dst)
if ($Filter -eq 'nearest' -or $Binarize) {
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::NearestNeighbor
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::Half
} else {
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
}
$g.DrawImage($crop, 0, 0, $dstW, $dstH)
$g.Dispose()
if ($Format -eq 'jpg') {
    $codec = [System.Drawing.Imaging.ImageCodecInfo]::GetImageEncoders() | Where-Object { $_.MimeType -eq 'image/jpeg' }
    $ep = New-Object System.Drawing.Imaging.EncoderParameters(1)
    $ep.Param[0] = New-Object System.Drawing.Imaging.EncoderParameter([System.Drawing.Imaging.Encoder]::Quality, $Quality)
    $dst.Save($Out, $codec, $ep)
} else {
    $dst.Save($Out, [System.Drawing.Imaging.ImageFormat]::Png)
}
$dst.Dispose(); $crop.Dispose(); $src.Dispose()
$size = (Get-Item $Out).Length
Write-Output ("WROTE " + $Out + "  src-rect " + $W + "x" + $H + " at " + $X + "," + $Y + "  scale " + $Scale + " -> " + $dstW + "x" + $dstH + "  " + $size + " bytes")
exit 0
