package com.example.lksmart1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

class ProductActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product)

        val btnBayar = findViewById<MaterialButton>(R.id.btnPayNow)

        btnBayar.setOnClickListener {
            val intentPindah = Intent(this, InvoiceActivity::class.java)

            startActivity(intentPindah)
        }
    }
}