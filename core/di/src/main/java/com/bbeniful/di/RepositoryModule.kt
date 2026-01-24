package com.bbeniful.di

import com.bbeniful.data.repository.BasketRepositoryImpl
import com.bbeniful.data.repository.WatchRepositoryImpl
import com.bbeniful.domian.repository.BasketRepository
import com.bbeniful.domian.repository.WatchRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindWatchRepository(impl: WatchRepositoryImpl): WatchRepository

    @Binds
    abstract fun bindBasketRepository(impl: BasketRepositoryImpl): BasketRepository

}