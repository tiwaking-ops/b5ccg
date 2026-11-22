$cards = @('Jeffrey Sinclair','Kha Mak','Londo Mollari','Minbari Agent','Minbari Aide','Minbari Captain','Narn Agent','Narn Aide','Narn Captain','Na Toth','Shal Mayan')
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