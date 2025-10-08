package com.psik.smartlaptop

// LaptopRekomendasi.kt
data class LaptopRekomendasi(
    val laptop: Laptop, // Objek laptop aslinya
    val persentase: Int  // Skor kecocokan dalam persen
)