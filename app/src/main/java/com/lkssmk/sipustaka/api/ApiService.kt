package com.lkssmk.sipustaka.api

import com.lkssmk.sipustaka.api.respons.KategoriRespons
import com.lkssmk.sipustaka.api.respons.TambahKategoriRespons
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("kategori")
    suspend fun getKategori() : Response<KategoriRespons>

    @FormUrlEncoded
    @POST("kategori")
    suspend fun tambahKategori(
        @Field("idKategori") idKategori: String,
        @Field("namaKategori") namaKategori: String)
    : Response<TambahKategoriRespons>
}