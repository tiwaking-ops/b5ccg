Add-Type -AssemblyName System.Drawing
$Work = $PSScriptRoot
$fresh = @(Import-Csv (Join-Path $Work 'read-plan.csv') | Where-Object { $_.shared -eq 'fresh' })
$rows = New-Object System.Collections.Generic.List[object]
foreach ($r in $fresh) {
    try {
        $img = [System.Drawing.Image]::FromFile($r.scan)
        $rows.Add([PSCustomObject]@{ sheet = $r.sheet; scan = $r.scan; width = $img.Width; height = $img.Height })
        $img.Dispose()
    } catch {
        $rows.Add([PSCustomObject]@{ sheet = $r.sheet; scan = $r.scan; width = -1; height = -1 })
    }
}
$rows | Export-Csv -LiteralPath (Join-Path $Work 'dimensions.csv') -NoTypeInformation -Encoding UTF8
"dimension rows: $($rows.Count); failures: $(@($rows | Where-Object { $_.width -eq -1 }).Count)"
$bad = @($rows | Where-Object { $_.width -lt 200 })
"scans smaller than 200px: $($bad.Count)"
$bad | ForEach-Object { "  SMALL: $($_.sheet) $($_.width)x$($_.height)" }
