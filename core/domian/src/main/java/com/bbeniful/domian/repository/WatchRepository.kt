package com.bbeniful.domian.repository

import com.bbeniful.domian.model.Watch
import kotlinx.coroutines.flow.Flow


interface WatchRepository {

    suspend fun getWatches(): Flow<List<Watch>>

   /* suspend fun getWatch(id: Int): Watch

    suspend fun saveWatches(watches: List<Watch>)*/

}