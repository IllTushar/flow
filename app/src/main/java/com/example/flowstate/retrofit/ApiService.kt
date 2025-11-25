package com.example.flowstate.retrofit

import com.example.flowstate.model.ProductDataItem
import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getAllProducts(): List<ProductDataItem>

}