package com.dika_362.post3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.dika_362.post3.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fullName = intent.getStringExtra("fullName")
        val username = intent.getStringExtra("username")
        val age = intent.getStringExtra("age")
        val email = intent.getStringExtra("email")
        val gender = intent.getStringExtra("gender")
        val bloodType = intent.getStringExtra("bloodType")

        val resultText = """
            Nama Lengkap: $fullName
            Username: $username
            Umur: $age
            Email: $email
            Jenis Kelamin: $gender
            Golongan Darah: $bloodType
        """.trimIndent()

        binding.tvResult.text = resultText
    }
}