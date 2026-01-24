package com.bbeniful.data.dataSource.remote

import com.bbeniful.domian.model.Watch

interface RemoteDataSource {

    suspend fun getWatches(): List<Watch>
}