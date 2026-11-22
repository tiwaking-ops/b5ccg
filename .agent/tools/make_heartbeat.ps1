# Simple heartbeat writer - step 4 of AGENT_PROMPT.md
$ErrorActionPreference = 'Stop'

$repoRoot = "C:/temp/projects/b5ccg"
$agentId = "opencode-solar-mini4-05"
$state = "active"
$liveClaims = @("B5-0026")
$javac = "25.0.4.1"
$notes = "Opencoding in B5-0026 (docs/tooling): process-tax cuts (B2)"

$heartbeatsDir = "$repoRoot/.agent/HEARTBEATS"
if (-not (Test-Path $heartbeatsDir)) {
    New-Item -ItemType Directory -Path $heartbeatsDir -Force | Out-Null
}

$now = [DateTimeOffset]::UtcNow
$stamp = $now.ToString('yyyy-MM-ddTHH:mm:ssZ')

$heartbeat = [ordered]@{
    schema_version = 1
    agent_id       = $agentId
    utc            = $stamp
    state          = $state
    current_task   = $null
    live_claims    = $liveClaims
    javac          = $javac
    notes          = $notes
}

$json = $heartbeat | ConvertTo-Json -Depth 4
$path = Join-Path $heartbeatsDir ($agentId + ".json")
[IO.File]::WriteAllText($path, $json, (New-Object System.Text.UTF8Encoding($false)))

Write-Output "WROTE $path"
Write-Output "utc tool-stamped: $stamp"
Write-Output "state: $state"
Write-Output "live_claims count: $($liveClaims.Count)"