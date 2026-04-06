package com.example.lksmart1

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import androidx.core.graphics.createBitmap
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class InvoiceActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_invoice)

        val btnKembali = findViewById<LinearLayout>(R.id.btnKembali)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnShare = findViewById<MaterialButton>(R.id.btnShare)
        val rootLayout = findViewById<ConstraintLayout>(R.id.main)
        val btnSelesai = findViewById<MaterialButton>(R.id.btnSelesai)

        btnKembali.setOnClickListener {
            finish()
        }

        btnSave.setOnClickListener {
            Toast.makeText(this, "Invoice berhasil disimpan ke perangkat!", Toast.LENGTH_SHORT).show()
        }

        btnShare.setOnClickListener {
            btnKembali.visibility = View.GONE

            val bitmap = captureViewToBitmap(rootLayout)

            btnKembali.visibility = View.VISIBLE

            if (bitmap != null){
                val imageUri = saveBitmapToCache(bitmap)

                if (imageUri != null){
                    shareImage(imageUri)
                }else{
                    Toast.makeText(this, "Gambar memproses gambar untuk dibagikan", Toast.LENGTH_SHORT).show()
                }
            }else{
                Toast.makeText(this, "Gagal menangkap tampilan layar", Toast.LENGTH_SHORT).show()
            }
        }

        btnSelesai.setOnClickListener {
            finish()
        }

    }
}

private fun InvoiceActivity.shareImage(uri: Uri) {
    val intentShare = Intent(Intent.ACTION_SEND)
    intentShare.type = "image/png"
    intentShare.putExtra(Intent.EXTRA_STREAM, uri)
    intentShare.putExtra(Intent.EXTRA_SUBJECT, "LKS MART Invoice")
    intentShare.putExtra(Intent.EXTRA_TEXT, "Terima kasih telah berbelanja di LKS MART!")
    intentShare.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    startActivity(Intent.createChooser(intentShare, "Bagikan Invoice sebagai Gambar..."))
}

private fun InvoiceActivity.saveBitmapToCache(bitmap: Bitmap): Uri? {
    val imagesFolder = File(cacheDir, "images")
    var uri: Uri? = null
    try {
        imagesFolder.mkdirs()
        val file = File(imagesFolder, "invoice.png")

        val stream = FileOutputStream(file)
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
        stream.flush()
        stream.close()

        uri = FileProvider.getUriForFile(
            this,
            "com.example.lksmart1.fileprovider",
            file
        )
    } catch (e: IOException) {
        e.printStackTrace()
    }
    return uri
}

private fun InvoiceActivity.captureViewToBitmap(view: View): Bitmap? {
    val bitmap = createBitmap(view.width, view.height)
    val canvas = Canvas(bitmap)
    val bgDrawable = view.background
    if (bgDrawable != null) {
        bgDrawable.draw(canvas)
    } else {
        canvas.drawColor(android.graphics.Color.WHITE)
    }
    view.draw(canvas)
    return bitmap
}
