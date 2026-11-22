$lines = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json'
$lines[3255] = '  "influenceReward": 0,'
$lines | Set-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\premiere.json'