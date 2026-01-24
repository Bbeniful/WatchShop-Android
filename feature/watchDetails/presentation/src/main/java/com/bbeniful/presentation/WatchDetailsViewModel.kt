package com.bbeniful.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bbeniful.domain.usecase.AddItemToBasketUseCase
import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.usecase.GetWatchIDSInBasketUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = WatchDetailsViewModel.Factory::class)
class WatchDetailsViewModel @AssistedInject constructor(
    @Assisted val watch: Watch,
    private val getWatchIDSInBasketUseCase: GetWatchIDSInBasketUseCase,
    private val addItemToBasketUseCase: AddItemToBasketUseCase
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(watch: Watch): WatchDetailsViewModel
    }

    val uiState: StateFlow<WatchDetailsUIState>
        field = MutableStateFlow(WatchDetailsUIState())

    init {
        updateWatch(watch = watch)
        validateCurrentWatch(watch.id)
    }

    fun setIntent(intent: WatchDetailsIntent) {
        when (intent) {
            is WatchDetailsIntent.AddToBasket -> {
                addItemToBasket(intent.itemToBasket)
            }
        }
    }

    private fun updateWatch(watch: Watch) {
        uiState.update {
            it.copy(watch = watch)
        }
    }

    private fun validateCurrentWatch(id: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            updateItemInBasket(getWatchIDSInBasketUseCase()?.contains(id) ?: false)
        }
    }

    private fun addItemToBasket(watch: Watch) {
        viewModelScope.launch(Dispatchers.IO) {
            addItemToBasketUseCase(watch)
            updateItemAddedToBasket(isAdded = true)
        }
    }

    private fun updateItemInBasket(isAdded: Boolean) {
        uiState.update {
            it.copy(isAlreadyInBasket = isAdded)
        }
    }

    private fun updateItemAddedToBasket(isAdded: Boolean) {
        uiState.update {
            it.copy(itemAddedToBasket = isAdded)
        }
    }
}