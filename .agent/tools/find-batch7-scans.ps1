param(
    [string[]]$Cards = @(
        "enh_draft",
        "enh_energy_mines",
        "enh_exploitation",
        "enh_fixed_in_their_ways",
        "enh_fleet_support_base",
        "enh_forced_commitment",
        "enh_isolated",
        "enh_isolationism",
        "enh_judgment_by_success",
        "enh_latent_telepath"
    )
)

foreach ($card in $Cards) {
    Write-Host "============================================================"
    Write-Host "CARD ID : $card"
    Write-Host "============================================================"
    powershell -NoProfile -ExecutionPolicy Bypass -File ".agent\tools\find-card-scan.ps1" -CardId $card
    Write-Host ""
}
