$cards = @('Colonial Fleet (Centauri)','Colonial Fleet (Human)','Colonial Fleet','Colonial Fleet (Narn)','Deep Space Fleet (Centauri)','Deep Space Fleet (Human)','Deep Space Fleet (Narn)','First Battle Fleet (Centauri)','First Battle Fleet (Human)','First Battle Fleet')
$base = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
foreach ($c in $cards) {
    $path = Join-Path $base "$c.jpg.gif"
    if (Test-Path $path) {
        $bytes = [System.IO.File]::ReadAllBytes($path)
        $hash = [System.BitConverter]::ToString(([System.Security.Cryptography.SHA256]::Create().ComputeHash($bytes))).Replace('-','').ToLower()
        Write-Output ($c + ":" + $bytes.Length + ":" + $hash)
    } else {
        Write-Output ($c + ":NOT FOUND")
    }
}