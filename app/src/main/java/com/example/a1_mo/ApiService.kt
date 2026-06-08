package com.example.a1_mo

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("barang.php")
    suspend fun getItems(): BaseResponse<List<ItemModel>>

    @GET("barang.php")
    suspend fun getItemDetail(@Query("id") itemId: Int): BaseResponse<ItemModel>
}