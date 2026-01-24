package com.bbeniful.data.dataSource.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.bbeniful.data.dataSource.database.converters.BasketItemsConverter
import com.bbeniful.data.dataSource.database.dao.BasketDao
import com.bbeniful.data.model.BasketEntity


@Database(entities = [BasketEntity::class], version = 1, exportSchema = false)
@TypeConverters(BasketItemsConverter::class)
abstract class BasketDatabase : RoomDatabase() {

    abstract fun basketDao(): BasketDao

}