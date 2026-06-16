package com.deliverystore.ui.order

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.deliverystore.databinding.ActivityCheckoutBinding
import com.deliverystore.utils.CartManager
import com.deliverystore.utils.Resource
import com.deliverystore.utils.toast

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding

    private val viewModel: OrderViewModel by viewModels {
        OrderViewModelFactory(CartManager.getRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Checkout"

        observeCartItems()

        binding.btnPlaceOrder.setOnClickListener {
            placeOrder()
        }
    }

    private fun observeCartItems() {
        viewModel.cartItems.observe(this) { items ->
            if (items.isEmpty()) {
                binding.btnPlaceOrder.isEnabled = false
            } else {
                binding.btnPlaceOrder.isEnabled = true
                binding.tvItemCount.text = "${items.size} item(s)"
            }
        }

        viewModel.cartTotal.observe(this) { total ->
            val t = total ?: 0.0
            val delivery = 2.99
            binding.tvSubtotal.text = String.format("$%.2f", t)
            binding.tvDeliveryFee.text = String.format("$%.2f", delivery)
            binding.tvTotal.text = String.format("$%.2f", t + delivery)
        }

        viewModel.orderResult.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.btnPlaceOrder.isEnabled = false
                }
                is Resource.Success -> {
                    binding.progressBar.isVisible = false
                    toast("Order placed successfully! Order #${resource.data.id}")
                    viewModel.clearCart()
                    val intent = Intent(this, OrderActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                    startActivity(intent)
                    finish()
                }
                is Resource.Error -> {
                    binding.progressBar.isVisible = false
                    binding.btnPlaceOrder.isEnabled = true
                    toast(resource.message)
                }
            }
        }
    }

    private fun placeOrder() {
        val name = binding.etName.text.toString().trim()
        val address = binding.etAddress.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()

        if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
            toast("Please fill in all fields")
            return
        }

        viewModel.placeOrder(name, address, phone)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
