package com.pinkrabbit

// Model data untuk detail produk (versi lengkap).
data class ProductDetail(
    val id: String,
    val title: String,
    val fullName: String,
    val price: String,
    val rating: String,
    val reviewCount: String,
    val imageResId: Int,
    val size: String,
    val description: String,
    val usage: String
)
