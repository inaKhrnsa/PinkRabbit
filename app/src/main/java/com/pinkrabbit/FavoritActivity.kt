package com.pinkrabbit

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import com.google.android.material.bottomnavigation.BottomNavigationView

class FavoritActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorit)

        setupRatings()
        setupBottomNavigation()
    }

    // --- UI Setup ---

    // Mengatur warna teks rating (sementara, karena layout statis).
    private fun setupRatings() {
        val ratingText1 = findViewById<TextView>(R.id.rating_text_1)
        applyRatingColor(ratingText1, "4.8 (1.3K)")

        val ratingText2 = findViewById<TextView>(R.id.rating_text_2)
        applyRatingColor(ratingText2, "4.8 (1.3K)")
    }

    // Menerapkan warna berbeda untuk rating dan jumlah review.
    private fun applyRatingColor(textView: TextView, fullText: String) {
        val spannableString = SpannableString(fullText)
        val ratingEndIndex = fullText.indexOf(' ')
        if (ratingEndIndex != -1) {
            spannableString.setSpan(ForegroundColorSpan(Color.BLACK), 0, ratingEndIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
            spannableString.setSpan(ForegroundColorSpan(Color.DKGRAY), ratingEndIndex, fullText.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        }
        textView.text = spannableString
    }

    // Mengatur logika untuk Bottom Navigation View.
    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_favorit

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                }
                R.id.nav_ulasan -> {
                    startActivity(Intent(this, ReviewsActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                }
                R.id.nav_profil -> {
                    startActivity(Intent(this, ProfilActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                }
            }
            true
        }
    }
}
