$premiere = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' | ConvertFrom-Json
$conflicts = $premiere | Where-Object { $_.type -eq 'CONFLICT' }
Write-Host "Total conflicts: $($conflicts.Count)"

$mismatches = 0
foreach ($c in $conflicts) {
    $text = if ($c.text) { $c.text } else { '' }
    $reward = if ($c.influenceReward) { $c.influenceReward } else { 0 }
    
    # More comprehensive check for influence gain/loss mentions
    $mentionsWinnerGain = $text -match 'winner.*gain.*influence|gain.*influence.*winner|wins.*\d+\s*influence|if successful.*gain.*influence|if you win.*gain.*influence|if this conflict.*gain.*influence|if successful.*you.*gain.*influence'
    $mentionsLoserLose = $text -match 'loser.*lose.*influence|lose.*influence.*loser|if unsuccessful.*lose.*influence|if you lose.*lose.*influence|if this conflict fails.*lose.*influence'
    $mentionsInfluenceReward = $text -match 'influence.*reward|reward.*influence|gain.*\d+\s*influence|lose.*\d+\s*influence'
    
    # Check for any mention of influence change related to winning/losing
    $mentionsAnyInfluenceChange = $text -match '\d+\s*influence' -and ($text -match 'gain|lose|win|loss|lose')
    
    if ($reward -gt 0 -and -not $mentionsWinnerGain -and -not $mentionsLoserLose -and -not $mentionsAnyInfluenceChange) {
        $mismatches++
        Write-Host "MISMATCH: $($c.id) ($($c.title)) - reward=$reward but text doesn't clearly mention influence change for winner/loser"
        Write-Host "  Text: $($text.Substring(0, [Math]::Min(200, $text.Length)))..."
        Write-Host ""
    }
}

Write-Host "Total mismatches: $mismatches"