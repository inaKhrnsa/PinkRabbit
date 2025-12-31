package com.pinkrabbit

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class HomeActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        setupBannerSlider()
        setupSearch()
        setupBottomNavigation()
    }

    // --- UI Setup ---

    // Mengatur logika untuk Search Bar
    private fun setupSearch() {
        val searchBar = findViewById<EditText>(R.id.search_bar)
        searchBar.isFocusable = false
        searchBar.isClickable = true

        searchBar.setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
    }

    // Mengatur logika untuk Bottom Navigation View
    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_beranda

        bottomNavigationView.setOnItemSelectedListener { item ->
            if (item.itemId != bottomNavigationView.selectedItemId) {
                when (item.itemId) {
                    R.id.nav_beranda -> { /* Sudah di halaman ini */ }
                    R.id.nav_ulasan -> {
                        startActivity(Intent(this, ReviewsActivity::class.java))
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
            }
            true
        }
    }

    // Mengatur ViewPager2 untuk banner slider
    private fun setupBannerSlider() {
        val imageList = listOf(
            R.drawable.bg1,
            R.drawable.bg2,
            R.drawable.bg3,
            R.drawable.bg4
        )

        val viewPager = findViewById<ViewPager2>(R.id.view_pager_banner)
        val tabLayout = findViewById<TabLayout>(R.id.tab_layout_indicator)

        viewPager.adapter = SliderAdapter(imageList)

        TabLayoutMediator(tabLayout, viewPager) { _, _ -> }.attach()
    }
}
