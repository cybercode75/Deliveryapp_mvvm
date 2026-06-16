package com.deliverystore.data.repository

import com.deliverystore.data.api.ApiService
import com.deliverystore.data.model.CreateOrderRequest
import com.deliverystore.data.model.Order
import com.deliverystore.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class OrderRepository(private val apiService: ApiService) {

    suspend fun createOrder(request: CreateOrderRequest): Resource<Order> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.createOrder(request)
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.data != null) {
                    Resource.Success(body.data)
                } else {
                    Resource.Error(body?.message ?: "Failed to create order")
                }
            } else {
                Resource.Error("Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage}")
        }
    }

    suspend fun getOrders(): Resource<List<Order>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getOrders()
            if (response.isSuccessful) {
                Resource.Success(response.body() ?: emptyList())
            } else {
                Resource.Error("Error fetching orders")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage}")
        }
    }

    suspend fun cancelOrder(id: Int): Resource<Order> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.cancelOrder(id)
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.success == true && body.data != null) {
                    Resource.Success(body.data)
                } else {
                    Resource.Error(body?.message ?: "Failed to cancel order")
                }
            } else {
                Resource.Error("Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage}")
        }
    }
}
