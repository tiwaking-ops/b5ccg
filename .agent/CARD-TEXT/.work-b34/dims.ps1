Add-Type -AssemblyName System.Drawing
$files = @(
  'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Disaffected Human.jpg.gif',
  'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Disaffected Minbari.jpg.gif',
  'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\Disaffected Narn.jpg.gif',
  'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\char_draal.gif',
  'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\char_drigo.gif'
)
foreach ($f in $files) {
  $img = [System.Drawing.Image]::FromFile($f)
  Write-Output ($f + ' : ' + $img.Width + 'x' + $img.Height)
  $img.Dispose()
}