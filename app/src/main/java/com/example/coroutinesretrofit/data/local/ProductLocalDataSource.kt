package com.example.coroutinesretrofit.data.local

import com.example.coroutinesretrofit.data.model.Product

class ProductsLocalDataSource(
    private val productsDao: ProductsDao
) {

    suspend fun insertProduct(product: Product) {
        productsDao.insertProduct(product)
    }

    suspend fun deleteProduct(product: Product) {
        productsDao.deleteProduct(product)
    }

    suspend fun getFavorites(): List<Product> {
        return productsDao.getAllFavorites()
    }

    suspend fun getFavoriteIds(): List<Int> {
        return productsDao.getFavoriteIds()
    }
}