package com.example.zd2_1_v8_nabrodov.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.zd2_1_v8_nabrodov.R
import com.example.zd2_1_v8_nabrodov.databinding.ActivityLoginBinding
import com.example.zd2_1_v8_nabrodov.storage.UserPreferences

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var userPreferences: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userPreferences = UserPreferences(this)
        val savedUser = userPreferences.getUser()

        if (savedUser.name.isNotBlank()) {
            binding.nameInput.setText(savedUser.name)
            binding.phoneInput.setText(savedUser.phone)
            binding.passwordInput.setText(savedUser.password)
        }

        binding.loginButton.setOnClickListener {
            val name = binding.nameInput.text?.toString()?.trim().orEmpty()
            val phone = binding.phoneInput.text?.toString()?.trim().orEmpty()
            val password = binding.passwordInput.text?.toString()?.trim().orEmpty()

            if (name.isBlank() || phone.isBlank() || password.isBlank()) {
                Toast.makeText(this, R.string.field_required, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            userPreferences.saveUser(savedUser.copy(name = name, phone = phone, password = password))
            Toast.makeText(this, R.string.user_saved, Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, ProfileFormActivity::class.java))
        }
    }
}
