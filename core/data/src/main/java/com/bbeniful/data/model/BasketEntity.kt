package com.bbeniful.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.bbeniful.domian.model.Watch

@Entity(tableName = "basket")
data class BasketEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val items: List<Watch> = emptyList(),
    val totalPrice: Double = 0.0,
)