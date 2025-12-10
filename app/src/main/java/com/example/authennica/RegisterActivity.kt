package com.example.authennica

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.authennica.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCreateAccount.setOnClickListener {
            // TODO: add real validation and backend call
            Toast.makeText(this, "Create Account clicked", Toast.LENGTH_SHORT).show()
        }

        binding.tvBackToLogin.setOnClickListener {
            finish()
        }
    }
}