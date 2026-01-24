package com.bbeniful.data.dataSource.local

import com.bbeniful.data.model.BasketEntity
import com.bbeniful.domian.model.Basket

interface LocalDataSource {

    suspend fun getBasket(): BasketEntity

    suspend fun saveBasket(basket: BasketEntity)
}