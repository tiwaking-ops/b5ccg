param(
    [string]$OutDir = ".agent/REPORTS/.work-b175"
)
$ErrorActionPreference = 'Stop'
$root = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images'
$sha = [System.Security.Cryptography.SHA256]::Create()
function Get-Sha256([string]$path) {
    $bytes = [System.IO.File]::ReadAllBytes($path)
    (($sha.ComputeHash($bytes) | ForEach-Object { $_.ToString('x2') }) -join '').Substring(0,16)
}
New-Item -ItemType Directory -Force -Path $OutDir | Out-Null

# --- Pool records ---
$prem = Get-Content b5ccg\resources\cards\premiere.json -Raw | ConvertFrom-Json
$del  = Get-Content b5ccg\resources\cards\deluxe.json -Raw  | ConvertFrom-Json
Write-Output ('premiere.json records : ' + @($prem).Count)
Write-Output ('deluxe.json records   : ' + @($del).Count)

$pc = @($prem | Where-Object { $_.id -like 'char_*' })
$dc = @($del  | Where-Object { $_.id -like 'de_char_*' })
Write-Output ('premiere char_* records : ' + $pc.Count)
Write-Output ('deluxe  de_char_* records : ' + $dc.Count)

# --- Image inventory ---
$files = Get-ChildItem -LiteralPath $root -File -Recurse
Write-Output ('image files total : ' + $files.Count)
$files | Group-Object Extension | Sort-Object Count -Descending | ForEach-Object {
    Write-Output ('  ext ' + $_.Name + ' : ' + $_.Count)
}
$subs = Get-ChildItem -LiteralPath $root -Directory
Write-Output ('subdirectories : ' + $subs.Count)
$subs | ForEach-Object { Write-Output ('  ' + $_.FullName) }

# --- Manifest: hashes ---
$manifest = New-Object System.Collections.Generic.List[string]
$manifest.Add('B5-0175 input-manifest (UTC ' + [DateTime]::UtcNow.ToString('yyyy-MM-ddTHH:mm:ssZ') + ')')
$manifest.Add('')
$manifest.Add('[set] pool record files')
$manifest.Add('sha256:16  bytes  path')
$mf = Get-Sha256 'b5ccg\resources\cards\premiere.json'
$df = Get-Sha256 'b5ccg\resources\cards\deluxe.json'
$manifest.Add($mf + '  ' + (Get-Item b5ccg\resources\cards\premiere.json).Length + '  b5ccg/resources/cards/premiere.json')
$manifest.Add($df + '  ' + (Get-Item b5ccg\resources\cards\deluxe.json).Length + '  b5ccg/resources/cards/deluxe.json')
$manifest.Add('')
$manifest.Add('[set] card_images root: ' + $root)
$manifest.Add('sha256:16  bytes  name')
foreach ($f in ($files | Sort-Object FullName)) {
    $manifest.Add((Get-Sha256 $f.FullName) + '  ' + $f.Length + '  ' + $f.Name)
}
$manifest | Set-Content -LiteralPath (Join-Path $OutDir 'MANIFEST.txt') -Encoding UTF8
Write-Output ('manifest written: ' + (Join-Path $OutDir 'MANIFEST.txt'))

# --- Character record list ---
$prem | Where-Object { $_.id -like 'char_*' } |
    Sort-Object id |
    ForEach-Object { [PSCustomObject]@{ id = $_.id; title = $_.title } } |
    Export-Csv -LiteralPath (Join-Path $OutDir 'premiere-chars.csv') -NoTypeInformation -Encoding UTF8
$del | Where-Object { $_.id -like 'de_char_*' } |
    Sort-Object id |
    ForEach-Object { [PSCustomObject]@{ id = $_.id; title = $_.title } } |
    Export-Csv -LiteralPath (Join-Path $OutDir 'deluxe-chars.csv') -NoTypeInformation -Encoding UTF8
Write-Output 'csv lists written'
