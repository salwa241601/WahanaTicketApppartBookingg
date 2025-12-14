package com.example.wahanaticketapp.ui.wahana

data class Wahana(
    val id: Int,
    val nama: String,
    val harga: Int,
    val deskripsi: String? = null // tambahkan ini
)
