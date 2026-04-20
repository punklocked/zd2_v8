package com.example.zd2_1_v8_nabrodov.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.zd2_1_v8_nabrodov.R
import com.example.zd2_1_v8_nabrodov.data.OrderEntity
import com.example.zd2_1_v8_nabrodov.databinding.ItemOrderBinding
import com.squareup.picasso.Picasso

class OrdersAdapter(
    private val onDeleteClick: (OrderEntity) -> Unit
) : RecyclerView.Adapter<OrdersAdapter.OrderViewHolder>() {

    private val items = mutableListOf<OrderEntity>()

    fun submitList(newItems: List<OrderEntity>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class OrderViewHolder(
        private val binding: ItemOrderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: OrderEntity) {
            binding.orderTitle.text = item.title
            binding.orderCategory.text = item.category
            binding.orderPrice.text = itemView.context.getString(R.string.price_template, item.price)

            Picasso.get()
                .load(item.imageUrl)
                .placeholder(R.drawable.bill_up_close)
                .into(binding.orderImage)

            binding.deleteButton.setOnClickListener { onDeleteClick(item) }
        }
    }
}
