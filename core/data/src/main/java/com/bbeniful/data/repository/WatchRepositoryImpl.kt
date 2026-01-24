package com.bbeniful.data.repository

import com.bbeniful.data.dataSource.remote.RemoteDataSource
import com.bbeniful.domian.repository.WatchRepository
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.flow

@Singleton
class WatchRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
) : WatchRepository {

    override suspend fun getWatches() = flow {
        emit(remoteDataSource.getWatches())
    }

}