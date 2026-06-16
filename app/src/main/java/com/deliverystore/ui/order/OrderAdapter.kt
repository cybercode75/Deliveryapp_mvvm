package com.deliverystore.ui.order

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.deliverystore.data.model.Order
import com.deliverystore.databinding.ItemOrderBinding
import com.deliverystore.utils.toCurrency

class OrderAdapter(
    private val onCancelOrder: (Order) -> Unit
) : ListAdapter<Order, OrderAdapter.OrderViewHolder>(OrderDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class OrderViewHolder(private val binding: ItemOrderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(order: Order) {
            binding.apply {
                tvOrderId.text = "Order #${order.id}"
                tvOrderStatus.text = order.status.uppercase()
                tvOrderTotal.text = order.totalAmount.toCurrency()
                tvOrderDate.text = order.createdAt.take(10)
                tvOrderAddress.text = order.customerAddress
                tvItemCount.text = "${order.items.size} item(s)"

                val statusColor = when (order.status.lowercase()) {
                    "pending" -> 0xFFFFA000.toInt()
                    "confirmed" -> 0xFF1565C0.toInt()
                    "delivered" -> 0xFF2E7D32.toInt()
                    "cancelled" -> 0xFFB71C1C.toInt()
                    else -> 0xFF757575.toInt()
                }
                tvOrderStatus.setTextColor(statusColor)

                btnCancel.isEnabled = order.status.lowercase() in listOf("pending", "confirmed")
                btnCancel.setOnClickListener { onCancelOrder(order) }
            }
        }
    }

    class OrderDiffCallback : DiffUtil.ItemCallback<Order>() {
        override fun areItemsTheSame(oldItem: Order, newItem: Order) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Order, newItem: Order) = oldItem == newItem
    }
}
