package com.utama.aplikasi1_mo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class BarangAdapter(
    private val listBarang: List<Barang>,
    private val onItemClick: (Barang) -> Unit
) : RecyclerView.Adapter<BarangAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaBarang)
        val tvKategori: TextView = view.findViewById(R.id.tvKategoriBarang)
        val tvStok: TextView = view.findViewById(R.id.tvStokBarang)
        val tvHarga: TextView = view.findViewById(R.id.tvHargaBarang)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_barang, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val barang = listBarang[position]
        holder.tvNama.text = barang.nama_barang
        holder.tvKategori.text = barang.kategori
        holder.tvStok.text = "Stok: ${barang.stok}"
        
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        holder.tvHarga.text = formatRupiah.format(barang.harga.toDouble())

        holder.itemView.setOnClickListener {
            onItemClick(barang)
        }
    }

    override fun getItemCount() = listBarang.size
}