package com.bbeniful.presentation

import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch

sealed interface BasketUIState {
    data object Idle : BasketUIState
    data class Success(
        val basket: Basket? = null,
        val totalPrice: Double = 0.0
    ) : BasketUIState

    data object Error : BasketUIState

    data object EmptyList: BasketUIState

    data object Loading : BasketUIState
}

sealed interface BasketIntent {
    data class RemoveItem(val watch: Watch) : BasketIntent
    data object ProceedOrder : BasketIntent
}