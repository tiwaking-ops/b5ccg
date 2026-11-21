$j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
$authIds = @('char_jeffrey_sinclair', 'char_gkar', 'char_delenn', 'char_londo_mollari')
$remaining = @()
foreach ($card in $j.cards) {
    if ($card.type -eq 'CHARACTER' -and $card.PSObject.Properties.Name -contains 'source_of_truth') {
        $remaining += $card.id
    }
}
Write-Host "Remaining CHARACTER cards with source_of_truth: $($remaining.Count)"
$remaining | ForEach-Object { Write-Host "  $_" }
# Verify the 4 authoritative ones still have it
foreach ($id in $authIds) {
    $card = $j.cards | Where-Object { $_.id -eq $id }
    if ($card) {
        $has = if ($card.PSObject.Properties.Name -contains 'source_of_truth') { "YES" } else { "NO" }
        Write-Host ("  AUTH " + $id + ": source_of_truth=" + $has)
    }
}
