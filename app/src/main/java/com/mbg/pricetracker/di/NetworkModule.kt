package com.mbg.pricetracker.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {

    @Singleton
    @Provides
    fun providesOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(0, TimeUnit.MILLISECONDS) // important
            .pingInterval(30, TimeUnit.SECONDS)    // heartbeat
            .retryOnConnectionFailure(true)
            .build()
    }

    @Singleton
    @Provides
    fun providesCoroutineIODispatcher(): CoroutineDispatcher {
        return Dispatchers.IO
    }
}