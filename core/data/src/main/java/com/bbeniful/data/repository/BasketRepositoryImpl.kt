package com.bbeniful.data.repository

import com.bbeniful.data.dataSource.local.LocalDataSource
import com.bbeniful.data.mapper.toEntity
import com.bbeniful.data.mapper.toModel
import com.bbeniful.data.model.BasketEntity
import com.bbeniful.domian.model.Basket
import com.bbeniful.domian.model.Watch
import com.bbeniful.domian.repository.BasketRepository
import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class BasketRepositoryImpl @Inject constructor(
    private val localDataSource: LocalDataSource
) : BasketRepository {

    override suspend fun getItems() =
        localDataSource.getBasket().map { it?.items ?: emptyList() }


    override suspend fun add(watch: Watch) {
        updateBasket { it + watch }
    }

    override suspend fun remove(watch: Watch) {
        updateBasket { it - watch }
    }

    override suspend fun saveBasket(basket: Basket) {
        localDataSource.saveBasket(basket.toEntity)
    }

    private suspend fun updateBasket(operation: (List<Watch>) -> List<Watch>) {
        val currentBasket = localDataSource.getBasketSnapshot() ?: BasketEntity(items = emptyList())
        val updatedItems = operation(currentBasket.items)
        localDataSource.saveBasket(currentBasket.copy(items = updatedItems))
    }

    override suspend fun getBasket(): Basket? {
        return localDataSource.getBasketSnapshot()?.toModel
    }

    override suspend fun getBasketFLow() = localDataSource.getBasket().map { it?.toModel }

}