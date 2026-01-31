package com.bbeniful.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bbeniful.domain.usecase.GetBasketUseCase
import com.bbeniful.domain.usecase.RemoveItemFromBasketUseCase
import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.model.calculateTotalPrice
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class BasketViewModel @Inject constructor(
    private val getBasketUseCase: GetBasketUseCase,
    private val removeItemFromBasketUseCase: RemoveItemFromBasketUseCase
) : ViewModel() {

    val uiState: StateFlow<BasketUIState>
        field = MutableStateFlow<BasketUIState>(BasketUIState.Idle)

    init {
        loadBasket()
    }

    fun setIntent(intent: BasketIntent) {
        when (intent) {
            is BasketIntent.RemoveItem -> {
                removeItemFromBasket(intent.watch)
            }

            is BasketIntent.ProceedOrder -> {
                proceedOrder()
            }
        }
    }

    private fun loadBasket() {
        updateState { BasketUIState.Loading }
        viewModelScope.launch(Dispatchers.IO) {
            getBasketUseCase().collect { basket ->
                val state = basket?.stateFromBasket ?: return@collect
                updateState { state }
            }
        }
    }

    private fun updateState(onUpdate: () -> BasketUIState) {
        uiState.update {
            onUpdate()
        }
    }


    private fun proceedOrder() {
    }

    private fun removeItemFromBasket(watch: Watch) {
        viewModelScope.launch(Dispatchers.IO) {
            removeItemFromBasketUseCase(watch = watch)
        }
    }
}

private val Basket?.stateFromBasket: BasketUIState
    get() = if (this?.items?.isEmpty() != true) {
        BasketUIState.Success(
            basket = this,
            totalPrice = this?.calculateTotalPrice ?: 0.0
        )
    } else {
        BasketUIState.EmptyList
    }
