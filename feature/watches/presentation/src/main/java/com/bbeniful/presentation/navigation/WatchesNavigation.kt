package com.bbeniful.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.domian.model.Watch
import com.bbeniful.presentation.WatchesScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<Any>.openWatches(onWatchClicked: (Watch) -> Unit = {}) {
    entry<WatchesRoute> {
        WatchesScreen(
            onWatchClicked = onWatchClicked
        )
    }
}

@Serializable
data object WatchesRoute