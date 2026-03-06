package com.mbg.pricetracker.di

import com.mbg.pricetracker.data.common.service.repository.SocketRepositoryImpl
import com.mbg.pricetracker.data.detail.repository.SymbolDetailRepositoryImpl
import com.mbg.pricetracker.data.feed.repository.FeedRepositoryImpl
import com.mbg.pricetracker.domain.common.repository.SocketRepository
import com.mbg.pricetracker.domain.detail.repository.SymbolDetailRepository
import com.mbg.pricetracker.domain.feed.repository.FeedRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindsFeedRepository(
        feedRepositoryImpl: FeedRepositoryImpl
    ): FeedRepository

    @Singleton
    @Binds
    abstract fun bindsSymbolDetailRepository(
        symbolDetailRepositoryImpl: SymbolDetailRepositoryImpl
    ): SymbolDetailRepository

    @Singleton
    @Binds
    abstract fun bindsCloseFeedRepository(
        socketRepositoryImpl: SocketRepositoryImpl
    ): SocketRepository
}