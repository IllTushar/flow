package com.example.flowstate

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

import androidx.lifecycle.lifecycleScope
import com.example.flowstate.utils.AppStateFlow
import com.example.flowstate.view_model.ProductViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val TAG = "MainScreen"
    val viewModel: ProductViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        viewModel.getProducts()
        lifecycleScope.launchWhenStarted {
            viewModel.after_loading.collect { it ->
                when (it) {
                    is AppStateFlow.isLoading -> Log.d(TAG, "isLoading")
                    is AppStateFlow.success -> Log.d(TAG, it.data.toString())
                    is AppStateFlow.error -> Log.d(TAG, it.msg.toString())
                    AppStateFlow.emptyState -> Log.d(TAG, "Empty State")
                }
            }
        }
    }
}