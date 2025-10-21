package com.dika_362.post3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.dika_362.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            // 1. Ambil data dari semua input
            val fullName = binding.etFullName.text.toString().trim()
            val username = binding.etUsername.text.toString().trim()
            val age = binding.etAge.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()
            val bloodType = binding.spBloodType.selectedItem.toString()

            val selectedGenderId = binding.rgGender.checkedRadioButtonId
            val selectedGender: RadioButton? = findViewById(selectedGenderId)
            val gender = selectedGender?.text?.toString() ?: ""

            // 2. Validasi Wajib Diisi
            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || selectedGenderId == -1) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // 3. Validasi Confirm Password
            if (password != confirmPassword) {
                AlertDialog.Builder(this)
                    .setTitle("Password Salah")
                    .setMessage("Konfirmasi password tidak cocok!")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            // 4. Kirim data ke ResultActivity
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("fullName", fullName)
                putExtra("username", username)
                putExtra("age", age)
                putExtra("email", email)
                putExtra("gender", gender)
                putExtra("bloodType", bloodType)
            }
            startActivity(intent)
        }
    }
}