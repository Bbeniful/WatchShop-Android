package com.bbeniful.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bbeniful.domain.usecase.GetBasketUseCase
import com.bbeniful.domain.usecase.RemoveItemFromBasketUseCase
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
        viewModelScope.launch(Dispatchers.IO) {
            getBasketUseCase().collect { basket ->
                uiState.update {
                    BasketUIState.Success(
                        basket = basket,
                        totalPrice = basket?.calculateTotalPrice ?: 0.0
                    )
                }
            }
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