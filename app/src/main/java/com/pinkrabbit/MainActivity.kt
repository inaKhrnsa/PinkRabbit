package com.pinkrabbit

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

// Activity ini berfungsi sebagai Splash Screen.
class MainActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Tunda selama 3 detik, lalu buka ActivityWelcome.
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, ActivityWelcome::class.java))
            finish() // Tutup activity ini agar tidak bisa kembali.
        }, 3000)
    }
}
