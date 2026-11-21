param()
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$b = New-Object System.Drawing.Bitmap('C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Carn Mollari.jpg.gif')
$min = 255; $max = 0; $sum = 0
for ($y = 369; $y -lt 382; $y++) {
    for ($x = 68; $x -lt 100; $x++) {
        $p = $b.GetPixel($x, $y)
        $g = [int]($p.R * 0.3 + $p.G * 0.59 + $p.B * 0.11)
        if ($g -lt $min) { $min = $g }
        if ($g -gt $max) { $max = $g }
        $sum += $g
    }
}
"min=$min max=$max avg=$([math]::Round($sum/416,1))"
$b.Dispose()
