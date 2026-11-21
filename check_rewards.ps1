$premiere = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' | ConvertFrom-Json
$conflicts = $premiere | Where-Object { $_.type -eq 'CONFLICT' }
Write-Host "Total conflicts: $($conflicts.Count)"
foreach ($c in $conflicts) {
    $text = if ($c.text) { $c.text } else { '' }
    $reward = if ($c.influenceReward) { $c.influenceReward } else { 0 }
    $mentionsWinnerGain = $text -match 'winner.*gain.*influence|gain.*influence.*winner|wins.*\d+\s*influence'
    $mentionsLoserLose = $text -match 'loser.*lose.*influence|lose.*influence.*loser'
    if ($reward -gt 0 -and -not $mentionsWinnerGain -and -not $mentionsLoserLose) {
        Write-Host "MISMATCH: $($c.id) ($($c.title)) - reward=$reward but text doesn't mention influence"
        Write-Host "  Text: $($text.Substring(0, [Math]::Min(120, $text.Length)))..."
    }
}