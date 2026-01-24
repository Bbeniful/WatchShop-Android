package com.bbeniful.data.dataSource.remote

import com.bbeniful.domian.model.Watch
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import jakarta.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteWatchDataSource @Inject constructor(
    private val httpClient: HttpClient
) : RemoteDataSource {

    override suspend fun getWatches() = httpClient.get("").body<List<Watch>>()

}