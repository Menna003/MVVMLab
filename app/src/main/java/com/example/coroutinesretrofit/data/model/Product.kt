package com.example.coroutinesretrofit.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters

@Entity(tableName = "product_database")
@TypeConverters(ProductConverters::class)
data class Product(
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String?,
    val rating: Double,
    val images: List<String>,
    val price: Double,
    val brand: String?,
    val category: String?,
    var localImagePath: String? = null,
    var isFavorite: Boolean = false
)
