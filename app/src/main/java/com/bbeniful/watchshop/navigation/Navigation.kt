package com.bbeniful.watchshop.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.bbeniful.presentation.navigator.Navigator

@Composable
fun Navigation(
    navigator: Navigator,
    entryBuilders: Set<@JvmSuppressWildcards EntryProviderScope<Any>.() -> Unit>,
) {

    NavDisplay(
        backStack = navigator.backStack,
        onBack = { navigator.back() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {
            entryBuilders.forEach { builder -> this.builder()}
        }
    )
}
