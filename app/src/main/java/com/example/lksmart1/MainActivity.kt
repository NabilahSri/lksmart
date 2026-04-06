package com.example.lksmart1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tvRegister = findViewById<TextView>(R.id.tvRegister)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        tvRegister.setOnClickListener {
            val intentPindah = Intent(this, RegisterActivity::class.java)

            startActivity(intentPindah)
        }

        btnLogin.setOnClickListener {
            val intentProduk = Intent(this, ProductActivity::class.java)

            startActivity(intentProduk)
            finish()
        }
    }
}