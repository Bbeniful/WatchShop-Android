package com.bbeniful.presentation

import com.bbeniful.domian.model.Watch

sealed interface WatchesUIState {
    data object Loading: WatchesUIState
    data class Success(val watches: List<WatchUIItem>): WatchesUIState
    data object Error: WatchesUIState
}


data class WatchUIItem(
    val watch: Watch,
    val isInBasket: Boolean
)


val List<Watch>.toListItem: List<WatchUIItem>
    get() = this.map { WatchUIItem(watch = it, isInBasket = false) }