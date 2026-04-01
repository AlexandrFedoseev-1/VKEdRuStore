package com.example.vkedrustore.data.db

import androidx.room.TypeConverter
import kotlinx.serialization.json.Json

class Converter {
    private val json = Json { ignoreUnknownKeys = true}

    @TypeConverter
    fun fromListString(list: List<String>): String = json.encodeToString(list)

    @TypeConverter
    fun toListString(data: String): List<String> = json.decodeFromString(data)

}