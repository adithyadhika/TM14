package com.example.a1_mo

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class ItemModel(
    @SerializedName("id") val id: Int,
    @SerializedName("nama_barang") val name: String,
    @SerializedName("kategori") val category: String,
    @SerializedName("stok") val stock: Int,
    @SerializedName("harga") val price: Int,
    @SerializedName("deskripsi") val description: String
) : Parcelable