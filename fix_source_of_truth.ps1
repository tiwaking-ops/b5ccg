$j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json

# Authoritative character ids actually present in authoritative-character-data.json
$authIds = @('char_jeffrey_sinclair', 'char_gkar', 'char_delenn', 'char_londo_mollari')

$fixed = 0
foreach ($card in $j.cards) {
    if ($card.type -eq 'CHARACTER' -and $card.PSObject.Properties.Name -contains 'source_of_truth') {
        if ($authIds -notcontains $card.id) {
            $card.PSObject.Properties.Remove('source_of_truth')
            $fixed++
        }
    }
}

$json = $j | ConvertTo-Json -Depth 100
[System.IO.File]::WriteAllText('C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json', $json, (New-Object System.Text.UTF8Encoding($false)))
Write-Host "Removed false source_of_truth from $fixed cards"