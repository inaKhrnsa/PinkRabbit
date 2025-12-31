package com.pinkrabbit

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.text.style.UnderlineSpan
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class ActivityDaftar : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar)

        setupValidation()
        setupClickableText()
    }

    // --- UI Setup ---

    // Mengatur validasi untuk tombol "Buat Akun"
    private fun setupValidation() {
        val etNama = findViewById<TextInputEditText>(R.id.et_nama_daftar)
        val etEmail = findViewById<TextInputEditText>(R.id.et_email_daftar)
        val etPassword = findViewById<TextInputEditText>(R.id.et_password_daftar)
        val etKonfirmasi = findViewById<TextInputEditText>(R.id.et_konfirmasi_daftar)
        val btnBuatAkun = findViewById<Button>(R.id.btn_buat_akun)

        btnBuatAkun.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()
            val konf = etKonfirmasi.text.toString().trim()

            when {
                nama.isEmpty() -> etNama.error = "Nama harus diisi"
                email.isEmpty() -> etEmail.error = "Email harus diisi"
                pass.isEmpty() -> etPassword.error = "Kata sandi harus diisi"
                konf.isEmpty() -> etKonfirmasi.error = "Konfirmasi sandi harus diisi"
                pass != konf -> Toast.makeText(this, "Kata sandi tidak cocok!", Toast.LENGTH_SHORT).show()
                else -> {
                    startActivity(Intent(this, ActivityOtp::class.java))
                }
            }
        }
    }

    // Mengatur teks "Masuk" yang bisa diklik
    private fun setupClickableText() {
        val loginTextView = findViewById<TextView>(R.id.login_text)
        val fullText = "Sudah punya akun? Masuk"
        val spannableString = SpannableString(fullText)

        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                val intent = Intent(this@ActivityDaftar, ActivityLogin::class.java)
                startActivity(intent)
                finish()
            }
            override fun updateDrawState(ds: android.text.TextPaint) {
                super.updateDrawState(ds)
                ds.isUnderlineText = false
            }
        }

        val colorSpan = ForegroundColorSpan(Color.parseColor("#FB017F"))
        val underlineSpan = UnderlineSpan()
        val startIndex = fullText.indexOf("Masuk")
        val endIndex = startIndex + "Masuk".length

        spannableString.setSpan(clickableSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(colorSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(underlineSpan, startIndex, endIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)

        loginTextView.text = spannableString
        loginTextView.movementMethod = android.text.method.LinkMovementMethod.getInstance()
        loginTextView.highlightColor = Color.TRANSPARENT
    }
}
