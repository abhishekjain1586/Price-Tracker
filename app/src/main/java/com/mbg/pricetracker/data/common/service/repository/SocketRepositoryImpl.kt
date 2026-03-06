package com.mbg.pricetracker.data.common.service.repository

import com.mbg.pricetracker.data.common.service.WebSocketService
import com.mbg.pricetracker.domain.common.repository.SocketRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SocketRepositoryImpl @Inject constructor(
    private val webSocketService: WebSocketService,
    private val ioDispatcher: CoroutineDispatcher,
) : SocketRepository {

    override suspend fun connect() {
        webSocketService.connect()
    }

    override suspend fun disconnect() {
        withContext(ioDispatcher) {
            webSocketService.disconnect()
        }
    }
}