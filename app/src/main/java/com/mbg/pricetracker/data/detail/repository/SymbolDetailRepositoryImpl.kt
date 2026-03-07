package com.mbg.pricetracker.data.detail.repository

import com.mbg.pricetracker.data.common.service.WebSocketService
import com.mbg.pricetracker.domain.detail.repository.SymbolDetailRepository
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.util.decodeFromJsonString
import com.mbg.pricetracker.util.encodeToJsonString
import com.mbg.pricetracker.util.randomPrice
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class SymbolDetailRepositoryImpl @Inject constructor(
    private val webSocketService: WebSocketService,
    private val ioDispatcher: CoroutineDispatcher
) : SymbolDetailRepository {

    override suspend fun sendSymbolFeed(symbol: String) {
        val request = encodeToJsonString(
            data = Stock(
                symbol = symbol,
                price = randomPrice()
            )
        )
        webSocketService.sendMessage(msg = request)
    }

    override suspend fun getSymbolFeed(): Flow<Stock?> {
        return callbackFlow {
            webSocketService.setListener(resultListener = object : WebSocketService.OnResultListener {
                override fun onResult(text: String?) {
                    val stock = text?.let { jsonStr ->
                        decodeFromJsonString<Stock>(jsonStr = jsonStr)
                    }
                    trySend(stock)
                }

                override fun onFailure(throwable: Throwable) {
                    throw Exception(throwable.message)
                }
            })

            awaitClose {
                webSocketService.unregisterListener()
            }

        }.flowOn(ioDispatcher)
    }
}