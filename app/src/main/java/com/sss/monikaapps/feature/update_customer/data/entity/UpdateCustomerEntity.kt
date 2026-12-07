package com.sss.monikaapps.feature.update_customer.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.sss.monikaapps.common.helper.GenerateRandomTextHelper.generateRandomId

@Entity(tableName = "update_customer_table")
data class UpdateCustomerEntity(
    @PrimaryKey val id: String = generateRandomId(),

    val customerId: String,
    val address: String,
    val nameOwner: String,
    val phones: String,
    val nik: Int,
    val latitude: String,
    val longitude: String,
    val reason: String,

    val syncStatus: Int = 0,
)