package com.example.zd2_1_v8_nabrodov.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd2_1_v8_nabrodov.R
import com.example.zd2_1_v8_nabrodov.databinding.ActivityProfileFormBinding
import com.example.zd2_1_v8_nabrodov.storage.UserPreferences

class ProfileFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileFormBinding
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userPreferences = UserPreferences(this)
        val savedUser = userPreferences.getUser()

        binding.profileHeader.text = getString(R.string.hello_user, savedUser.name.ifBlank { "гость" })
        binding.cityInput.setText(savedUser.city)
        binding.streetInput.setText(savedUser.street)
        binding.houseInput.setText(savedUser.house)
        binding.commentInput.setText(savedUser.comment)

        binding.saveProfileButton.setOnClickListener {
            val city = binding.cityInput.text?.toString()?.trim().orEmpty()
            val street = binding.streetInput.text?.toString()?.trim().orEmpty()
            val house = binding.houseInput.text?.toString()?.trim().orEmpty()
            val comment = binding.commentInput.text?.toString()?.trim().orEmpty()

            if (city.isBlank() || street.isBlank() || house.isBlank()) {
                Toast.makeText(this, R.string.field_required, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            userPreferences.saveUser(
                savedUser.copy(city = city, street = street, house = house, comment = comment)
            )
            Toast.makeText(this, R.string.profile_saved, Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MenuActivity::class.java))
        }
    }
}
