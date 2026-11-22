$mjPath = 'C:\temp\projects\Babylon5CCGGameDesign\investigations\card-images\sorted\MAPPING.json'
$mj = Get-Content $mjPath -Raw | ConvertFrom-Json
Write-Output ($mj.mapping.'Adira Tyree' | ConvertTo-Json -Depth 4)
Write-Output ($mj.mapping.'Morden' | ConvertTo-Json -Depth 4)
# any file entries carrying a sub-path?
$nSub = 0
$mj.mapping.PSObject.Properties | ForEach-Object {
    foreach ($f in $_.Value.files) {
        if ($f -match '\\|/' -or $f -match ':') { $nSub++; Write-Output ('SUBPATH-FILE: ' + $_.Name + ' -> ' + $f) }
    }
}
Write-Output ('file entries with separators: ' + $nSub)
