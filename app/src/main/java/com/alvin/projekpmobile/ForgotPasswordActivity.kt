package com.alvin.projekpmobile

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.alvin.projekpmobile.databinding.ActivityDetailBinding
import com.alvin.projekpmobile.databinding.ActivityForgotPasswordBinding


class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotPasswordBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol kirim link reset (masih dummy)
        binding.btnSend.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                // di sini nanti bisa dipanggil API reset password
                Toast.makeText(
                    this,
                    "Link reset kata sandi dikirim ke $email (dummy)",
                    Toast.LENGTH_SHORT
                ).show()
                finish() // kembali ke login setelah kirim
            }
        }

        // Kembali ke login
        binding.tvBackToLogin.setOnClickListener {
            finish()
        }
    }
}