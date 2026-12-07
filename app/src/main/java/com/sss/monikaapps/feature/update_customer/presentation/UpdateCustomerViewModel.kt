package com.sss.monikaapps.feature.update_customer.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sss.monikaapps.common.result.Result
import com.sss.monikaapps.feature.update_customer.presentation.state.UpdateOwnerFormState
import com.sss.monikaapps.feature.visit.data.entity.VisitEntity
import com.sss.monikaapps.feature.visit.domain.model.DataItemDetailVisitLocal
import com.sss.monikaapps.feature.visit.domain.usecase.FetchVisitDetailUseCase
import kotlinx.coroutines.launch
class UpdateCustomerViewModel(
    private val fetchVisitDetailUseCase: FetchVisitDetailUseCase,
) : ViewModel() {

    private val _customerDetailResult = MutableLiveData<Result<DataItemDetailVisitLocal>>()
    val customerDetailResult: LiveData<Result<DataItemDetailVisitLocal>> = _customerDetailResult

    var formState by mutableStateOf(UpdateOwnerFormState())
        private set

    private var isAddressInitialized = false

    fun fetchVisitDetail(idVisit: String) = viewModelScope.launch {
        _customerDetailResult.value = Result.loading(null)
        val result = fetchVisitDetailUseCase(idVisit)
        _customerDetailResult.value = result

        result.data?.header.let { data ->
            if (!isAddressInitialized) {
                formState = formState.copy(address = data?.address ?: "")
                isAddressInitialized = true
            }
        }
    }

    fun onLocationUpdated(lat: Double, lng: Double) {
        formState = formState.copy(
            currentLatitude = lat.toString(),
            currentLongitude = lng.toString()
        )
    }

    fun onAddressChange(value: String) {
        formState = formState.copy(address = value)
    }

    fun onOwnerNameChange(value: String) {
        formState = formState.copy(ownerName = value)
    }

    fun onOwnerPhoneChange(value: String) {
        formState = formState.copy(ownerPhone = value)
    }

    fun onOwnerNikChange(value: String) {
        formState = formState.copy(ownerNik = value)
    }

    fun onChangeReasonChange(value: String) {
        formState = formState.copy(changeReason = value)
    }

    fun onUpdateCoordinateChange(value: Boolean) {
        formState = formState.copy(isUpdateCoordinate = value)
    }
}