package com.example.coroutinesretrofit.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import com.example.coroutinesretrofit.data.model.Product

@Dao
interface ProductsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)

    @Query("SELECT * FROM product_database")
    suspend fun getAllFavorites(): List<Product>

    @Query("SELECT id FROM product_database")
    suspend fun getFavoriteIds(): List<Int>
}




