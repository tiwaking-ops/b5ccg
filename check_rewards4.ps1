$premiere = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' | ConvertFrom-Json
$conflicts = $premiere | Where-Object { $_.type -eq 'CONFLICT' }

foreach ($c in $conflicts) {
    $text = if ($c.text) { $c.text } else { '' }
    $reward = if ($c.influenceReward) { $c.influenceReward } else { 0 }
    
    # Check if text contains "influence" in any form
    $hasInfluence = $text -match 'influence'
    
    if ($reward -gt 0 -and -not $hasInfluence) {
        Write-Host "NO INFLUENCE WORD: $($c.id) ($($c.title)) - reward=$reward"
        Write-Host "  Text: $($text.Substring(0, [Math]::Min(200, $text.Length)))..."
        Write-Host ""
    }
}