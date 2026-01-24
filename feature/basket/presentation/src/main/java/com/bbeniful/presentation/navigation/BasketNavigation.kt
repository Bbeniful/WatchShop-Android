package com.bbeniful.presentation.navigation

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.presentation.BasketScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<Any>.openBasket() {
    entry<BasketRoute> { BasketScreen() }
}

@Serializable
data object BasketRoute