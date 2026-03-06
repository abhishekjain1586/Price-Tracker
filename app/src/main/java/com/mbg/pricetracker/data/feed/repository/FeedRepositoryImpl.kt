package com.mbg.pricetracker.data.feed.repository

import com.mbg.pricetracker.data.common.service.WebSocketService
import com.mbg.pricetracker.domain.feed.model.Stock
import com.mbg.pricetracker.domain.feed.repository.FeedRepository
import com.mbg.pricetracker.util.decodeFromJsonString
import com.mbg.pricetracker.util.encodeToJsonString
import com.mbg.pricetracker.util.randomPrice
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class FeedRepositoryImpl @Inject constructor(
    private val webSocketService: WebSocketService,
    private val ioDispatcher: CoroutineDispatcher
) : FeedRepository {

    val symbols = listOf(
        "AAPL","GOOG","TSLA","AMZN","MSFT",
        "NVDA","META","NFLX","AMD","INTC",
        "BABA","ORCL","IBM","UBER","LYFT",
        "SHOP","SQ","PYPL","CRM","ADBE",
        "SNAP","TWTR","SONY","SPOT","ZOOM"
    )

    override suspend fun sendFeed() {
        val request = encodeToJsonString(data = getPriceForSymbols())
        webSocketService.sendMessage(msg = request)
    }

    private fun getPriceForSymbols(): List<Stock> {
        return symbols.map {
            Stock(
                symbol = it,
                price = randomPrice()
            )
        }
    }

    override suspend fun getFeed(): Flow<List<Stock>> {
        return callbackFlow {
            webSocketService.setListener(resultListener = object : WebSocketService.OnResultListener {
                override fun onResult(text: String?) {
                    val stocks = text?.let { jsonStr ->
                        decodeFromJsonString<List<Stock>>(jsonStr = jsonStr)
                    }.orEmpty()
                    trySend(stocks)
                }

                override fun onFailure(throwable: Throwable) {
                    throw Exception(throwable.message)
                }
            })

            awaitClose { /*webSocketService.close()*/ }

        }.flowOn(ioDispatcher)

        /*val value = suspendCancellableCoroutine {
            webSocketService.open(listener = object : WebSocketService.OnResultListener {
                override fun onResult(text: String?) {
                    it.resume(value = text)
                }

                override fun onFailure(throwable: Throwable) {
                    it.resumeWithException(throwable)
                }
            })
        }

        return flow { emit(value) }*/
    }
}