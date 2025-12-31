package com.pinkrabbit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class ForgotPasswordActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        setupButtons()
    }

    // --- UI Setup ---

    // Mengatur aksi dan validasi tombol reset password.
    private fun setupButtons() {
        val emailEditText = findViewById<TextInputEditText>(R.id.et_email_forgot)
        val resetButton = findViewById<Button>(R.id.reset_password_button)

        resetButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()

            if (email.isEmpty()) {
                Toast.makeText(this, "Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, VerifyCodeActivity::class.java))
            }
        }
    }
}
