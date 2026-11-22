$prem = Get-Content 'b5ccg\resources\cards\premiere.json' -Raw | ConvertFrom-Json
$del  = Get-Content 'b5ccg\resources\cards\deluxe.json' -Raw | ConvertFrom-Json
$all = @($prem.cards | Where-Object { $_.id -like 'char_*' }) + @($del | Where-Object { $_.id -like 'de_char_*' })
$ids = @('char_adira_tyree', 'char_gkar', 'char_minister_malachi', 'char_minbari_aide', 'char_zack_allen', 'char_londo_mollari', 'char_delenn', 'char_jeffrey_sinclair')
foreach ($id in $ids) {
    foreach ($r in ($all | Where-Object { ($_.id -eq $id) -or ($_.id -eq ('de_' + $id)) })) {
        "{0} | cost={1} dip={2} int={3} psi={4} lead={5} amb={6} sub={7}" -f $r.id, $r.cost, $r.diplomacy, $r.intrigue, $r.psi, $r.leadership, $r.isAmbassador, $r.subtype
    }
    ''
}
'--- pool text samples (rules vs rules+flavour) ---'
foreach ($id in @('char_adira_tyree', 'char_gkar', 'char_minbari_aide')) {
    $r = $all | Where-Object { $_.id -eq $id } | Select-Object -First 1
    "== $id text: $($r.text)"
}
