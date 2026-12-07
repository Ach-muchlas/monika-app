package com.sss.monikaapps.feature.update_customer.presentation.state

data class UpdateOwnerFormState(
    val address: String = "",
    val ownerName: String = "",
    val ownerPhone: String = "",
    val ownerNik: String = "",
    val changeReason: String = "",
    val isUpdateCoordinate: Boolean = true,
    val currentLatitude: String = "0.0",
    val currentLongitude: String = "0.0"
)