package com.deliverystore.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.deliverystore.R
import com.deliverystore.data.model.CartItem
import com.deliverystore.databinding.ItemCartBinding
import com.deliverystore.utils.toCurrency

class CartAdapter(
    private val onQuantityIncrease: (CartItem) -> Unit,
    private val onQuantityDecrease: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : ListAdapter<CartItem, CartAdapter.CartViewHolder>(CartDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CartViewHolder(private val binding: ItemCartBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartItem) {
            binding.apply {
                tvItemName.text = item.name
                tvItemPrice.text = item.price.toCurrency()
                tvQuantity.text = item.quantity.toString()
                tvItemTotal.text = item.totalPrice.toCurrency()

                Glide.with(itemView.context)
                    .load(item.imageUrl)
                    .placeholder(R.drawable.ic_product_placeholder)
                    .error(R.drawable.ic_product_placeholder)
                    .centerCrop()
                    .into(ivItemImage)

                btnIncrease.setOnClickListener { onQuantityIncrease(item) }
                btnDecrease.setOnClickListener { onQuantityDecrease(item) }
                btnRemove.setOnClickListener { onRemove(item) }
            }
        }
    }

    class CartDiffCallback : DiffUtil.ItemCallback<CartItem>() {
        override fun areItemsTheSame(oldItem: CartItem, newItem: CartItem) =
            oldItem.productId == newItem.productId
        override fun areContentsTheSame(oldItem: CartItem, newItem: CartItem) = oldItem == newItem
    }
}
