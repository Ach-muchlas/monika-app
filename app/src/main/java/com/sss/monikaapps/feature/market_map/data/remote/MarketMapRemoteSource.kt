package com.sss.monikaapps.feature.market_map.data.remote

import com.sss.monikaapps.common.helper.ResponseHelper.parseErrorResponse
import com.sss.monikaapps.common.response.DefaultAddResponse
import com.sss.monikaapps.feature.market_map.data.response.MarketMapResponse
import com.sss.monikaapps.network.ApiService

class MarketMapRemoteSource(private val apiService: ApiService) {

    suspend fun getMarketMap(search: String?): MarketMapResponse? {
        val response = apiService.fetchMarketMap(search)

        if (!response.isSuccessful) {
            throw RuntimeException(parseErrorResponse(response))
        }

        return response.body()
    }

    suspend fun addCommentMarketMap(idMarket: String, comment: String): DefaultAddResponse? {
        val response = apiService.addCommentMarketMap(idMarket, comment)

        if (!response.isSuccessful) {
            throw RuntimeException(parseErrorResponse(response))
        }

        return response.body()
    }
}