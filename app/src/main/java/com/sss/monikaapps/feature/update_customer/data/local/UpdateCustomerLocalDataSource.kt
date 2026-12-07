package com.sss.monikaapps.feature.update_customer.data.local

import com.sss.monikaapps.feature.update_customer.data.entity.UpdateCustomerEntity

interface UpdateCustomerLocalDataSource {
    suspend fun insertUpdateCustomer(data: UpdateCustomerEntity)
}