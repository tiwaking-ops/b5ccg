$cards = @('First Battle Fleet (Narn)','Picket Fleet (Centauri)','Picket Fleet (Human)','Picket Fleet','Picket Fleet (Narn)','Second Battle Fleet (Centauri)','Second Battle Fleet (Human)','Second Battle Fleet','Second Battle Fleet (Narn)')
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