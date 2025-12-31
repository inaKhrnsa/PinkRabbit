package com.pinkrabbit

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class VerifyCodeActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_code)

        setupButtons()
    }

    // --- UI Setup ---

    // Mengatur aksi tombol verifikasi.
    private fun setupButtons() {
        val verifyButton = findViewById<Button>(R.id.btn_verifikasi)
        verifyButton.setOnClickListener {
            // TODO: Tambahkan logika validasi 4 digit OTP di sini.
            showResetConfirmationDialog()
        }
    }

    // Menampilkan dialog konfirmasi untuk reset password.
    private fun showResetConfirmationDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_reset)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val cancelButton = dialog.findViewById<Button>(R.id.dialog_cancel_button)
        val confirmButton = dialog.findViewById<Button>(R.id.dialog_confirm_button)

        cancelButton.setOnClickListener {
            dialog.dismiss()
        }

        confirmButton.setOnClickListener {
            dialog.dismiss()
            startActivity(Intent(this, ResetPasswordActivity::class.java))
        }

        dialog.show()
    }
}
