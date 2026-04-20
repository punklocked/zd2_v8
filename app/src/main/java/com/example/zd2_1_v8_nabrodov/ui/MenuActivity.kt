package com.example.zd2_1_v8_nabrodov.ui

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd2_1_v8_nabrodov.R
import com.example.zd2_1_v8_nabrodov.data.AppDatabase
import com.example.zd2_1_v8_nabrodov.data.MenuDish
import com.example.zd2_1_v8_nabrodov.data.MenuRepository
import com.example.zd2_1_v8_nabrodov.data.OrderEntity
import com.example.zd2_1_v8_nabrodov.databinding.ActivityMenuBinding
import com.example.zd2_1_v8_nabrodov.storage.UserPreferences
import com.squareup.picasso.Picasso
import java.util.concurrent.Executors

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMenuBinding
    private val database by lazy { AppDatabase.getInstance(this) }
    private val executor = Executors.newSingleThreadExecutor()
    private val dishes = MenuRepository.dishes
    private var selectedDish: MenuDish = dishes.first()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = UserPreferences(this).getUser()
        binding.menuGreeting.text = getString(R.string.hello_user, user.name.ifBlank { "гость" })

        setupCategoryClicks()
        renderDish(selectedDish)

        binding.addOrderButton.setOnClickListener {
            val dish = selectedDish
            executor.execute {
                database.orderDao().insert(
                    OrderEntity(
                        title = dish.title,
                        description = dish.description,
                        price = dish.price,
                        imageUrl = dish.imageUrl,
                        category = dish.category
                    )
                )
                runOnUiThread {
                    Toast.makeText(this, R.string.dish_added, Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.openOrdersButton.setOnClickListener {
            startActivity(Intent(this, OrdersActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        executor.shutdown()
    }

    private fun setupCategoryClicks() {
        val categoryViews = listOf(
            binding.categoryPizza,
            binding.categoryBurger,
            binding.categorySushi,
            binding.categoryDessert
        )

        categoryViews.forEachIndexed { index, view ->
            view.setOnClickListener {
                updateSelectedCategory(categoryViews, view)
                selectedDish = dishes[index]
                renderDish(selectedDish)
            }
        }

        updateSelectedCategory(categoryViews, binding.categoryPizza)
    }

    private fun updateSelectedCategory(allViews: List<LinearLayout>, selectedView: LinearLayout) {
        allViews.forEach { it.isSelected = it == selectedView }
    }

    private fun renderDish(dish: MenuDish) {
        binding.dishTitle.text = dish.title
        binding.dishDescription.text = dish.description
        binding.dishPrice.text = getString(R.string.price_template, dish.price)

        Picasso.get()
            .load(dish.imageUrl)
            .placeholder(R.drawable.bill_up_close)
            .into(binding.dishImage)
    }
}
