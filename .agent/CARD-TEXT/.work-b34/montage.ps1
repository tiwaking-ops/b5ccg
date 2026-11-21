# montage.ps1 - paste several crops side by side at identical scale into one PNG.
# Scope: card-text/b34 work helper (B5-0086). Writes nothing outside .work-b34.
# Usage: montage.ps1 -Spec "path|x,y,w,h;path|x,y,w,h;..." -Out <png> -Scale 8
# All crops are scaled with nearest-neighbour to Scale and laid out left to right
# with an 8px separator, on a white background. Top-aligned.
param(
    [Parameter(Mandatory = $true)][string]$Spec,
    [Parameter(Mandatory = $true)][string]$Out,
    [int]$Scale = 8,
    [ValidateSet('nearest','bilinear')][string]$Filter = 'nearest'
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$items = @()
foreach ($part in ($Spec -split ';')) {
    $bits = $part.Trim() -split '\|'
    $path = $bits[0]
    $coords = $bits[1] -split ','
    $items += [pscustomobject]@{
        Path = $path
        X = [int]$coords[0]; Y = [int]$coords[1]; W = [int]$coords[2]; H = [int]$coords[3]
    }
}
$maxH = 0
foreach ($it in $items) { if ($it.H -gt $maxH) { $maxH = $it.H } }
$sep = 8
$totalW = $sep
foreach ($it in $items) { $totalW += ($it.W * $Scale) + $sep }
$totalH = ($maxH * $Scale) + 2 * $sep
$dst = New-Object System.Drawing.Bitmap($totalW, $totalH)
$g = [System.Drawing.Graphics]::FromImage($dst)
$g.Clear([System.Drawing.Color]::White)
if ($Filter -eq 'nearest') {
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::NearestNeighbor
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::Half
} else {
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
}
$cx = $sep
foreach ($it in $items) {
    $src = New-Object System.Drawing.Bitmap($it.Path)
    $rect = New-Object System.Drawing.Rectangle($it.X, $it.Y, $it.W, $it.H)
    $crop = $src.Clone($rect, $src.PixelFormat)
    $dstW = $it.W * $Scale
    $dstH = $it.H * $Scale
    $g.DrawImage($crop, (New-Object System.Drawing.Rectangle($cx, $sep, $dstW, $dstH)))
    $crop.Dispose(); $src.Dispose()
    $cx += ($it.W * $Scale) + $sep
}
$g.Dispose()
$dst.Save($Out, [System.Drawing.Imaging.ImageFormat]::Png)
$dst.Dispose()
Write-Output ("WROTE " + $Out + "  " + $totalW + "x" + $totalH + "  " + (Get-Item $Out).Length + " bytes")
exit 0
