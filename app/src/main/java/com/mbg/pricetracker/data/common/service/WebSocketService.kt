package com.mbg.pricetracker.data.common.service

import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WebSocketService @Inject constructor(
    private val okHttpClient: OkHttpClient
) : WebSocketListener() {

    private var webSocket: WebSocket? = null
    private var resultListener: OnResultListener? = null

    interface OnResultListener {
        fun onResult(text: String?)
        fun onFailure(throwable: Throwable)
    }

    fun connect() {
        webSocket = okHttpClient.newWebSocket(
            request = Request.Builder()
                .url("wss://ws.postman-echo.com/raw")
                .build(),
            listener = this
        )
    }

    fun setListener(resultListener: OnResultListener) {
        this.resultListener = resultListener
    }

    fun unregisterListener() {
        this.resultListener = null
    }

    fun sendMessage(msg: String) {
        webSocket?.send(text = msg)
    }

    fun disconnect() {
        webSocket?.close(1000, "Normal Closure")
        webSocket = null
        unregisterListener()
    }

    override fun onOpen(webSocket: WebSocket, response: Response) {
        super.onOpen(webSocket, response)
    }

    override fun onMessage(webSocket: WebSocket, text: String) {
        resultListener?.onResult(text = text)
    }

    override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
        super.onClosed(webSocket, code, reason)
    }

    override fun onFailure(
        webSocket: WebSocket,
        t: Throwable,
        response: Response?
    ) {
        resultListener?.onFailure(throwable = t)
    }
}