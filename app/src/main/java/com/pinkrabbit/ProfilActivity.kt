package com.pinkrabbit

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfilActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        setupProfileActions()
        setupBottomNavigation()
    }

    // --- UI Setup ---

    // Mengatur aksi-aksi pada halaman profil.
    private fun setupProfileActions() {
        val profileImage = findViewById<ImageView>(R.id.profile_image)
        profileImage.setOnClickListener {
            startActivity(Intent(this, UbahProfilActivity::class.java))
        }
    }

    // Mengatur logika untuk Bottom Navigation View.
    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.nav_profil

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
                R.id.nav_favorit -> {
                    startActivity(Intent(this, FavoritActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                }
            }
            true
        }
    }
}
