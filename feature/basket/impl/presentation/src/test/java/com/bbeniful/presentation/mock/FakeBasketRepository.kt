package com.bbeniful.presentation.mock

import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.repository.BasketRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeBasketRepository(
    initialBasket: Basket? = null
) : BasketRepository {

    private val basketState = MutableStateFlow(initialBasket)

    override suspend fun getBasketFLow(): Flow<Basket?> = basketState

    override suspend fun getBasket(): Basket? = basketState.value

    override suspend fun getItems(): Flow<List<Watch>> =
        basketState.map { it?.items ?: emptyList() }

    override suspend fun add(watch: Watch) {
        val current = basketState.value ?: Basket(id = 1, items = mutableListOf(), totalPrice = 0.0)
        val updatedItems = current.items.toMutableList().apply { add(watch) }

        basketState.value = current.copy(items = updatedItems)
    }

    override suspend fun remove(watch: Watch) {
        val current = basketState.value ?: return
        val updatedItems = current.items.filterNot { it.id == watch.id }.toMutableList()

        basketState.value = current.copy(items = updatedItems)
    }

    override suspend fun saveBasket(basket: Basket) {
        basketState.value = basket
    }
}