package com.pinkrabbit

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityWelcome : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        setupTexts()
        setupButtons()
    }

    // --- UI Setup ---

    // Mengatur warna teks selamat datang dan subtitle.
    private fun setupTexts() {
        val welcomeTextView = findViewById<TextView>(R.id.welcome_text)
        val subtitleTextView = findViewById<TextView>(R.id.subtitle_text)

        // Atur warna pada "BESTIE".
        val welcomeText = "WELCOME, BESTIE"
        val welcomeSpannable = SpannableString(welcomeText)
        val welcomeKeyword = "BESTIE"
        val welcomeStartIndex = welcomeText.indexOf(welcomeKeyword)
        if (welcomeStartIndex != -1) {
            val colorSpan = ForegroundColorSpan(Color.parseColor("#FB017F"))
            welcomeSpannable.setSpan(colorSpan, welcomeStartIndex, welcomeStartIndex + welcomeKeyword.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        welcomeTextView.text = welcomeSpannable

        // Atur warna pada "beauties-mu".
        val subtitleText = "Solusi all-in-one untuk\nkebutuhan beauties-mu"
        val subtitleSpannable = SpannableString(subtitleText)
        val subtitleKeyword = "beauties-mu"
        val subtitleStartIndex = subtitleText.indexOf(subtitleKeyword)
        if (subtitleStartIndex != -1) {
            val colorSpan = ForegroundColorSpan(Color.parseColor("#FB017F"))
            subtitleSpannable.setSpan(colorSpan, subtitleStartIndex, subtitleStartIndex + subtitleKeyword.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        subtitleTextView.text = subtitleSpannable
    }

    // Mengatur aksi tombol "Continue".
    private fun setupButtons() {
        val continueButton = findViewById<Button>(R.id.continue_button)
        continueButton.setOnClickListener {
            startActivity(Intent(this, ActivityLogin::class.java))
        }
    }
}
