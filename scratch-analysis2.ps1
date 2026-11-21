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
$byName = @{}
foreach ($f in (Get-ChildItem b5ccg/out_gate -Filter *.log -File)) {
  foreach ($line in [System.IO.File]::ReadAllLines($f.FullName)) {
    if ($line -match '^\s*(\[[^\]]+\]\s+.*?):\s*(PASS|FAIL)\s*$') {
      $n=$Matches[1].Trim()
      if (-not $byName.ContainsKey($n)) { $byName[$n]=@{} }
      $byName[$n][$Matches[2]] = $true
    }
  }
}
$fails=@(); $conflicts=@()
foreach ($m in ($mapRows | Select-Object -ExpandProperty CheckName -Unique)) {
  $st = $byName[$m]
  if ($st.ContainsKey('FAIL') -and $st.ContainsKey('PASS')) { $conflicts += $m }
  elseif ($st.ContainsKey('FAIL')) { $fails += $m }
}
Write-Output ("mapped checks FAILING: {0}" -f $fails.Count)
foreach ($f in $fails) { Write-Output ("  FAIL: {0}" -f $f) }
Write-Output ("mapped checks CONFLICTING (PASS+FAIL): {0}" -f $conflicts.Count)
foreach ($c in $conflicts) { Write-Output ("  CONF: {0}" -f $c) }
# global conflict count across all tagged names
$gc = @($byName.Keys | Where-Object { $byName[$_].ContainsKey('FAIL') -and $byName[$_].ContainsKey('PASS') })
Write-Output ("global tagged names with both PASS and FAIL: {0}" -f $gc.Count)
foreach ($c in ($gc | Select-Object -First 20)) { Write-Output ("  GCONF: {0}" -f $c) }
