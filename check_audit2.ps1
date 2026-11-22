$files = Get-ChildItem 'C:\temp\projects\b5ccg\.agent\CARD-TEXT' -Filter 'conf_*.md' | Where-Object { $_.Name -ne 'README.md' }
$count = 0
foreach ($f in $files) {
    $content = Get-Content $f.FullName -Raw
    # Check if pool record mentions "Winner gains X Influence"
    if ($content -match "Winner gains \d+ Influence") {
        # Check if printed text (in the "Rules text" section) mentions winner gaining influence
        $printedHasInfluence = $content -match "If successful.*gain.*influence|If you win.*gain.*influence|If this conflict succeeds.*gain.*influence|winner.*gain.*influence|If you succeed.*gain.*influence"
        if (-not $printedHasInfluence) {
            $id = $f.BaseName
            Write-Host ($id + " - pool says Winner gains Influence but printed text may not")
            $count++
        }
    }
}
Write-Host ("Total: " + $count)