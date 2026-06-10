package com.utama.aplikasi1_mo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val nama = intent.getStringExtra("NAMA")
        val kategori = intent.getStringExtra("KATEGORI")
        val stok = intent.getIntExtra("STOK", 0)
        val harga = intent.getIntExtra("HARGA", 0)
        val deskripsi = intent.getStringExtra("DESKRIPSI")

        findViewById<TextView>(R.id.tvDetailNama).text = nama
        findViewById<TextView>(R.id.tvDetailKategori).text = "Kategori: $kategori"
        findViewById<TextView>(R.id.tvDetailStok).text = "Stok: $stok"
        findViewById<TextView>(R.id.tvDetailDeskripsi).text = deskripsi

        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        findViewById<TextView>(R.id.tvDetailHarga).text = formatRupiah.format(harga)
        
        supportActionBar?.title = "Detail Barang"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}