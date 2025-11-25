package com.example.flowstate.repository

import com.example.flowstate.model.ProductDataItem
import com.example.flowstate.retrofit.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MainRepository @Inject constructor(private val apiService: ApiService) {
    fun getProducts() = flow<List<ProductDataItem>> {
        emit(apiService.getAllProducts())
    }.flowOn(Dispatchers.IO)
}