param()
# Session-local crop generator for the B5-0171 (card-text/b53) rescan.
# Not a registered tool: lives inside the batch's .work directory.
# Renders per card: full 2x bicubic, left strip 6x bicubic, 12x bicubic, 12x nearest
# (independent render), cost-corner 8x bicubic.

$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing

$root = Split-Path -Parent $PSScriptRoot        # .agent/CARD-TEXT
$out  = Join-Path $PSScriptRoot 'crops'
New-Item -ItemType Directory -Force -Path $out | Out-Null

function Save-Crop([System.Drawing.Bitmap]$src, [string]$name, [int]$cx, [int]$cy, [int]$cw, [int]$ch, [float]$scale, [System.Drawing.Drawing2D.InterpolationMode]$mode) {
    $dw = [int][math]::Round($cw * $scale); $dh = [int][math]::Round($ch * $scale)
    $bmp = New-Object System.Drawing.Bitmap($dw, $dh)
    $g = [System.Drawing.Graphics]::FromImage($bmp)
    $g.InterpolationMode = $mode
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
    $g.DrawImage($src, (New-Object System.Drawing.Rectangle(0, 0, $dw, $dh)),
                 $cx, $cy, $cw, $ch, [System.Drawing.GraphicsUnit]::Pixel)
    $g.Dispose()
    $bmp.Save($name, [System.Drawing.Imaging.ImageFormat]::Png)
    $bmp.Dispose()
}

$cards = @(
    @{ id = 'char_adira_tyree';      f = 'Adira Tyree.jpg.gif' },
    @{ id = 'char_ashan';            f = 'Ashan.jpg.gif' },
    @{ id = 'char_bester';           f = 'Bester.jpg.gif' },
    @{ id = 'char_carn_mollari';     f = 'Carn Mollari.jpg.gif' },
    @{ id = 'char_catherine_sakai';  f = 'Catherine Sakai.jpg.gif' },
    @{ id = 'char_centauri_agent';   f = 'Centauri Agent.jpg.gif' },
    @{ id = 'char_centauri_aide';    f = 'Centauri Aide.jpg.gif' },
    @{ id = 'char_centauri_captain'; f = 'Centauri Captain.jpg.gif' },
    @{ id = 'char_centauri_telepath';f = 'Centauri Telepath.jpg.gif' },
    @{ id = 'char_cynthia_torqueman';f = 'Cynthia Torqueman.jpg.gif' },
    @{ id = 'char_gsten';            f = 'G Sten.jpg.gif' },
    @{ id = 'char_hedronn';          f = 'Hedronn.jpg.gif' },
    @{ id = 'char_human_agent';      f = 'Human Agent.jpg.gif' },
    @{ id = 'char_human_aide';       f = 'Human Aide.jpg.gif' },
    @{ id = 'char_human_captain';    f = 'Human Captain.jpg.gif' },
    @{ id = 'char_jadoc';            f = 'Ja Doc.jpg.gif' },
    @{ id = 'char_jason_ironheart';  f = 'Jason Ironheart.jpg.gif' }
)

$imgRoot = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'

foreach ($c in $cards) {
    $path = Join-Path $imgRoot $c.f
    $src = New-Object System.Drawing.Bitmap($path)   # reads JPEG bytes despite .gif name
    "SRC $($c.id) loaded=$($src.Width)x$($src.Height) format=$($src.RawFormat).ToString()"
    Save-Crop $src (Join-Path $out "$($c.id)-full2x.png")          0   0   $src.Width $src.Height 2.0        ([System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic)
    Save-Crop $src (Join-Path $out "$($c.id)-left6x.png")          0  30  90 230              6.0        ([System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic)
    Save-Crop $src (Join-Path $out "$($c.id)-left12x.png")         0  30  90 230              12.0       ([System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic)
    Save-Crop $src (Join-Path $out "$($c.id)-left12nn.png")        0  30  90 230              12.0       ([System.Drawing.Drawing2D.InterpolationMode]::NearestNeighbor)
    Save-Crop $src (Join-Path $out "$($c.id)-corner8x.png")      225 360  80 ($src.Height-360) 8.0       ([System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic)
    $src.Dispose()
}
"DONE"
