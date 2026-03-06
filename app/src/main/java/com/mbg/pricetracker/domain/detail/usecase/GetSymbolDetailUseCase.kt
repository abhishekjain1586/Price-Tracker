package com.mbg.pricetracker.domain.detail.usecase

import com.mbg.pricetracker.domain.detail.repository.SymbolDetailRepository
import com.mbg.pricetracker.domain.feed.model.Stock
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSymbolDetailUseCase @Inject constructor(
    private val symbolDetailRepository: SymbolDetailRepository
) {
    suspend operator fun invoke(): Flow<Stock?> {
        return symbolDetailRepository.getSymbolFeed()
    }
}