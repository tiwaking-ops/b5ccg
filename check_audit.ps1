$files = Get-ChildItem 'C:\temp\projects\b5ccg\.agent\CARD-TEXT' -Filter 'conf_*.md' | Where-Object { $_.Name -ne 'README.md' }
foreach ($f in $files) {
    $content = Get-Content $f.FullName -Raw
    if ($content -match "Winner gains \d+ Influence") {
        $printedHasInfluence = $content -match "If successful.*gain.*influence|If you win.*gain.*influence|If this conflict succeeds.*gain.*influence|winner.*gain.*influence"
        if (-not $printedHasInfluence) {
            $id = $f.BaseName
            Write-Host ($id + ": pool says Winner gains Influence but printed text may not")
        }
    }
}