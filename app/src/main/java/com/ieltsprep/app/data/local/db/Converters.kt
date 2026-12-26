package com.ieltsprep.app.data.local.db

import androidx.room.TypeConverter
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

/** Stores small lists as JSON text inside one column. */
class Converters {
    private val stringList = ListSerializer(String.serializer())
    private val longList = ListSerializer(Long.serializer())
    private val intList = ListSerializer(Int.serializer())

    @TypeConverter fun fromStringList(value: List<String>): String = Json.encodeToString(stringList, value)
    @TypeConverter fun toStringList(value: String): List<String> = Json.decodeFromString(stringList, value)

    @TypeConverter fun fromLongList(value: List<Long>): String = Json.encodeToString(longList, value)
    @TypeConverter fun toLongList(value: String): List<Long> = Json.decodeFromString(longList, value)

    @TypeConverter fun fromIntList(value: List<Int>): String = Json.encodeToString(intList, value)
    @TypeConverter fun toIntList(value: String): List<Int> = Json.decodeFromString(intList, value)
}
