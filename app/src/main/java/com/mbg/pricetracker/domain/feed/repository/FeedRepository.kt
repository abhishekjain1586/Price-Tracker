package com.mbg.pricetracker.domain.feed.repository

import com.mbg.pricetracker.domain.feed.model.Stock
import kotlinx.coroutines.flow.Flow

interface FeedRepository {
    suspend fun sendFeed()
    suspend fun getFeed(): Flow<List<Stock>>
}