package com.deliverystore.data.repository

import com.deliverystore.data.api.CartDao
import com.deliverystore.data.model.CartItem
import kotlinx.coroutines.flow.Flow

class CartRepository(private val cartDao: CartDao) {

    val allCartItems: Flow<List<CartItem>> = cartDao.getAllCartItems()
    val cartItemCount: Flow<Int> = cartDao.getCartItemCount()
    val cartTotal: Flow<Double?> = cartDao.getCartTotal()

    suspend fun addToCart(item: CartItem) {
        val existing = cartDao.getCartItemById(item.productId)
        if (existing != null) {
            cartDao.updateCartItem(existing.copy(quantity = existing.quantity + 1))
        } else {
            cartDao.insertCartItem(item)
        }
    }

    suspend fun updateQuantity(item: CartItem, quantity: Int) {
        if (quantity <= 0) {
            cartDao.deleteCartItem(item)
        } else {
            cartDao.updateCartItem(item.copy(quantity = quantity))
        }
    }

    suspend fun removeFromCart(item: CartItem) {
        cartDao.deleteCartItem(item)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
