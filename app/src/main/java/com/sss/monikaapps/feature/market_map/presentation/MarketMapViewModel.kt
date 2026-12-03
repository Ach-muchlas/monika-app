package com.sss.monikaapps.feature.market_map.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sss.monikaapps.common.data.SnackbarType
import com.sss.monikaapps.common.data.StatusNetwork
import com.sss.monikaapps.common.model.SnackbarData
import com.sss.monikaapps.common.response.DefaultAddResponse
import com.sss.monikaapps.common.result.Result
import com.sss.monikaapps.common.snackbar.SnackbarManager
import com.sss.monikaapps.feature.market_map.data.response.MarketMapResponse
import com.sss.monikaapps.feature.market_map.domain.usecase.AddMarketMapCommentUseCase
import com.sss.monikaapps.feature.market_map.domain.usecase.FetchMarketMapUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class MarketMapViewModel(
    private val fetchListMarketMap: FetchMarketMapUseCase,
    private val addMarketMapCommentUseCase: AddMarketMapCommentUseCase,
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // ✅ Trigger untuk memuat ulang list tanpa mengubah query
    private val _refreshTrigger = MutableStateFlow(0)

    private val _addCommentState = MutableStateFlow<Result<DefaultAddResponse>?>(null)
    val addCommentState: StateFlow<Result<DefaultAddResponse>?> = _addCommentState.asStateFlow()

    val marketMapState: StateFlow<Result<MarketMapResponse>> =
        combine(
            _searchQuery
                .debounce(300L.milliseconds)
                .distinctUntilChanged(),
            _refreshTrigger
        ) { query, _ -> query }
            .flatMapLatest { query ->
                fetchListMarketMap(query.ifBlank { null })
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000L),
                initialValue = Result.loading(null)
            )

    fun onSearchQueryChanged(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun refresh() {
        _refreshTrigger.update { it + 1 }
    }

    fun addComment(idMarket: String, comment: String) {
        if (_addCommentState.value?.status == StatusNetwork.LOADING) return

        viewModelScope.launch {
            addMarketMapCommentUseCase(idMarket, comment).collect { result ->
                _addCommentState.value = result

                when (result.status) {
                    StatusNetwork.SUCCESS -> {
                        SnackbarManager.showSnackbar(
                            SnackbarData("Komentar berhasil dikirim", SnackbarType.SUCCESS)
                        )
                        refresh() // ✅ muat ulang list agar "Komentar :" ter-update
                    }

                    StatusNetwork.ERROR -> {
                        SnackbarManager.showSnackbar(
                            SnackbarData(
                                result.message ?: "Gagal mengirim komentar",
                                SnackbarType.ERROR
                            )
                        )
                    }

                    StatusNetwork.LOADING -> Unit
                }
            }
        }
    }

    fun resetAddCommentState() {
        _addCommentState.value = null
    }
}