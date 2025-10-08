package com.psik.smartlaptop

data class Laptop(
    val id: Int,
    val nama: String,
    val harga: Int,
    val gambarResId: Int,
    val spesifikasi: Map<String, Int>,
    val cpu: String,
    val ram: String,
    val storage: String,
    val gpu: String,
    val display: String
)