package com.deliverystore.data.api

import com.deliverystore.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("products")
    suspend fun getProducts(
        @Query("category") category: String? = null,
        @Query("search") search: String? = null,
        @Query("page") page: Int = 1,
        @Query("size") size: Int = 20
    ): Response<PaginatedResponse<Product>>

    @GET("products/{id}")
    suspend fun getProductById(
        @Path("id") id: Int
    ): Response<Product>

    @GET("categories")
    suspend fun getCategories(): Response<List<String>>

    @POST("orders")
    suspend fun createOrder(
        @Body request: CreateOrderRequest
    ): Response<ApiResponse<Order>>

    @GET("orders")
    suspend fun getOrders(): Response<List<Order>>

    @GET("orders/{id}")
    suspend fun getOrderById(
        @Path("id") id: Int
    ): Response<Order>

    @PUT("orders/{id}/cancel")
    suspend fun cancelOrder(
        @Path("id") id: Int
    ): Response<ApiResponse<Order>>
}
