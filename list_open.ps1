$content = Get-Content 'C:\temp\projects\b5ccg\.agent\TASK_LEDGER.md' -Raw
$lines = $content -split '\r?\n'
foreach ($line in $lines) {
    if ($line -match '^\| B5-' -and ($line -like '*| OPEN |*' -or $line -like '*| CLAIMED |*' -or $line -like '*| BLOCKED |*')) {
        $parts = $line -split '\|'
        $id = $parts[1].Trim()
        $status = $parts[2].Trim()
        $task = $parts[3].Trim()
        Write-Host ("$id | $status | $task")
    }
}
