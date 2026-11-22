$mapRows = @()
$lineNo = 0
foreach ($row in [System.IO.File]::ReadAllLines((Resolve-Path docs/RULE_COVERAGE_MAP.md))) {
  $lineNo++
  if ($row -notmatch '^\| `') { continue }
  $cells = ($row -split '\|')
  for ($k=0; $k -lt $cells.Count; $k++) { $cells[$k]=$cells[$k].Trim() }
  if ($cells.Count -lt 5) { continue }
  $mapRows += [pscustomobject]@{ CheckName=$cells[1].Trim('`'); Id=$cells[2].Trim('`'); Status=$cells[3]; Line=$lineNo }
}
Write-Output ("map rows: {0}" -f $mapRows.Count)
Write-Output ("unique check names: {0}" -f (@($mapRows | Select-Object -ExpandProperty CheckName -Unique)).Count)
Write-Output ("verified: {0} unverified: {1}" -f @($mapRows|?{$_.Status -eq 'verified'}).Count, @($mapRows|?{$_.Status -eq 'unverified'}).Count)

# gather all gate artifacts
$tagged = @{}
$plain  = @{}
foreach ($f in (Get-ChildItem b5ccg/out_gate -Filter *.log -File)) {
  foreach ($line in [System.IO.File]::ReadAllLines($f.FullName)) {
    if ($line -match '^\s*(\[[^\]]+\]\s+.*?):\s*(PASS|FAIL)\s*$') { $tagged[$Matches[1].Trim()] = $Matches[2] }
    elseif ($line -match '^(PASS|FAIL)\s+(.*\S)\s*$') { $n=$Matches[2]; if (-not $plain.ContainsKey($n)) { $plain[$n]=$Matches[1] } }
  }
}
Write-Output ("tagged names: {0}  plain names: {1}" -f $tagged.Count, $plain.Count)

$hitTagged=0; $hitPlain=0; $miss=@()
foreach ($m in $mapRows) {
  if ($tagged.ContainsKey($m.CheckName)) { $hitTagged++; continue }
  # try plain: strip tag prefix
  $bare = $m.CheckName -replace '^\[[^\]]+\]\s*',''
  if ($plain.ContainsKey($bare)) { $hitPlain++; continue }
  $miss += $m
}
Write-Output ("map names found via tagged: {0}, via plain(bare): {1}, missing: {2}" -f $hitTagged,$hitPlain,$miss.Count)
foreach ($m in $miss) { Write-Output ("  MISS L{0}: {1}" -f $m.Line, $m.CheckName) }
