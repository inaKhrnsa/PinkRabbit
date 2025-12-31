package com.pinkrabbit

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ActivityOtp : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_otp)

        setupButtons()
    }

    // --- UI Setup ---

    // Mengatur aksi tombol konfirmasi.
    private fun setupButtons() {
        val confirmButton = findViewById<Button>(R.id.btn_konfirmasi)
        confirmButton.setOnClickListener {
            // TODO: Tambahkan logika validasi 4 digit OTP di sini.
            showSuccessDialog()
        }
    }

    // Menampilkan dialog sukses setelah konfirmasi OTP.
    private fun showSuccessDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.dialog_berhasil_daftar)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val loginNowButton = dialog.findViewById<Button>(R.id.lanjut_button)
        loginNowButton.setOnClickListener {
            dialog.dismiss()
            val intent = Intent(this, ActivityLogin::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        dialog.show()
    }
}
