package com.sss.monikaapps.feature.update_customer.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import com.sss.monikaapps.feature.update_customer.data.entity.UpdateCustomerEntity

@Dao
interface UpdateCustomerDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUpdateCustomer(data: UpdateCustomerEntity)

}