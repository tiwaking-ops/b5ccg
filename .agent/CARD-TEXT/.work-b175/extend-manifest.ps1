# Rebuild MANIFEST-readable.csv with an imageKey column (seed requirement:
# manifest of exact set, id, title, imageKey if present, and mapped printing).
$PremPath = 'b5ccg\resources\cards\premiere.json'
$DelPath  = 'b5ccg\resources\cards\deluxe.json'
$Work = $PSScriptRoot
$premRaw = Get-Content $PremPath -Raw | ConvertFrom-Json
$delRaw  = Get-Content $DelPath -Raw | ConvertFrom-Json
if ($premRaw.PSObject.Properties['cards']) { $premCards = @($premRaw.cards) } else { $premCards = @($premRaw) }
$delCards = @($delRaw)
$keys = @{}
foreach ($r in $premCards) { $keys['premiere:' + $r.id] = '' + $r.imageKey }
foreach ($r in $delCards)  { $keys['deluxe:' + $r.id]  = '' + $r.imageKey }

$man = @(Import-Csv (Join-Path $Work 'MANIFEST-readable.csv'))
if ($man.Count -ne 161) { throw "expected 161 rows, got $($man.Count)" }
$rows = New-Object System.Collections.Generic.List[object]
foreach ($m in $man) {
    $k = $keys[$m.set + ':' + $m.id]
    if ($null -eq $k) { throw "manifest row not in pool: $($m.set) $($m.id)" }
    $rows.Add([PSCustomObject]@{
        set = $m.set; id = $m.id; title = $m.title; imageKey = $k
        via = $m.via; candidates = $m.candidates
    })
}
$rows | Export-Csv -LiteralPath (Join-Path $Work 'MANIFEST-readable.csv') -NoTypeInformation -Encoding UTF8
"rebuilt MANIFEST-readable.csv: $($rows.Count) rows; columns: $(($rows[0].PSObject.Properties.Name) -join ', ')"
"imageKey present on: $(@($rows | Where-Object { $_.imageKey }).Count) of $($rows.Count)"
