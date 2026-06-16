package com.deliverystore.ui.cart

import androidx.lifecycle.*
import com.deliverystore.data.model.CartItem
import com.deliverystore.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(private val cartRepository: CartRepository) : ViewModel() {

    val cartItems: LiveData<List<CartItem>> = cartRepository.allCartItems.asLiveData()
    val cartTotal: LiveData<Double?> = cartRepository.cartTotal.asLiveData()

    fun updateQuantity(item: CartItem, quantity: Int) {
        viewModelScope.launch {
            cartRepository.updateQuantity(item, quantity)
        }
    }

    fun removeFromCart(item: CartItem) {
        viewModelScope.launch {
            cartRepository.removeFromCart(item)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }
}

class CartViewModelFactory(private val cartRepository: CartRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CartViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CartViewModel(cartRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
