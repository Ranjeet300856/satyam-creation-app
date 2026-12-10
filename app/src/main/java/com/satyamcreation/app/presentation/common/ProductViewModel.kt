package com.satyamcreation.app.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.satyamcreation.app.data.model.Product
import com.satyamcreation.app.data.repository.ProductRepository
import com.satyamcreation.app.util.Resource
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(
    private val productRepository: ProductRepository = ProductRepository()
) : ViewModel() {
    private val _productsState = MutableStateFlow<Resource<List<Product>>>(Resource.Loading())
    val productsState: StateFlow<Resource<List<Product>>> = _productsState.asStateFlow()

    private val _productDetailState = MutableStateFlow<Resource<Product>>(Resource.Loading())
    val productDetailState: StateFlow<Resource<Product>> = _productDetailState.asStateFlow()

    private var productDetailJob: Job? = null

    init {
        fetchAllProducts()
    }

    fun fetchAllProducts() {
        viewModelScope.launch {
            productRepository.getAllProducts().collect { resource ->
                _productsState.value = resource
            }
        }
    }

    fun fetchProductById(productId: String) {
        productDetailJob?.cancel()
        productDetailJob = viewModelScope.launch {
            productRepository.getProductById(productId).collect { resource ->
                _productDetailState.value = resource
            }
        }
    }
}