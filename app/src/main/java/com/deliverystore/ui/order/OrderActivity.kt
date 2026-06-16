package com.deliverystore.ui.order

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.deliverystore.databinding.ActivityOrderBinding
import com.deliverystore.utils.CartManager
import com.deliverystore.utils.Resource
import com.deliverystore.utils.toast

class OrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderBinding
    private lateinit var orderAdapter: OrderAdapter

    private val viewModel: OrderViewModel by viewModels {
        OrderViewModelFactory(CartManager.getRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "My Orders"

        setupRecyclerView()
        observeViewModel()

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadOrders()
        }
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter(
            onCancelOrder = { order ->
                viewModel.cancelOrder(order.id)
                toast("Order #${order.id} cancelled")
            }
        )
        binding.rvOrders.adapter = orderAdapter
    }

    private fun observeViewModel() {
        viewModel.orders.observe(this) { resource ->
            binding.swipeRefresh.isRefreshing = false
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.rvOrders.isVisible = false
                    binding.tvEmpty.isVisible = false
                }
                is Resource.Success -> {
                    binding.progressBar.isVisible = false
                    val orders = resource.data
                    if (orders.isEmpty()) {
                        binding.rvOrders.isVisible = false
                        binding.tvEmpty.isVisible = true
                    } else {
                        binding.rvOrders.isVisible = true
                        binding.tvEmpty.isVisible = false
                        orderAdapter.submitList(orders)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.isVisible = false
                    binding.tvEmpty.isVisible = true
                    toast(resource.message)
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadOrders()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
