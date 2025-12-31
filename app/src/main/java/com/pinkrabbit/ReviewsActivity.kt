package com.pinkrabbit

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ReviewsActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reviews)

        setupRatings()
        setupReadMore()
        setupBottomNavigation()
    }

    // --- UI Setup ---

    // Mengatur warna teks rating (sementara, karena layout statis).
    private fun setupRatings() {
        val ratingTextView1 = findViewById<TextView>(R.id.product_rating_text)
        applyRatingColor(ratingTextView1, "4.8 (89)")

        val ratingTextView2 = findViewById<TextView>(R.id.product_rating_text2)
        applyRatingColor(ratingTextView2, "4.7 (1,2k)")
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

    // Mengatur fungsionalitas "Read More" untuk ulasan.
    private fun setupReadMore() {
        // Ulasan pertama
        val reviewText1 = findViewById<TextView>(R.id.review_text_full)
        val readMoreText1 = findViewById<TextView>(R.id.read_more_text)
        setupReadMoreFor(reviewText1, readMoreText1)

        // Ulasan kedua
        val reviewText2 = findViewById<TextView>(R.id.review_text_glad)
        val readMoreText2 = findViewById<TextView>(R.id.read_more_glad)
        setupReadMoreFor(reviewText2, readMoreText2)
    }

    // Helper untuk logika "Read More".
    private fun setupReadMoreFor(reviewText: TextView, readMoreText: TextView) {
        reviewText.maxLines = 3
        reviewText.ellipsize = android.text.TextUtils.TruncateAt.END
        readMoreText.visibility = View.VISIBLE

        readMoreText.setOnClickListener {
            if (reviewText.maxLines == 3) {
                reviewText.maxLines = Int.MAX_VALUE
                reviewText.ellipsize = null
                readMoreText.text = "read less"
            } else {
                reviewText.maxLines = 3
                reviewText.ellipsize = android.text.TextUtils.TruncateAt.END
                readMoreText.text = "read more"
            }
        }
    }

    // Mengatur logika untuk Bottom Navigation View.
    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_ulasan

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> {
                    startActivity(Intent(this, HomeActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                }
                R.id.nav_favorit -> {
                    startActivity(Intent(this, FavoritActivity::class.java))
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
