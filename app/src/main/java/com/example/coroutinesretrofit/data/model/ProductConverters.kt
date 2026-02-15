package com.example.coroutinesretrofit.data.model

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ProductConverters {
    @TypeConverter
    fun fromImagesList(images: List<String>): String {
        return Gson().toJson(images)
    }

    @TypeConverter
    fun toImagesList(data: String?): List<String> {
        if (data.isNullOrEmpty()) return emptyList()
        val listType = object : TypeToken<List<String>>() {}.type
        return Gson().fromJson(data, listType)
    }
}

