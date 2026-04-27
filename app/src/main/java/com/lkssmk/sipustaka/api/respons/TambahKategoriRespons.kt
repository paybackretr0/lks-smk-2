package com.lkssmk.sipustaka.api.respons

import com.google.gson.annotations.SerializedName

data class TambahKategoriRespons(

	@field:SerializedName("data")
	val data: Data? = null,

	@field:SerializedName("success")
	val success: Boolean? = null
)

data class Data(

	@field:SerializedName("nama")
	val nama: String? = null,

	@field:SerializedName("id")
	val id: String? = null
)
