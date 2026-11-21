# Duplicate-ID / imageKey / title flagging + manifest reconciliation (B5-0175).
$PremPath = 'b5ccg\resources\cards\premiere.json'
$DelPath  = 'b5ccg\resources\cards\deluxe.json'
$premRaw = Get-Content $PremPath -Raw | ConvertFrom-Json
$delRaw  = Get-Content $DelPath -Raw | ConvertFrom-Json
if ($premRaw.PSObject.Properties['cards']) { $premCards = @($premRaw.cards) } else { $premCards = @($premRaw) }
$delCards = @($delRaw)
$pc = @($premCards | Where-Object { $_.id -like 'char_*' })
$dc = @($delCards  | Where-Object { $_.id -like 'de_char_*' })

foreach ($spec in @(@('premiere', $pc), @('deluxe', $dc))) {
    $set = $spec[0]; $cards = @($spec[1])
    $dupId = @($cards | Group-Object id | Where-Object { $_.Count -gt 1 })
    "[$set] character records: $($cards.Count); duplicate ids: $($dupId.Count)"
    $dupId | ForEach-Object { "  DUP-ID: $($_.Name) x$($_.Count)" }
    $withKey = @($cards | Where-Object { $_.PSObject.Properties['imageKey'] -and $_.imageKey })
    "[$set] records with imageKey: $($withKey.Count)"
    $dupKey = @($withKey | Group-Object imageKey | Where-Object { $_.Count -gt 1 })
    "[$set] duplicate imageKeys: $($dupKey.Count)"
    $dupKey | ForEach-Object { "  DUP-KEY: $($_.Name) -> $((($_.Group | ForEach-Object { $_.id }) -join ','))" }
    $dupTitle = @($cards | Group-Object title | Where-Object { $_.Count -gt 1 })
    "[$set] duplicate titles (alias check): $($dupTitle.Count)"
    $dupTitle | ForEach-Object { "  DUP-TITLE: $($_.Name) -> $((($_.Group | ForEach-Object { $_.id }) -join ','))" }
}

# manifest reconciliation: rows per set vs pool counts
$man = @(Import-Csv "$PSScriptRoot\MANIFEST-readable.csv")
"manifest rows: $($man.Count) (premiere $(@($man | Where-Object { $_.set -eq 'premiere' }).Count), deluxe $(@($man | Where-Object { $_.set -eq 'deluxe' }).Count))"
if ($man.Count -ne ($pc.Count + $dc.Count)) { throw 'manifest total != pool character total' }
"manifest columns: $(($man[0].PSObject.Properties.Name) -join ', ')"

# prior-transcription overlap (read-only): how many records already have a legacy transcription
$prior = @(Get-ChildItem '.agent\CARD-TEXT' -Filter 'char_*.md' -File | Where-Object { $_.FullName -notmatch '\\.work-b' })
"prior top-level transcriptions (excluding .work-* workspaces): $($prior.Count)"
$pm = @{}
foreach ($m in $man) { $pm[$m.id] = $m }
$overlap = @(foreach ($f in $prior) { $b = $f.BaseName; if ($pm.ContainsKey($b) -or $pm.ContainsKey('de_' + $b)) { $f.Name } })
"prior files overlapping B5-0175 record ids: $($overlap.Count)"
$overlap | ForEach-Object { "  PRIOR: $_" }
