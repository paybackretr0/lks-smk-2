package com.lkssmk.sipustaka.api.respons

import com.google.gson.annotations.SerializedName

data class KategoriRespons(

	@field:SerializedName("data")
	val data: List<DataItem?>? = null,

	@field:SerializedName("success")
	val success: Boolean? = null
)

data class DataItem(

	@field:SerializedName("id_Kategori")
	val idKategori: String? = null,

	@field:SerializedName("Nama_Kategori")
	val namaKategori: String? = null
)
