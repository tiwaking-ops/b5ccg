$j = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
$cards = @($j.cards)
Write-Host ("Total cards: " + $cards.Count)
$withMarks = $cards | Where-Object { $_.PSObject.Properties.Name -contains 'marks' }
Write-Host ("Cards with marks: " + $withMarks.Count)
$withoutMarks = $cards | Where-Object { -not ($_.PSObject.Properties.Name -contains 'marks') }
Write-Host ("Cards without marks: " + $withoutMarks.Count)
$withSource = $cards | Where-Object { $_.PSObject.Properties.Name -contains 'source_of_truth' }
Write-Host ("Cards with per-card source_of_truth: " + $withSource.Count)
$withSource | ForEach-Object { Write-Host ("  " + $_.id) }
$withTraits = $cards | Where-Object { $_.PSObject.Properties.Name -contains 'traits' }
Write-Host ("Cards with traits: " + $withTraits.Count)
$withTraits | ForEach-Object { Write-Host ("  " + $_.id + ": " + ($_.traits -join ', ')) }

# Check the 4 authoritative cards
foreach ($id in @('char_jeffrey_sinclair', 'char_gkar', 'char_delenn', 'char_londo_mollari')) {
    $card = $cards | Where-Object { $_.id -eq $id }
    if ($card) {
        $t = $card.text
        $c = $card.cost
        $tr = $card.traits -join ', '
        Write-Host ("AUTH " + $id + ": text='" + $t + "' cost=" + $c + " traits=" + $tr)
    }
}

# Check U+00C2
$rawBytes = [System.IO.File]::ReadAllBytes('C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json')
$u00c2 = 0
for ($i = 0; $i -lt $rawBytes.Length; $i++) {
    if ($rawBytes[$i] -eq 0xC2) { $u00c2++ }
}
Write-Host ("U+00C2 bytes in file: " + $u00c2)
