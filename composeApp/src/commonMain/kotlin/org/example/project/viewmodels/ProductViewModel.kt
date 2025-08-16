package org.example.project.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.example.project.models.ProductsResponse
import org.example.project.network.Callback
import org.example.project.network.NetworkDataResult
import org.example.project.respository.ProductsRepository
import org.example.project.utils.isInternetAvailable
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ProductViewModel : ViewModel(), KoinComponent {
    private val repository: ProductsRepository by inject()

    fun fetProducts(
        callback: Callback<MutableList<ProductsResponse>>
    ) {
        viewModelScope.launch {

            if (!isInternetAvailable()) {
                callback.onResult(NetworkDataResult.NoInternet)
            } else {
                try {
                    val products = repository.fetchProducts()
                    callback.onResult(NetworkDataResult.Success(products))
                } catch (e: Exception) {
                    callback.onResult(NetworkDataResult.ExceptionHandler(e))
                }
            }

        }
    }
}