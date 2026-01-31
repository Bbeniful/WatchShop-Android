package com.bbeniful.presentation.navigation

import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.nav.WatchDetailsRoute
import com.bbeniful.nav.WatchesRoute
import com.bbeniful.presentation.WatchesScreen

fun EntryProviderScope<Any>.openWatches(backstack: SnapshotStateList<Any>) {
    entry<WatchesRoute> {
        WatchesScreen(
            onWatchClicked = { watch ->
                backstack.add(WatchDetailsRoute(watch))
            }
        )
    }
}