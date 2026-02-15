package com.example.coroutinesretrofit.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.coroutinesretrofit.data.model.Product
import com.example.coroutinesretrofit.data.model.ProductConverters

@Database(entities = [Product::class], version = 6)
@TypeConverters(ProductConverters::class)
abstract class ProductDB : RoomDatabase() {
    abstract fun getProductDao(): ProductsDao
    companion object{
        @Volatile
        private var INSTANCE: ProductDB? = null
        fun getInstance (ctx: Context): ProductDB {
    return INSTANCE ?: synchronized(this) {
        val instance = Room.databaseBuilder(
            ctx.applicationContext,
            ProductDB::class.java,
            "product_database"
        )
            .fallbackToDestructiveMigration()
            .build()
        INSTANCE = instance
        instance }
        }
    }
}
