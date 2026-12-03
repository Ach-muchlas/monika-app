package com.sss.monikaapps.feature.market_map.domain.repository

import com.sss.monikaapps.common.response.DefaultAddResponse
import com.sss.monikaapps.feature.market_map.data.response.MarketMapResponse

interface MarketMapRepository {
    suspend fun fetchMarketMap(search: String?): MarketMapResponse?
    suspend fun addMarketMap(idMarket: String, comment: String): DefaultAddResponse?
}