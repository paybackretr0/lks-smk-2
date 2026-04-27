package com.lkssmk.sipustaka.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.lkssmk.sipustaka.api.ApiConfig
import com.lkssmk.sipustaka.api.respons.DataItem
import kotlinx.coroutines.launch

class KategoriViewModel(application: Application) : AndroidViewModel(application) {

    var kategoriList = mutableStateListOf<DataItem>()
        private set

    var isLoading by mutableStateOf(false)
        private set

    init {
        getKategori()
    }

    fun getKategori() {
        viewModelScope.launch {
            isLoading = true

            try {
                val apiService = ApiConfig.createApiService(getApplication())
                val response = apiService.getKategori()

                if (response.isSuccessful) {
                    val result = response.body()
                    kategoriList.clear()
                    result?.data?.filterNotNull()?.let { kategoriList.addAll(it) }
                } else {
                    Log.e("KategoriViewModel", "HTTP ${response.code()} - ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                Log.e("KategoriViewModel", "Request failed", e)
                e.printStackTrace()
            }

            isLoading = false
        }
    }
    fun tambahKategori(
        idKategori: String,
        namaKategori: String
    ) {
        viewModelScope.launch {
            isLoading = true

            try {
                val apiService = ApiConfig.createApiService(getApplication())

                val response = apiService.tambahKategori(
                    idKategori = idKategori,
                    namaKategori = namaKategori
                )

                if (response.isSuccessful) {
                    Log.d("KategoriViewModel", "Berhasil tambah kategori")
                    getKategori()
                } else {
                    Log.e(
                        "KategoriViewModel",
                        "HTTP ${response.code()} - ${response.errorBody()?.string()}"
                    )
                }

            } catch (e: Exception) {
                Log.e("KategoriViewModel", "Tambah kategori gagal", e)
            }

            isLoading = false
        }
    }
}