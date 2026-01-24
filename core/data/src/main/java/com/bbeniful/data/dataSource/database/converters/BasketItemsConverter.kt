package com.bbeniful.data.dataSource.database.converters

import androidx.room.TypeConverter
import com.bbeniful.domian.model.Watch
import kotlinx.serialization.json.Json

class BasketItemsConverter {
    @TypeConverter
    fun fromWatchList(watches: List<Watch>): String {
        return Json.encodeToString(watches)
    }

    @TypeConverter
    fun toWatchList(watchesJson: String): List<Watch> {
        return Json.decodeFromString<List<Watch>>(watchesJson)
    }
}