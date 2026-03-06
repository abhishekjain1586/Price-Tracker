package com.mbg.pricetracker.domain.feed.model

import kotlinx.serialization.Serializable

@Serializable
data class Stock(
    val symbol: String,
    val price: Double,
    val diffPrice: Double? = null
)
