package com.sss.monikaapps.feature.market_map.domain.usecase

import com.sss.monikaapps.common.result.Result
import com.sss.monikaapps.feature.market_map.data.response.MarketMapResponse
import com.sss.monikaapps.feature.market_map.domain.repository.MarketMapRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class FetchMarketMapUseCase(private val repository: MarketMapRepository) {
    operator fun invoke(search: String? = null): Flow<Result<MarketMapResponse>> = flow {
        emit(Result.loading(null))
        try {
            val response = repository.fetchMarketMap(search)
            if (response != null) {
                emit(Result.success(response))
            } else {
                emit(Result.error(null, "Data kosong atau tidak ditemukan"))
            }
        } catch (e: Exception) {
            emit(Result.error(null, e.localizedMessage ?: "Terjadi kesalahan koneksi"))
        }
    }
}