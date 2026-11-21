$premiere = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json' | ConvertFrom-Json
$conflicts = $premiere | Where-Object { $_.type -eq 'CONFLICT' }

# Check for standard "Winner gains X Influence" pattern
$standardPattern = 'winner gains \d+ influence|wins?.*\d+\s*influence|gain.*\d+\s*influence.*winner'

foreach ($c in $conflicts) {
    $text = if ($c.text) { $c.text } else { '' }
    $reward = if ($c.influenceReward) { $c.influenceReward } else { 0 }
    
    $hasStandard = $text -match $standardPattern
    $hasAnyInfluenceNumber = $text -match '\d+\s*influence'
    
    if ($reward -gt 0 -and -not $hasStandard -and -not $hasAnyInfluenceNumber) {
        Write-Host "NO INFLUENCE MENTION: $($c.id) ($($c.title)) - reward=$reward"
        Write-Host "  Text: $($text.Substring(0, [Math]::Min(200, $text.Length)))..."
        Write-Host ""
    }
}