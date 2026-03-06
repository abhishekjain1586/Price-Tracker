package com.mbg.pricetracker.domain.detail.usecase

import com.mbg.pricetracker.domain.detail.repository.SymbolDetailRepository
import javax.inject.Inject

class SendSymbolFeedUseCase @Inject constructor(
    private val symbolDetailRepository: SymbolDetailRepository
) {
    suspend operator fun invoke(symbol: String) {
        symbolDetailRepository.sendSymbolFeed(symbol = symbol)
    }
}