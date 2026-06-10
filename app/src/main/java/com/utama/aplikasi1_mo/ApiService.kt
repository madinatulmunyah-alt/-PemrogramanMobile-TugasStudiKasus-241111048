package com.utama.aplikasi1_mo

import retrofit2.http.GET
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface ApiService {
    @GET("get_barang.php") // Ini memanggil file PHP yang kamu buat di htdocs
    suspend fun getDaftarBarang(): List<Barang>
}

object ApiClient {
    // Menggunakan IP 10.0.2.2 karena emulator Android membaca localhost laptop lewat IP ini
    private const val BASE_URL = "http://192.168.1.62/api_toko/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}