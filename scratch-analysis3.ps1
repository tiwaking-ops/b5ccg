$indexIds = @()
foreach ($row in [System.IO.File]::ReadAllLines((Resolve-Path docs/RULE_INDEX.md))) {
  if ($row -notmatch '^\| RB:') { continue }
  $cells = ($row -split '\|')
  for ($k=0;$k -lt $cells.Count;$k++){ $cells[$k]=$cells[$k].Trim() }
  if ($cells.Count -lt 6) { continue }
  $name=$cells[1]
  if ($name.Contains(' ')) { continue }
  $rangeRaw = $cells[3] -replace "[─–—―]", '-'
  if ($rangeRaw -match '^(\d+)-(\d+)$') { continue }
  elseif ($rangeRaw -match '^(\d+)$') { continue } else { continue }
  $indexIds += $cells[1]
}
Write-Output ("index ids: {0}" -f $indexIds.Count)
$mapIds = @{}
foreach ($row in [System.IO.File]::ReadAllLines((Resolve-Path docs/RULE_COVERAGE_MAP.md))) {
  if ($row -notmatch '^\| `') { continue }
  $cells=($row -split '\|'); for ($k=0;$k -lt $cells.Count;$k++){ $cells[$k]=$cells[$k].Trim() }
  if ($cells.Count -lt 5) { continue }
  $mapIds[$cells[2].Trim('`')] = $true
}
Write-Output ("distinct map ids: {0}" -f $mapIds.Count)
foreach ($id in ($mapIds.Keys | Sort-Object)) { if ($indexIds -notcontains $id) { Write-Output ("  NOT IN INDEX: {0}" -f $id) } }
