package com.deliverystore.data.repository

import com.deliverystore.data.api.ApiService
import com.deliverystore.data.model.Product
import com.deliverystore.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepository(private val apiService: ApiService) {

    suspend fun getProducts(
        category: String? = null,
        search: String? = null,
        page: Int = 1
    ): Resource<List<Product>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getProducts(category, search, page)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Resource.Success(body.items)
                } else {
                    Resource.Error("Empty response from server")
                }
            } else {
                Resource.Error("Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage}")
        }
    }

    suspend fun getProductById(id: Int): Resource<Product> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getProductById(id)
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Resource.Success(body)
                } else {
                    Resource.Error("Product not found")
                }
            } else {
                Resource.Error("Error: ${response.code()} ${response.message()}")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage}")
        }
    }

    suspend fun getCategories(): Resource<List<String>> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getCategories()
            if (response.isSuccessful) {
                Resource.Success(response.body() ?: emptyList())
            } else {
                Resource.Error("Error fetching categories")
            }
        } catch (e: Exception) {
            Resource.Error("Network error: ${e.localizedMessage}")
        }
    }
}
