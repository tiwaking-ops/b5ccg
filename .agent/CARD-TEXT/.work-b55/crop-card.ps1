# B5-0173 crop helper - opencode-glm-5-3-flash-free-17
# Per card: read.jpg (full 1.5x), composite.jpg (full 1.5x + 6x rail + 5x corner),
# cols-12x.jpg (two 12x rail columns side by side). All cuts <= 1568 px.
# Method follows .agent/CARD-TEXT/.work-b54 (B5-0172) with the rail column
# widened slightly and the 12x ladder pre-cut so a second scale is always on disk.
param(
    [Parameter(Mandatory = $true)][string]$InPath,
    [Parameter(Mandatory = $true)][string]$OutDir,
    [int]$RailX = 0,
    [int]$RailW = 42,
    [int]$RailTop = 30,
    [int]$RailBottom = 288
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
if (-not (Test-Path -LiteralPath $InPath)) { throw "scan not found: $InPath" }
New-Item -ItemType Directory -Force -Path $OutDir | Out-Null

function Save-Scaled([System.Drawing.Bitmap]$src, [int]$x, [int]$y, [int]$w, [int]$h, [double]$scale, [string]$out) {
    $dw = [int][math]::Round($w * $scale); $dh = [int][math]::Round($h * $scale)
    if ($dw -gt 1568 -or $dh -gt 1568) { throw "crop $out would be ${dw}x${dh}, over the 1568 ceiling" }
    $bmp = New-Object System.Drawing.Bitmap($dw, $dh)
    $g = [System.Drawing.Graphics]::FromImage($bmp)
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
    $g.DrawImage($src, (New-Object System.Drawing.Rectangle(0, 0, $dw, $dh)),
                 (New-Object System.Drawing.Rectangle($x, $y, $w, $h)), [System.Drawing.GraphicsUnit]::Pixel)
    $g.Dispose()
    $bmp.Save($out, [System.Drawing.Imaging.ImageFormat]::Jpeg)
    $bmp.Dispose()
    Write-Output ("wrote {0} ({1}x{2})" -f $out, $dw, $dh)
}

$src = [System.Drawing.Bitmap]::new($InPath)
try {
    Write-Output ("source {0}: {1}x{2}" -f $InPath, $src.Width, $src.Height)
    $rh = $RailBottom - $RailTop

    # 1. read.jpg - full card at 1.5x
    Save-Scaled $src 0 0 $src.Width $src.Height 1.5 (Join-Path $OutDir 'read.jpg')

    # 2. composite.jpg - full 1.5x | rail 6x | corner 5x side by side
    $fullW = [int][math]::Round($src.Width * 1.5); $fullH = [int][math]::Round($src.Height * 1.5)
    $railW6 = [int]($RailW * 6);      $railH6 = [int]($rh * 6)
    $cW = 90; $cH = 90
    $cornerW5 = $cW * 5; $cornerH5 = $cH * 5
    $pad = 12
    $cornerX = $src.Width - $cW
    $cornerY = $src.Height - $cH
    $canvasW = $fullW + $pad + $railW6 + $pad + $cornerW5
    $canvasH = [Math]::Max($fullH, [Math]::Max($railH6, $cornerH5))
    if ($canvasH -gt 1568) { throw "composite height $canvasH over ceiling" }
    $canvas = New-Object System.Drawing.Bitmap($canvasW, $canvasH)
    $bgRect = New-Object System.Drawing.Rectangle(0, 0, $canvasW, $canvasH)
    $bg = New-Object System.Drawing.Drawing2D.LinearGradientBrush($bgRect, [System.Drawing.Color]::White, [System.Drawing.Color]::White, 0)
    $g = [System.Drawing.Graphics]::FromImage($canvas)
    $g.FillRectangle($bg, 0, 0, $canvasW, $canvasH)
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $x0 = 0
    $dstFull = New-Object System.Drawing.Rectangle($x0, 0, $fullW, $fullH)
    $srcFull = New-Object System.Drawing.Rectangle(0, 0, $src.Width, $src.Height)
    $g.DrawImage($src, $dstFull, $srcFull, [System.Drawing.GraphicsUnit]::Pixel)
    $x0 = $fullW + $pad
    $dstRail = New-Object System.Drawing.Rectangle($x0, 0, $railW6, $railH6)
    $srcRail = New-Object System.Drawing.Rectangle($RailX, $RailTop, $RailW, $rh)
    $g.DrawImage($src, $dstRail, $srcRail, [System.Drawing.GraphicsUnit]::Pixel)
    $x0 = $x0 + $railW6 + $pad
    $dstCorner = New-Object System.Drawing.Rectangle($x0, 0, $cornerW5, $cornerH5)
    $srcCorner = New-Object System.Drawing.Rectangle($cornerX, $cornerY, $cW, $cH)
    $g.DrawImage($src, $dstCorner, $srcCorner, [System.Drawing.GraphicsUnit]::Pixel)
    $g.Dispose(); $bg.Dispose()
    $comp = Join-Path $OutDir 'composite.jpg'
    $canvas.Save($comp, [System.Drawing.Imaging.ImageFormat]::Jpeg); $canvas.Dispose()
    Write-Output ("wrote {0} ({1}x{2})" -f $comp, $canvasW, $canvasH)

    # 3. cols-12x.jpg - two 12x rail columns (upper + lower) side by side
    $half = [int][math]::Floor($rh / 2)
    $lowTop = $RailTop + $half
    $lowH = $rh - $half
    $c1H = [int]($half * 12); $c2H = [int]($lowH * 12)
    $colW = [int]($RailW * 12)
    if ($c1H -gt 1568 -or $c2H -gt 1568) { throw "12x column over ceiling ($c1H/$c2H)" }
    $canvas2W = $colW * 2 + $pad; $canvas2H = [Math]::Max($c1H, $c2H)
    $canvas2 = New-Object System.Drawing.Bitmap($canvas2W, $canvas2H)
    $bg2Rect = New-Object System.Drawing.Rectangle(0, 0, $canvas2W, $canvas2H)
    $bg2 = New-Object System.Drawing.Drawing2D.LinearGradientBrush($bg2Rect, [System.Drawing.Color]::White, [System.Drawing.Color]::White, 0)
    $g2 = [System.Drawing.Graphics]::FromImage($canvas2)
    $g2.FillRectangle($bg2, 0, 0, $canvas2W, $canvas2H)
    $g2.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $dstUp = New-Object System.Drawing.Rectangle(0, 0, $colW, $c1H)
    $srcUp = New-Object System.Drawing.Rectangle($RailX, $RailTop, $RailW, $half)
    $g2.DrawImage($src, $dstUp, $srcUp, [System.Drawing.GraphicsUnit]::Pixel)
    $dstLow = New-Object System.Drawing.Rectangle(($colW + $pad), 0, $colW, $c2H)
    $srcLow = New-Object System.Drawing.Rectangle($RailX, $lowTop, $RailW, $lowH)
    $g2.DrawImage($src, $dstLow, $srcLow, [System.Drawing.GraphicsUnit]::Pixel)
    $g2.Dispose(); $bg2.Dispose()
    $cols = Join-Path $OutDir 'cols-12x.jpg'
    $canvas2.Save($cols, [System.Drawing.Imaging.ImageFormat]::Jpeg); $canvas2.Dispose()
    Write-Output ("wrote {0} ({1}x{2})" -f $cols, $canvas2W, $canvas2H)
} finally {
    $src.Dispose()
}
