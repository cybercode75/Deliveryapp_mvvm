package com.deliverystore.ui.home

import androidx.lifecycle.*
import com.deliverystore.data.api.RetrofitClient
import com.deliverystore.data.model.Product
import com.deliverystore.data.repository.CartRepository
import com.deliverystore.data.repository.ProductRepository
import com.deliverystore.utils.Resource
import kotlinx.coroutines.launch

class HomeViewModel(private val cartRepository: CartRepository) : ViewModel() {

    private val productRepository = ProductRepository(RetrofitClient.apiService)

    private val _products = MutableLiveData<Resource<List<Product>>>()
    val products: LiveData<Resource<List<Product>>> = _products

    private val _categories = MutableLiveData<List<String>>()
    val categories: LiveData<List<String>> = _categories

    val cartItemCount = cartRepository.cartItemCount.asLiveData()

    private var selectedCategory: String? = null
    private var searchQuery: String? = null

    init {
        loadProducts()
        loadCategories()
    }

    fun loadProducts(category: String? = selectedCategory, search: String? = searchQuery) {
        selectedCategory = category
        searchQuery = search
        viewModelScope.launch {
            _products.value = Resource.Loading()
            _products.value = productRepository.getProducts(category, search)
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            val result = productRepository.getCategories()
            if (result is Resource.Success) {
                _categories.value = result.data
            }
        }
    }

    fun filterByCategory(category: String?) {
        loadProducts(category = category)
    }

    fun search(query: String) {
        loadProducts(search = query.ifBlank { null })
    }
}

class HomeViewModelFactory(private val cartRepository: CartRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(cartRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
