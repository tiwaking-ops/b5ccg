param(
    [string[]]$Cards = @(
        "enh_armed_resistance",
        "enh_assault_troops",
        "enh_babylon5_unrest",
        "enh_backroom_dealing",
        "enh_book_of_gquan",
        "enh_censure",
        "enh_commerce_raiding",
        "enh_concealed_weapon",
        "enh_covert_allies",
        "enh_crystal_cities"
    )
)

foreach ($card in $Cards) {
    Write-Host "============================================================"
    Write-Host "CARD ID : $card"
    Write-Host "============================================================"
    powershell -NoProfile -ExecutionPolicy Bypass -File ".agent\tools\find-card-scan.ps1" -CardId $card
    Write-Host ""
}
