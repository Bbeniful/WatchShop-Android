package com.bbeniful.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.domian.model.Watch
import com.bbeniful.presentation.WatchDetailsScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<Any>.openWatchDetails() {
    entry<WatchDetailsRoute> { route ->
        val watch = route.watch
        WatchDetailsScreen(watch = watch)
    }
}

@Serializable
data class WatchDetailsRoute(val watch: Watch)