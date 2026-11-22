param(
    [string[]]$CardIds = @(
        "fleet_colonial_centauri",
        "fleet_colonial_human",
        "fleet_colonial_minbari",
        "fleet_colonial_narn",
        "fleet_deep_space_centauri",
        "fleet_deep_space_human",
        "fleet_deep_space_minbari",
        "fleet_deep_space_narn",
        "fleet_drazi_sunhawk",
        "fleet_expeditionary_centauri"
    )
)
foreach ($id in $CardIds) {
    Write-Host "=== $id ==="
    powershell -NoProfile -ExecutionPolicy Bypass -File .agent\tools\find-card-scan.ps1 -CardId $id 2>&1 | Select-Object -Skip 1
    Write-Host ""
}
