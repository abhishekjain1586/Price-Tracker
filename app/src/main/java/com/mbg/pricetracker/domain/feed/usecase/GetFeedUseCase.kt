package com.mbg.pricetracker.domain.feed.usecase

import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.domain.feed.repository.FeedRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFeedUseCase @Inject constructor(
    private val feedRepository: FeedRepository
) {
    suspend operator fun invoke(): Flow<List<Stock>> {
        return feedRepository.getFeed()
    }
}