package com.bbeniful.data.dataSource.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.bbeniful.data.model.BasketEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BasketDao {

    @Upsert
    suspend fun insertBasket(basket: BasketEntity)

    @Query("SELECT * FROM basket")
    fun getBasket(): Flow<BasketEntity?>

    @Query("SELECT * FROM basket")
    fun getBasketSnapshot(): BasketEntity?

}