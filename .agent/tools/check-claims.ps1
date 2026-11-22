# Check claim file ages and scopes
$claimsDir = ".agent/CLAIMS"
$utcNow = [DateTimeOffset]::UtcNow.UtcDateTime

Get-ChildItem -LiteralPath $claimsDir -Filter "*.json" | Where-Object { $_.Name -notlike "*.RELEASED.json" } | ForEach-Object {
    $content = Get-Content -LiteralPath $_.FullName -Raw
    $claim = $content | ConvertFrom-Json
    
    $startedUtc = [DateTime]::Parse($claim.started_utc)
    $claimFileMtime = $_.LastWriteTimeUtc
    
    $claimAge = ($utcNow - $startedUtc).TotalMinutes
    $fileAge = ($utcNow - $claimFileMtime).TotalMinutes
    
    Write-Host "Claim: $($claim.task)"
    Write-Host "  Agent: $($claim.agent_id)"
    Write-Host "  Started UTC: $($claim.started_utc)"
    Write-Host "  Scope: $($claim.scope)"
    Write-Host "  Claim age: $claimAge minutes"
    Write-Host "  File mtime age: $fileAge minutes"
    Write-Host ""
}