package com.bbeniful.presentation

import com.bbeniful.domian.model.Watch

data class WatchDetailsUIState(
    val watch: Watch? = null,
    val itemToBasket: Watch? = null,
    val isAlreadyInBasket: Boolean = false,
    val itemAddedToBasket: Boolean = false
)

sealed interface WatchDetailsIntent {
    data class AddToBasket(val itemToBasket: Watch) : WatchDetailsIntent
}