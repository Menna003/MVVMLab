package com.example.coroutinesretrofit.data.network

import com.example.coroutinesretrofit.data.model.ProductsResponse
import retrofit2.http.GET

interface ProductService {

    @GET("products")
    suspend fun getAllProducts(): ProductsResponse
}