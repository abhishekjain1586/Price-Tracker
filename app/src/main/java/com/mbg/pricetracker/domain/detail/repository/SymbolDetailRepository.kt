package com.mbg.pricetracker.domain.detail.repository

import com.mbg.pricetracker.domain.feed.model.Stock
import kotlinx.coroutines.flow.Flow

interface SymbolDetailRepository {
    suspend fun sendSymbolFeed(symbol: String)
    suspend fun getSymbolFeed(): Flow<Stock?>
}