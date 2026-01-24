package com.bbeniful.data.dataSource.remote

import com.bbeniful.domian.model.Watch
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import jakarta.inject.Inject
import javax.inject.Singleton

private const val android_BASE_URL = "http://10.0.2.2:8080" // demo API

@Singleton
class RemoteWatchDataSource @Inject constructor(
    private val httpClient: HttpClient
) : RemoteDataSource {

    override suspend fun getWatches() = httpClient.get("$android_BASE_URL/watches").body<List<Watch>>()

}