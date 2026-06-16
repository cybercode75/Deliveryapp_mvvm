package com.deliverystore.ui.cart

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.deliverystore.databinding.ActivityCartBinding
import com.deliverystore.ui.order.CheckoutActivity
import com.deliverystore.utils.CartManager
import com.deliverystore.utils.toCurrency

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private lateinit var cartAdapter: CartAdapter

    private val viewModel: CartViewModel by viewModels {
        CartViewModelFactory(CartManager.getRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "My Cart"

        setupRecyclerView()
        observeViewModel()

        binding.btnCheckout.setOnClickListener {
            startActivity(Intent(this, CheckoutActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onQuantityIncrease = { item ->
                viewModel.updateQuantity(item, item.quantity + 1)
            },
            onQuantityDecrease = { item ->
                viewModel.updateQuantity(item, item.quantity - 1)
            },
            onRemove = { item ->
                viewModel.removeFromCart(item)
            }
        )
        binding.rvCartItems.adapter = cartAdapter
    }

    private fun observeViewModel() {
        viewModel.cartItems.observe(this) { items ->
            if (items.isEmpty()) {
                binding.rvCartItems.isVisible = false
                binding.emptyCartLayout.isVisible = true
                binding.checkoutLayout.isVisible = false
            } else {
                binding.rvCartItems.isVisible = true
                binding.emptyCartLayout.isVisible = false
                binding.checkoutLayout.isVisible = true
                cartAdapter.submitList(items)
            }
        }

        viewModel.cartTotal.observe(this) { total ->
            binding.tvTotal.text = (total ?: 0.0).toCurrency()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
