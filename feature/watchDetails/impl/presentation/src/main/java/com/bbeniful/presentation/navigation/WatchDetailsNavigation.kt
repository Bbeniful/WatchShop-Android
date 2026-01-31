package com.bbeniful.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.nav.WatchDetailsRoute
import com.bbeniful.presentation.WatchDetailsScreen

fun EntryProviderScope<Any>.openWatchDetails() {
    entry<WatchDetailsRoute> { route ->
        val watch = route.watch
        WatchDetailsScreen(watch = watch)
    }
}

