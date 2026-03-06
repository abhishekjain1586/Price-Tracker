package com.mbg.pricetracker.domain.common.repository

interface SocketRepository {
    suspend fun connect()
    suspend fun disconnect()
}