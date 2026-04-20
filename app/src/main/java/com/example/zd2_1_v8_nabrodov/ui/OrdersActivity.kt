package com.example.zd2_1_v8_nabrodov.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd2_1_v8_nabrodov.R
import com.example.zd2_1_v8_nabrodov.adapter.OrdersAdapter
import com.example.zd2_1_v8_nabrodov.data.AppDatabase
import com.example.zd2_1_v8_nabrodov.data.OrderEntity
import com.example.zd2_1_v8_nabrodov.databinding.ActivityOrdersBinding
import java.util.concurrent.Executors

class OrdersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrdersBinding
    private lateinit var adapter: OrdersAdapter
    private val database by lazy { AppDatabase.getInstance(this) }
    private val executor = Executors.newSingleThreadExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = OrdersAdapter(::deleteOrder)
        binding.ordersRecycler.adapter = adapter

        database.orderDao().getAllOrders().observe(this) { orders ->
            adapter.submitList(orders)
            binding.emptyView.visibility = if (orders.isEmpty()) View.VISIBLE else View.GONE
            binding.totalPriceText.text = getString(R.string.order_total, orders.sumOf(OrderEntity::price))
        }

        binding.clearOrdersButton.setOnClickListener {
            executor.execute {
                database.orderDao().deleteAll()
                runOnUiThread {
                    Toast.makeText(this, R.string.orders_cleared, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown()
    }

    private fun deleteOrder(orderEntity: OrderEntity) {
        executor.execute {
            database.orderDao().delete(orderEntity)
        }
    }
}
