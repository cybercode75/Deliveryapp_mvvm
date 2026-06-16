package com.deliverystore.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.isVisible
import com.deliverystore.R
import com.deliverystore.data.model.CartItem
import com.deliverystore.data.model.Product
import com.deliverystore.databinding.ActivityHomeBinding
import com.deliverystore.ui.cart.CartActivity
import com.deliverystore.ui.detail.ProductDetailActivity
import com.deliverystore.ui.order.OrderActivity
import com.deliverystore.utils.CartManager
import com.deliverystore.utils.Resource
import com.deliverystore.utils.toast
import com.google.android.material.chip.Chip
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private lateinit var productAdapter: ProductAdapter

    private val viewModel: HomeViewModel by viewModels {
        HomeViewModelFactory(CartManager.getRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Delivery Store"

        setupRecyclerView()
        observeViewModel()

        binding.fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(
            onProductClick = { product ->
                val intent = Intent(this, ProductDetailActivity::class.java)
                intent.putExtra("PRODUCT_ID", product.id)
                startActivity(intent)
            },
            onAddToCart = { product -> addToCart(product) }
        )
        binding.rvProducts.adapter = productAdapter
    }

    private fun observeViewModel() {
        viewModel.products.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.rvProducts.isVisible = false
                    binding.tvEmpty.isVisible = false
                }
                is Resource.Success -> {
                    binding.progressBar.isVisible = false
                    val products = resource.data
                    if (products.isEmpty()) {
                        binding.rvProducts.isVisible = false
                        binding.tvEmpty.isVisible = true
                    } else {
                        binding.rvProducts.isVisible = true
                        binding.tvEmpty.isVisible = false
                        productAdapter.submitList(products)
                    }
                }
                is Resource.Error -> {
                    binding.progressBar.isVisible = false
                    binding.rvProducts.isVisible = false
                    binding.tvEmpty.isVisible = true
                    binding.tvEmpty.text = resource.message
                    toast(resource.message)
                }
            }
        }

        viewModel.categories.observe(this) { categories ->
            binding.chipGroupCategories.removeAllViews()
            val allChip = Chip(this).apply {
                text = "All"
                isCheckable = true
                isChecked = true
                setOnClickListener { viewModel.filterByCategory(null) }
            }
            binding.chipGroupCategories.addView(allChip)
            categories.forEach { category ->
                val chip = Chip(this).apply {
                    text = category
                    isCheckable = true
                    setOnClickListener { viewModel.filterByCategory(category) }
                }
                binding.chipGroupCategories.addView(chip)
            }
        }

        viewModel.cartItemCount.observe(this) { count ->
            if (count > 0) {
                binding.tvCartBadge.isVisible = true
                binding.tvCartBadge.text = count.toString()
            } else {
                binding.tvCartBadge.isVisible = false
            }
        }
    }

    private fun addToCart(product: Product) {
        val cartItem = CartItem(
            productId = product.id,
            name = product.name,
            price = product.price,
            imageUrl = product.imageUrl,
            quantity = 1
        )
        CoroutineScope(Dispatchers.IO).launch {
            CartManager.getRepository(this@HomeActivity).addToCart(cartItem)
        }
        toast("${product.name} added to cart")
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_home, menu)
        val searchItem = menu.findItem(R.id.action_search)
        val searchView = searchItem.actionView as SearchView
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.search(query ?: "")
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean = false
        })
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_orders -> {
                startActivity(Intent(this, OrderActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadProducts()
    }
}
