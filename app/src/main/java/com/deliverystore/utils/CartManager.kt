package com.deliverystore.utils

import android.content.Context
import com.deliverystore.data.api.CartDatabase
import com.deliverystore.data.repository.CartRepository

object CartManager {
    private var cartRepository: CartRepository? = null

    fun getRepository(context: Context): CartRepository {
        if (cartRepository == null) {
            val db = CartDatabase.getDatabase(context)
            cartRepository = CartRepository(db.cartDao())
        }
        return cartRepository!!
    }
}
