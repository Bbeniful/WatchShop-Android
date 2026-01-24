package com.bbeniful.presentation

import com.bbeniful.domian.model.Watch

sealed interface WatchesUIState {
    data object Loading: WatchesUIState
    data class Success(val watches: List<Watch>): WatchesUIState
    data object Error: WatchesUIState
}