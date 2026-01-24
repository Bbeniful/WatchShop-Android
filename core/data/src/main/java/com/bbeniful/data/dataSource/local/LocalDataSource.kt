package com.bbeniful.data.dataSource.local

import com.bbeniful.data.model.BasketEntity
import kotlinx.coroutines.flow.Flow

interface LocalDataSource {

    suspend fun getBasket(): Flow<BasketEntity?>

    suspend fun saveBasket(basket: BasketEntity)

    suspend fun getBasketSnapshot(): BasketEntity?

}