package com.pinkrabbit

// Model data untuk produk (versi ringkas).
data class Product(
    val id: String,
    val name : String,
    val description: String,
    val price: String,
    val rating: String,
    val reviewCount: String,
    val imageResId: Int
)
