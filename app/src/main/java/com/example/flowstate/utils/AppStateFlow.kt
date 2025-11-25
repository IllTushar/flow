package com.example.flowstate.utils

import com.example.flowstate.model.ProductDataItem

sealed class AppStateFlow {
    object isLoading : AppStateFlow()
    class error(val msg: Throwable) : AppStateFlow()
    class success(val data: List<ProductDataItem>) : AppStateFlow()
    object emptyState : AppStateFlow()
}