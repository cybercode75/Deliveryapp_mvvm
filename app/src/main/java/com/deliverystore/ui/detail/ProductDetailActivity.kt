package com.deliverystore.ui.detail

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.bumptech.glide.Glide
import com.deliverystore.R
import com.deliverystore.data.model.CartItem
import com.deliverystore.data.model.Product
import com.deliverystore.databinding.ActivityProductDetailBinding
import com.deliverystore.utils.CartManager
import com.deliverystore.utils.Resource
import com.deliverystore.utils.toCurrency
import com.deliverystore.utils.toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    private val viewModel: ProductDetailViewModel by viewModels {
        ProductDetailViewModelFactory(CartManager.getRepository(this))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val productId = intent.getIntExtra("PRODUCT_ID", -1)
        if (productId == -1) {
            toast("Invalid product")
            finish()
            return
        }

        observeViewModel()
        viewModel.loadProduct(productId)
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.isVisible = true
                    binding.contentLayout.isVisible = false
                }
                is Resource.Success -> {
                    binding.progressBar.isVisible = false
                    binding.contentLayout.isVisible = true
                    displayProduct(resource.data)
                }
                is Resource.Error -> {
                    binding.progressBar.isVisible = false
                    toast(resource.message)
                    finish()
                }
            }
        }
    }

    private fun displayProduct(product: Product) {
        supportActionBar?.title = product.name
        binding.apply {
            tvProductName.text = product.name
            tvProductPrice.text = product.price.toCurrency()
            tvProductDescription.text = product.description
            tvProductCategory.text = product.category
            tvRating.text = String.format("%.1f ⭐ (${product.reviewCount} reviews)", product.rating)

            Glide.with(this@ProductDetailActivity)
                .load(product.imageUrl)
                .placeholder(R.drawable.ic_product_placeholder)
                .error(R.drawable.ic_product_placeholder)
                .into(ivProduct)

            if (!product.inStock) {
                btnAddToCart.isEnabled = false
                btnAddToCart.text = "Out of Stock"
                tvStockStatus.text = "Out of Stock"
                tvStockStatus.setTextColor(getColor(R.color.error_red))
            } else {
                btnAddToCart.isEnabled = true
                btnAddToCart.text = "Add to Cart"
                tvStockStatus.text = "In Stock"
                tvStockStatus.setTextColor(getColor(R.color.success_green))
            }

            btnAddToCart.setOnClickListener {
                val cartItem = CartItem(
                    productId = product.id,
                    name = product.name,
                    price = product.price,
                    imageUrl = product.imageUrl,
                    quantity = 1
                )
                CoroutineScope(Dispatchers.IO).launch {
                    CartManager.getRepository(this@ProductDetailActivity).addToCart(cartItem)
                }
                toast("${product.name} added to cart!")
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
