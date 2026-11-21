$lines = Get-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\deluxe.json'
$lines[2681] = '  "influenceReward": 0,'
$lines | Set-Content 'C:\temp\projects\b5ccg\b5ccg\resources\cards\deluxe.json'