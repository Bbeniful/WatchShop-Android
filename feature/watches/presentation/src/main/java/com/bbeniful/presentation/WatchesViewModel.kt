package com.bbeniful.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.usecase.GetWatchIDSInBasketUseCase
import com.bbeniful.domian.usecase.GetWatchesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class WatchesViewModel @Inject constructor(
    private val getWatchesUseCase: GetWatchesUseCase,
    private val getWatchIDSInBasketUseCase: GetWatchIDSInBasketUseCase
) : ViewModel() {

    val uiState: StateFlow<WatchesUIState>
        field = MutableStateFlow<WatchesUIState>(WatchesUIState.Loading)

    init {
        loadWatches()
    }

    private fun loadWatches() {
        viewModelScope.launch {
            getWatchesUseCase().collect { watches ->
                updateWatches(list = watches)
            }
        }
    }

    fun updateWatches(list: List<Watch>) {
        setIsItemInBasket(list)
    }

    fun setIsItemInBasket(data: List<Watch>) {
        viewModelScope.launch(Dispatchers.IO) {
            getWatchIDSInBasketUseCase().collect { ids ->
                val list = data.map {
                    WatchUIItem(it, ids?.contains(it.id) == true )
                }
                uiState.update {
                    WatchesUIState.Success(list)
                }
            }
        }
    }
}