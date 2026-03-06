package com.mbg.pricetracker.domain.common.usecase

import com.mbg.pricetracker.domain.common.repository.SocketRepository
import javax.inject.Inject

class DisconnectUseCase @Inject constructor(
    private val socketRepository: SocketRepository
) {
    suspend operator fun invoke() {
        socketRepository.disconnect()
    }
}