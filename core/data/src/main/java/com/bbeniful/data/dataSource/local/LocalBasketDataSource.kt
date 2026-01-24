package com.bbeniful.data.dataSource.local

import com.bbeniful.data.dataSource.database.dao.BasketDao
import com.bbeniful.data.model.BasketEntity
import jakarta.inject.Inject
import jakarta.inject.Singleton

@Singleton
class LocalBasketDataSource @Inject constructor(
    private val basketDao: BasketDao
): LocalDataSource {

    override suspend fun saveBasket(basket: BasketEntity) {
        basketDao.insertBasket(basket)
    }

    override suspend fun getBasket() = basketDao.getBasket()

    override suspend fun getBasketSnapshot() = basketDao.getBasketSnapshot()
}