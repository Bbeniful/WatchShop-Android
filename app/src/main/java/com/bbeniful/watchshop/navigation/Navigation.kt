package com.bbeniful.watchshop.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.bbeniful.presentation.navigation.WatchDetailsRoute
import com.bbeniful.presentation.navigation.WatchesRoute
import com.bbeniful.presentation.navigation.openBasket
import com.bbeniful.presentation.navigation.openWatchDetails
import com.bbeniful.presentation.navigation.openWatches
import com.bbeniful.watchshop.state.AppState

@Composable
fun Navigation(appState: AppState) {

    NavDisplay(
        backStack = appState.backStack,
        onBack = { appState.back() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            openWatches(
                onWatchClicked = {
                    appState.add(WatchDetailsRoute(watch = it))
                }
            )
            openWatchDetails()
            openBasket()
        }
    )
}
