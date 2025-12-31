package com.pinkrabbit

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class ResetPasswordActivity : AppCompatActivity() {

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        setupButtons()
    }

    // --- UI Setup ---

    // Mengatur validasi dan aksi tombol perbarui kata sandi.
    private fun setupButtons() {
        val newPasswordEditText = findViewById<TextInputEditText>(R.id.et_new_password)
        val confirmPasswordEditText = findViewById<TextInputEditText>(R.id.et_confirm_password)
        val updateButton = findViewById<Button>(R.id.update_password_button)

        updateButton.setOnClickListener {
            val newPassword = newPasswordEditText.text.toString().trim()
            val confirmPassword = confirmPasswordEditText.text.toString().trim()

            if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (newPassword != confirmPassword) {
                Toast.makeText(this, "Kata sandi tidak cocok", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            showSuccessResetDialog()
        }
    }

    // Menampilkan dialog sukses setelah password berhasil direset.
    private fun showSuccessResetDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.dialog_berhasil_reset)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val loginNowButton = dialog.findViewById<Button>(R.id.login_now_button)
        loginNowButton.setOnClickListener {
            dialog.dismiss()
            val intent = Intent(this, ActivityLogin::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finishAffinity()
        }

        dialog.show()
    }
}
