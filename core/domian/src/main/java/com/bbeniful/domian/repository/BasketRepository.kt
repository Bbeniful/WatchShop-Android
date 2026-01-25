package com.bbeniful.domian.repository

import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch
import kotlinx.coroutines.flow.Flow

interface BasketRepository {
    suspend fun getItems(): Flow<List<Watch>>

    suspend fun getBasket(): Basket?

    suspend fun getBasketFLow(): Flow<Basket?>

    suspend fun add(watch: Watch)

    suspend fun remove(watch: Watch)

    suspend fun saveBasket(basket: Basket)

}