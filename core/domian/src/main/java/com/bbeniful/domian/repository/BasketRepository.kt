package com.bbeniful.domian.repository

import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch
import kotlinx.coroutines.flow.Flow

interface BasketRepository {

    val basketItems: Flow<List<Watch>>

    suspend fun add(watch: Watch)

    suspend fun remove(watch: Watch)

    suspend fun saveBasket(basket: Basket)

}