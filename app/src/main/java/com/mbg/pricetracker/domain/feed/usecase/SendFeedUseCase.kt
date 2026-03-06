package com.mbg.pricetracker.domain.feed.usecase

import com.mbg.pricetracker.domain.feed.repository.FeedRepository
import javax.inject.Inject

class SendFeedUseCase @Inject constructor(
    private val feedRepository: FeedRepository
) {
    suspend operator fun invoke() {
        feedRepository.sendFeed()
    }
}