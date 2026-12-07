package com.sss.monikaapps.feature.update_customer.data.local

import com.sss.monikaapps.feature.update_customer.data.dao.UpdateCustomerDao
import com.sss.monikaapps.feature.update_customer.data.entity.UpdateCustomerEntity

class UpdateCustomerLocalDataSourceImpl(private val dao: UpdateCustomerDao) :
    UpdateCustomerLocalDataSource {
    override suspend fun insertUpdateCustomer(data: UpdateCustomerEntity) {
        dao.insertUpdateCustomer(data)
    }
}