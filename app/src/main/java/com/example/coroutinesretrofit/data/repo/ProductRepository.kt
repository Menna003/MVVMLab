package com.example.coroutinesretrofit.data.repo

import com.example.coroutinesretrofit.data.local.ProductsLocalDataSource
import com.example.coroutinesretrofit.data.model.Product
import com.example.coroutinesretrofit.data.remote.ProductRemoteDataSource

class ProductRepository(
    private val remote: ProductRemoteDataSource,
    private val local: ProductsLocalDataSource,
) {

    suspend fun getProductsFromApi(): List<Product> {
        return remote.getProducts().products
    }

    suspend fun addToFavorites(product: Product) {
        local.insertProduct(product)
    }

    suspend fun removeFromFavorites(product: Product) {
        local.deleteProduct(product)
    }

    suspend fun getFavorites(): List<Product> {
        return local.getFavorites()
    }

    suspend fun getFavoriteIds(): List<Int> {
        return local.getFavoriteIds()
    }
}