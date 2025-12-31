package com.pinkrabbit

import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.tabs.TabLayout

class ProductDetailActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Ambil ID produk dari Intent.
        val productId = intent.getStringExtra("PRODUCT_ID")
        if (productId == null) {
            Toast.makeText(this, "ID Produk tidak ditemukan!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Ambil detail produk dari repository.
        val product = ProductRepository.getProductDetail(productId)
        if (product == null) {
            Toast.makeText(this, "Detail produk tidak ditemukan!", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Isi UI dengan data produk.
        populateUi(product)
        setupTabs(product)

        // Atur tombol kembali di toolbar.
        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }
    }

    // --- UI Setup ---

    // Mengisi semua view di layout dengan data dari ProductDetail.
    private fun populateUi(product: ProductDetail) {
        val toolbarTitle: TextView = findViewById(R.id.toolbar_title)
        val image: ImageView = findViewById(R.id.detail_product_image)
        val fullName: TextView = findViewById(R.id.detail_product_name)
        val price: TextView = findViewById(R.id.detail_product_price)
        val ratingTextView: TextView = findViewById(R.id.product_rating)
        val sizeButton: Button = findViewById(R.id.size_button)

        toolbarTitle.text = product.title
        fullName.text = product.fullName
        image.setImageResource(product.imageResId)
        price.text = product.price
        sizeButton.text = product.size

        // Atur warna teks untuk rating dan jumlah review.
        val ratingText = product.rating
        val reviewText = " ${product.reviewCount}"
        val spannable = SpannableString(ratingText + reviewText)
        spannable.setSpan(ForegroundColorSpan(Color.BLACK), 0, ratingText.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannable.setSpan(ForegroundColorSpan(Color.DKGRAY), ratingText.length, spannable.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        ratingTextView.text = spannable
    }

    // Mengatur logika untuk TabLayout (Deskripsi dan Cara Penggunaan).
    private fun setupTabs(product: ProductDetail) {
        val tabLayout = findViewById<TabLayout>(R.id.tab_layout)
        val descContainer = findViewById<LinearLayout>(R.id.deskripsi_content)
        val usageContainer = findViewById<LinearLayout>(R.id.cara_penggunaan_content)
        val descTextView = findViewById<TextView>(R.id.detail_product_description)
        val usageTextView = findViewById<TextView>(R.id.detail_product_usage)

        descTextView.text = product.description
        usageTextView.text = product.usage

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                descContainer.visibility = if (tab.position == 0) View.VISIBLE else View.GONE
                usageContainer.visibility = if (tab.position == 1) View.VISIBLE else View.GONE
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
    }
}
