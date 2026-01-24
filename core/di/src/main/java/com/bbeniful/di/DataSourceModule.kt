package com.bbeniful.di

import com.bbeniful.data.dataSource.local.LocalBasketDataSource
import com.bbeniful.data.dataSource.local.LocalDataSource
import com.bbeniful.data.dataSource.remote.RemoteDataSource
import com.bbeniful.data.dataSource.remote.RemoteWatchDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {

    @Binds
    abstract fun bindLocalDataSource(
        impl: LocalBasketDataSource
    ): LocalDataSource


    @Binds
    abstract fun bindRemoteDataSource(
        impl: RemoteWatchDataSource
    ): RemoteDataSource

}