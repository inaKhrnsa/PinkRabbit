package com.pinkrabbit

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText

class ActivityLogin : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        setupClickableTexts()
        setupButtons()
    }

    // --- UI Setup ---

    // Mengatur semua teks yang bisa diklik (Daftar, Lupa Sandi)
    private fun setupClickableTexts() {
        val registerTextView = findViewById<TextView>(R.id.register_text)
        val forgotPasswordTextView = findViewById<TextView>(R.id.tv_forgot_password)

        // Teks "Daftar"
        val registerText = "Belum punya akun? Daftar"
        val registerSpannable = SpannableString(registerText)
        val registerClick = object : ClickableSpan() {
            override fun onClick(widget: View) {
                startActivity(Intent(this@ActivityLogin, ActivityDaftar::class.java))
            }
        }
        val registerColor = ForegroundColorSpan(Color.parseColor("#FB017F"))
        val regStartIndex = registerText.indexOf("Daftar")
        registerSpannable.setSpan(registerClick, regStartIndex, regStartIndex + "Daftar".length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        registerSpannable.setSpan(registerColor, regStartIndex, regStartIndex + "Daftar".length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        registerTextView.text = registerSpannable
        registerTextView.movementMethod = android.text.method.LinkMovementMethod.getInstance()

        // Teks "Lupa kata sandi?"
        forgotPasswordTextView.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }
    }

    // Mengatur semua tombol (Masuk, Facebook, Google)
    private fun setupButtons() {
        val loginButton = findViewById<Button>(R.id.login_button)
        val emailEditText = findViewById<TextInputEditText>(R.id.et_email_login)
        val passwordEditText = findViewById<TextInputEditText>(R.id.et_password_login)
        val facebookButton = findViewById<MaterialCardView>(R.id.facebook_login_button)
        val googleButton = findViewById<MaterialCardView>(R.id.google_login_button)

        // Tombol "Masuk"
        loginButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email == "person@gmail.com" && password == "123456") {
                val intent = Intent(this, HomeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            } else {
                Toast.makeText(this, "Email atau password salah!", Toast.LENGTH_SHORT).show()
            }
        }

        // Tombol Facebook
        facebookButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/login"))
            startActivity(intent)
        }

        // Tombol Google
        googleButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com"))
            startActivity(intent)
        }
    }
}
