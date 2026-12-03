package com.sss.monikaapps.feature.market_map.domain.usecase

import com.sss.monikaapps.common.response.DefaultAddResponse
import com.sss.monikaapps.common.result.Result
import com.sss.monikaapps.feature.market_map.domain.repository.MarketMapRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlin.coroutines.cancellation.CancellationException

class AddMarketMapCommentUseCase(
    private val repository: MarketMapRepository // ganti dengan nama interface repo Anda
) {
    operator fun invoke(
        idMarket: String,
        comment: String
    ): Flow<Result<DefaultAddResponse>> = flow {
        emit(Result.loading(null))
        try {
            val response = repository.addMarketMap(idMarket, comment)
            emit(Result.success(response))
        } catch (e: CancellationException) {
            throw e // jangan ditelan, supaya coroutine bisa dibatalkan
        } catch (e: Exception) {
            emit(Result.error(null, e.message ?: "Gagal mengirim komentar"))
        }
    }.flowOn(Dispatchers.IO)
}