package com.deliverystore.ui.detail

import androidx.lifecycle.*
import com.deliverystore.data.api.RetrofitClient
import com.deliverystore.data.model.Product
import com.deliverystore.data.repository.CartRepository
import com.deliverystore.data.repository.ProductRepository
import com.deliverystore.utils.Resource
import kotlinx.coroutines.launch

class ProductDetailViewModel(private val cartRepository: CartRepository) : ViewModel() {

    private val productRepository = ProductRepository(RetrofitClient.apiService)

    private val _product = MutableLiveData<Resource<Product>>()
    val product: LiveData<Resource<Product>> = _product

    fun loadProduct(id: Int) {
        viewModelScope.launch {
            _product.value = Resource.Loading()
            _product.value = productRepository.getProductById(id)
        }
    }
}

class ProductDetailViewModelFactory(private val cartRepository: CartRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductDetailViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductDetailViewModel(cartRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
