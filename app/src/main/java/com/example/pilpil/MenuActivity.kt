package com.example.pilpil

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : AppCompatActivity() {

    private lateinit var rvMenu: RecyclerView
    private lateinit var listKontak: ArrayList<ItemMenu>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val toolbar = findViewById<Toolbar>(R.id.toolbarMenu)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Recycle View Kontak"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        rvMenu = findViewById(R.id.rvMenu)
        rvMenu.setHasFixedSize(true)
        rvMenu.layoutManager = LinearLayoutManager(this)

        listKontak = arrayListOf(
            ItemMenu("Andi Saputra", "081234567001", "Jl. Perumnas 1, Jayapura"),
            ItemMenu("Budi Hartono", "081234567002", "Jl. Perumnas 2, Jayapura"),
            ItemMenu("Citra Lestari", "081234567003", "Gang ABC Abepura"),
            ItemMenu("Dewi Anggraini", "081234567004", "751 Sentani"),
            ItemMenu("Eko Pratama", "081234567005", "Jl. Kampung Toladan, Sentani"),
            ItemMenu("Fitri Wulandari", "081234567006", "Perumnas 1 Waena"),
            ItemMenu("Galih Ramadhan", "081234567007", "Asrama Pulu"),
            ItemMenu("Hani Oktavia", "081234567008", "Perumas 3"),
            ItemMenu("Indra Kurniawan", "081234567009", "Gang AHo 13"),
            ItemMenu("Joko Susanto", "081234567010", "Belakang USTJ")
        )

        val adapter = MenuAdapter(listKontak)
        rvMenu.adapter = adapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.top_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            R.id.menuSetting -> {
                Toast.makeText(this, "Menu Setting dipilih", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menuHelp -> {
                Toast.makeText(this, "Menu Help dipilih", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menuAbout -> {
                Toast.makeText(this, "Menu About dipilih", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}