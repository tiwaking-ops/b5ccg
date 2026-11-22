$rows = @()
$lineNo=0
foreach ($row in [System.IO.File]::ReadAllLines((Resolve-Path docs/RULE_COVERAGE_MAP.md))) {
  $lineNo++
  if ($row -notmatch '^\| `') { continue }
  $cells = ($row -split '\|')
  for ($k=0;$k -lt $cells.Count;$k++){ $cells[$k]=$cells[$k].Trim() }
  $rows += [pscustomobject]@{ Line=$lineNo; Cells=$cells.Count; Name=$cells[1].Trim('`'); Id=$cells[2].Trim('`'); Status=$cells[3] }
}
Write-Output ("rows: {0}" -f $rows.Count)
Write-Output '--- cell counts distribution ---'
$rows | Group-Object Cells | ForEach-Object { "  cells={0} count={1}" -f $_.Name, $_.Count }
Write-Output '--- bare-name collisions ---'
$bare=@{}
foreach ($r in $rows) { $b = $r.Name -replace '^\[[^\]]+\]\s*',''; if (-not $bare.ContainsKey($b)) { $bare[$b]=@() }; $bare[$b]+=$r }
foreach ($k in $bare.Keys) { if ($bare[$k].Count -gt 1) { Write-Output ("  BARE DUP: '{0}' x{1}" -f $k, $bare[$k].Count) } }
Write-Output '--- full-name collisions ---'
$full=@{}
foreach ($r in $rows) { if (-not $full.ContainsKey($r.Name)) { $full[$r.Name]=@() }; $full[$r.Name]+=$r }
foreach ($k in $full.Keys) { if ($full[$k].Count -gt 1) { Write-Output ("  FULL DUP: '{0}' x{1} ids={2}" -f $k, $full[$k].Count, (($full[$k].Id) -join ',')) } }
Write-Output '--- statuses ---'
$rows | Group-Object Status | ForEach-Object { "  {0} = {1}" -f $_.Name, $_.Count }
Write-Output '--- names without a leading tag ---'
foreach ($r in $rows) { if ($r.Name -notmatch '^\[[^\]]+\]') { Write-Output ("  L{0}: {1}" -f $r.Line, $r.Name) } }
