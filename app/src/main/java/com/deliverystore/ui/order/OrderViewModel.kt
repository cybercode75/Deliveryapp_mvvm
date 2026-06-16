package com.deliverystore.ui.order

import androidx.lifecycle.*
import com.deliverystore.data.api.RetrofitClient
import com.deliverystore.data.model.*
import com.deliverystore.data.repository.CartRepository
import com.deliverystore.data.repository.OrderRepository
import com.deliverystore.utils.Resource
import kotlinx.coroutines.launch

class OrderViewModel(private val cartRepository: CartRepository) : ViewModel() {

    private val orderRepository = OrderRepository(RetrofitClient.apiService)

    val cartItems: LiveData<List<CartItem>> = cartRepository.allCartItems.asLiveData()
    val cartTotal: LiveData<Double?> = cartRepository.cartTotal.asLiveData()

    private val _orders = MutableLiveData<Resource<List<Order>>>()
    val orders: LiveData<Resource<List<Order>>> = _orders

    private val _orderResult = MutableLiveData<Resource<Order>>()
    val orderResult: LiveData<Resource<Order>> = _orderResult

    fun loadOrders() {
        viewModelScope.launch {
            _orders.value = Resource.Loading()
            _orders.value = orderRepository.getOrders()
        }
    }

    fun placeOrder(customerName: String, customerAddress: String, customerPhone: String) {
        val items = cartItems.value ?: emptyList()
        if (items.isEmpty()) return

        viewModelScope.launch {
            _orderResult.value = Resource.Loading()
            val request = CreateOrderRequest(
                customerName = customerName,
                customerAddress = customerAddress,
                customerPhone = customerPhone,
                items = items.map { CreateOrderItemRequest(it.productId, it.quantity) }
            )
            _orderResult.value = orderRepository.createOrder(request)
        }
    }

    fun cancelOrder(id: Int) {
        viewModelScope.launch {
            orderRepository.cancelOrder(id)
            loadOrders()
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart()
        }
    }
}

class OrderViewModelFactory(private val cartRepository: CartRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OrderViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return OrderViewModel(cartRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
