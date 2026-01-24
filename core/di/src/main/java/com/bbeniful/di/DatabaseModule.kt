package com.bbeniful.di

import android.content.Context
import androidx.room.Room
import com.bbeniful.data.dataSource.database.BasketDatabase
import com.bbeniful.data.dataSource.database.dao.BasketDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BasketDao {
        return Room.databaseBuilder(
            context = context,
            klass = BasketDatabase::class.java,
            name = "basket_database"
        ).build().basketDao()

    }
}