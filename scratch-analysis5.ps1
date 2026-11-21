$mapNames=@{}
foreach($row in [System.IO.File]::ReadAllLines((Resolve-Path docs/RULE_COVERAGE_MAP.md))){
  if($row -notmatch '^\| `'){continue}
  $c=($row -split '\|'); for($k=0;$k -lt $c.Count;$k++){$c[$k]=$c[$k].Trim()}
  $n=$c[1].Trim('`'); $mapNames[$n]=1
}
$tag=@{}; $plain=@{}
foreach($f in Get-ChildItem b5ccg/out_gate -Filter *.log){
  foreach($l in [System.IO.File]::ReadAllLines($f.FullName)){
    if($l -match '^\s*\[[^\]]+\]\s+.*?:\s*(PASS|FAIL)\s*$'){ $n=$Matches[1].Trim(); if(-not $tag.ContainsKey($n)){$tag[$n]=1} }
    elseif($l -match '^\s*(PASS|FAIL)\s+(.+?)\s*$'){ $n=$Matches[2].Trim(); if(-not $plain.ContainsKey($n)){$plain[$n]=1} }
  }
}
Write-Output ("map unique={0} tagged unique={1} plain unique={2}" -f $mapNames.Count,$tag.Count,$plain.Count)
Write-Output ("map names found in TAGGED: {0}" -f (@($mapNames.Keys | Where-Object { $tag.ContainsKey($_) }).Count))
Write-Output ("map names found in PLAIN : {0}" -f (@($mapNames.Keys | Where-Object { $plain.ContainsKey($_) }).Count))
Write-Output ("map names found in NEITHER: {0}" -f (@($mapNames.Keys | Where-Object { -not $tag.ContainsKey($_) -and -not $plain.ContainsKey($_) }).Count))
Write-Output '--- map names not in tagged ---'
$mapNames.Keys | Where-Object { -not $tag.ContainsKey($_) } | ForEach-Object { "  $_" }
Write-Output '--- plain names that ARE map names ---'
$plain.Keys | Where-Object { $mapNames.ContainsKey($_) } | ForEach-Object { "  $_" }
