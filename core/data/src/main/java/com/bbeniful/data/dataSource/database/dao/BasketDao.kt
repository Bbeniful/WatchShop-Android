package com.bbeniful.data.dataSource.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.bbeniful.data.model.BasketEntity

@Dao
interface BasketDao {

    @Upsert
    suspend fun insertBasket(basket: BasketEntity)

    @Query("SELECT * FROM basket")
    suspend fun getBasket(): BasketEntity

}