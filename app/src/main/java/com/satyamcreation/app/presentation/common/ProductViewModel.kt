package com.satyamcreation.app.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.satyamcreation.app.data.model.Banner
import com.satyamcreation.app.data.model.Category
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

    private val _bannersState = MutableStateFlow<Resource<List<Banner>>>(Resource.Loading())
    val bannersState: StateFlow<Resource<List<Banner>>> = _bannersState.asStateFlow()

    private val _categoriesState = MutableStateFlow<Resource<List<Category>>>(Resource.Loading())
    val categoriesState: StateFlow<Resource<List<Category>>> = _categoriesState.asStateFlow()
    private val _categoryProductsState = MutableStateFlow<Resource<List<Product>>>(Resource.Loading())
    val categoryProductsState: StateFlow<Resource<List<Product>>> = _categoryProductsState.asStateFlow()

    private var productDetailJob: Job? = null
    private var categoriesJob: Job? = null

    init {
        fetchAllBanners()
        fetchAllCategories()
        fetchAllProducts()
    }

    private fun fetchAllBanners() {
        viewModelScope.launch {
            delay(10000)
            productRepository.getBanners().collect { _bannersState.value = it }
        }
    }

    fun fetchAllCategories() {
        categoriesJob?.cancel()
        viewModelScope.launch {
            _categoriesState.value = Resource.Loading()
            delay(10000)
            productRepository.getCategories().collect { _categoriesState.value = it }
        }
    }

    fun fetchAllProducts() {
        viewModelScope.launch {
            delay(10000)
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

    fun fetchProductsByCategory(categoryId: String) {
        viewModelScope.launch {
            productRepository.getProductsByCategory(categoryId).collect { result ->
                _categoryProductsState.value = result
            }
        }
    }
}