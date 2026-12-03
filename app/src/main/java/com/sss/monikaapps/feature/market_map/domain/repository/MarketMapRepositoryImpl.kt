package com.sss.monikaapps.feature.market_map.domain.repository

import com.sss.monikaapps.common.response.DefaultAddResponse
import com.sss.monikaapps.feature.market_map.data.remote.MarketMapRemoteSource
import com.sss.monikaapps.feature.market_map.data.response.MarketMapResponse

class MarketMapRepositoryImpl(private val remote: MarketMapRemoteSource) : MarketMapRepository {
    override suspend fun fetchMarketMap(search: String?): MarketMapResponse? {
        return remote.getMarketMap(search)
    }

    override suspend fun addMarketMap(
        idMarket: String,
        comment: String
    ): DefaultAddResponse? {
        return remote.addCommentMarketMap(idMarket, comment)
    }
}