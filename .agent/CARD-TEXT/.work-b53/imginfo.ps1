param([Parameter(Mandatory=$true)][string]$Image)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.Drawing
$b = New-Object System.Drawing.Bitmap($Image)
"dims=$($b.Width)x$($b.Height) bytes=$([System.IO.FileInfo]::new($Image).Length)"
$b.Dispose()
