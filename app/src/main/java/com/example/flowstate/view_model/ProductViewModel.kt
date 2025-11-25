package com.example.flowstate.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flowstate.repository.MainRepository
import com.example.flowstate.utils.AppStateFlow
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(private val mainRepository: MainRepository) :
    ViewModel() {
    val pre_loading: MutableStateFlow<AppStateFlow> = MutableStateFlow(AppStateFlow.emptyState)
    val after_loading: StateFlow<AppStateFlow> = pre_loading


    fun getProducts() = viewModelScope.launch {
        pre_loading.value = AppStateFlow.isLoading
        mainRepository.getProducts().catch { e ->
            pre_loading.value = AppStateFlow.error(e)
        }.collect { data ->
            pre_loading.value = AppStateFlow.success(data)
        }
    }

}