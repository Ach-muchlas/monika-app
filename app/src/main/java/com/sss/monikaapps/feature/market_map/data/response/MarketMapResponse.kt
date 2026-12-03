package com.sss.monikaapps.feature.market_map.data.response

import com.google.gson.annotations.SerializedName

data class MarketMapResponse(

    @field:SerializedName("data")
    val data: List<DataItemMarketMap>? = null,

    @field:SerializedName("jumlah_data")
    val jumlahData: Int? = null,

    @field:SerializedName("message")
    val message: String? = null,

    @field:SerializedName("status")
    val status: Int? = null
)

data class DataItemMarketMap(

    @field:SerializedName("id_pasar")
    val idMarket: String? = null,

    @field:SerializedName("keterangan")
    val description: String? = null,

    @field:SerializedName("nama_pasar")
    val nameMarket: String? = null,

    @field:SerializedName("versi")
    val version: String? = null,

    @field:SerializedName("id_depo")
    val idDepo: String? = null,

    @field:SerializedName("path_photo")
    val pathPhoto: String? = null,

    @field:SerializedName("komen")
    val comment: List<KomenItem>? = null,
)

data class KomenItem(

    @field:SerializedName("id_pasar")
    val idPasar: String? = null,

    @field:SerializedName("komen")
    val komen: String? = null,

    @field:SerializedName("created_at")
    val createdAt: String? = null,

    @field:SerializedName("id")
    val id: String? = null,

    @field:SerializedName("created_by")
    val createdBy: String? = null
)
