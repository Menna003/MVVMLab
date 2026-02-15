package com.example.coroutinesretrofit.data.remote

import com.example.coroutinesretrofit.data.model.ProductsResponse
import com.example.coroutinesretrofit.data.network.ProductService
import com.example.coroutinesretrofit.data.network.RetrofitHelper

class ProductRemoteDataSource {

    private val productService: ProductService =
        RetrofitHelper.retrofitService

    suspend fun getProducts(): ProductsResponse {
        return productService.getAllProducts()
    }
}
