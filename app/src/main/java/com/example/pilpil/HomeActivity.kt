package com.example.pilpil

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnMap = findViewById<Button>(R.id.btnMap)
        val btnCamera = findViewById<Button>(R.id.btnCamera)
        val btnShareText = findViewById<Button>(R.id.btnShareText)
        val btnNews = findViewById<Button>(R.id.btnNews)
        val btnDaftarMenu = findViewById<Button>(R.id.btnDaftarMenu)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnMap.setOnClickListener {
            val mapIntent = Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=USTJ"))
            try {
                startActivity(mapIntent)
            } catch (e: Exception) {
                val webMapIntent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/?api=1&query=USTJ")
                )
                startActivity(webMapIntent)
            }
        }

        btnCamera.setOnClickListener {
            val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            try {
                startActivity(cameraIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Camera tidak bisa dibuka", Toast.LENGTH_SHORT).show()
            }
        }

        btnShareText.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Halo, ini pesan dari aplikasi Pilpil")
            }
            startActivity(Intent.createChooser(shareIntent, "Kirim teks dengan"))
        }

        btnNews.setOnClickListener {
            val newsIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.detik.com/")
            )
            try {
                startActivity(newsIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Browser tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }

        btnDaftarMenu.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }

        btnLogout.setOnClickListener {
            com.google.firebase.auth.FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}