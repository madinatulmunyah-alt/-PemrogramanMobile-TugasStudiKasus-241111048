package com.utama.aplikasi1_mo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var rvBarang: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvBarang = findViewById(R.id.rvBarang)
        progressBar = findViewById(R.id.progressBar)
        
        rvBarang.layoutManager = LinearLayoutManager(this)

        // Tampilkan loading saat mulai mengambil data
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = ApiClient.instance.getDaftarBarang()
                
                rvBarang.adapter = BarangAdapter(response) { barangSelected ->
                    val intent = Intent(this@MainActivity, DetailActivity::class.java).apply {
                        putExtra("NAMA", barangSelected.nama_barang)
                        putExtra("KATEGORI", barangSelected.kategori)
                        putExtra("STOK", barangSelected.stok)
                        putExtra("HARGA", barangSelected.harga)
                        putExtra("DESKRIPSI", barangSelected.deskripsi)
                    }
                    startActivity(intent)
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Gagal memuat data: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                // Sembunyikan loading setelah data selesai dimuat atau jika terjadi error
                progressBar.visibility = View.GONE
            }
        }
    }
}