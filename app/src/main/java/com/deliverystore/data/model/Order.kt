package com.deliverystore.data.model

import com.google.gson.annotations.SerializedName

data class Order(
    @SerializedName("id") val id: Int,
    @SerializedName("customer_name") val customerName: String,
    @SerializedName("customer_address") val customerAddress: String,
    @SerializedName("customer_phone") val customerPhone: String,
    @SerializedName("items") val items: List<OrderItem>,
    @SerializedName("total_amount") val totalAmount: Double,
    @SerializedName("status") val status: String,
    @SerializedName("created_at") val createdAt: String
)

data class OrderItem(
    @SerializedName("product_id") val productId: Int,
    @SerializedName("product_name") val productName: String,
    @SerializedName("quantity") val quantity: Int,
    @SerializedName("unit_price") val unitPrice: Double
)

data class CreateOrderRequest(
    @SerializedName("customer_name") val customerName: String,
    @SerializedName("customer_address") val customerAddress: String,
    @SerializedName("customer_phone") val customerPhone: String,
    @SerializedName("items") val items: List<CreateOrderItemRequest>
)

data class CreateOrderItemRequest(
    @SerializedName("product_id") val productId: Int,
    @SerializedName("quantity") val quantity: Int
)
