$cards = @('Balance','Contact with Vorlons','Declaration of War','Destiny Fulfilled','Early Warning','For the Good of All','Hidden Knowledge','Medical Assistance','Short Term Goals','Support Babylon 5','The Price of Power','Victory In My Grasp','You Are Not Ready','You Know My Reputation')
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