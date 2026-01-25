package com.bbeniful.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.domian.model.Watch
import com.bbeniful.presentation.BasketScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<Any>.openBasket(onWatchClicked: (Watch) -> Unit) {
    entry<BasketRoute> { BasketScreen(
        onWatchClicked = onWatchClicked
    ) }
}

@Serializable
data object BasketRoute