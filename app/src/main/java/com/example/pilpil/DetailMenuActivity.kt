package com.example.pilpil

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_menu)

        val tvDetailNama = findViewById<TextView>(R.id.tvDetailNama)
        val tvDetailNomor = findViewById<TextView>(R.id.tvDetailNomor)
        val tvDetailAlamat = findViewById<TextView>(R.id.tvDetailAlamat)

        val nama = intent.getStringExtra("nama")
        val nomor = intent.getStringExtra("nomor")
        val alamat = intent.getStringExtra("alamat")

        tvDetailNama.text = nama
        tvDetailNomor.text = nomor
        tvDetailAlamat.text = alamat
    }
}