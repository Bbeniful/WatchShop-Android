package com.bbeniful.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.usecase.GetWatchesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class WatchesViewModel @Inject constructor(
    private val getWatchesUseCase: GetWatchesUseCase
) : ViewModel() {

    val uiState: StateFlow<WatchesUIState>
        field = MutableStateFlow<WatchesUIState>(WatchesUIState.Loading)

    init {
        loadWatches()
    }

    private fun loadWatches() {
        viewModelScope.launch {
            getWatchesUseCase().collect { watches ->
                updateWatches(watches)
            }
        }
    }


    fun updateWatches(list: List<Watch>) {
        uiState.update {
            WatchesUIState.Success(list)
        }
    }
}