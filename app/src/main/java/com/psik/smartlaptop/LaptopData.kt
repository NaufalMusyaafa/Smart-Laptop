package com.psik.smartlaptop

object LaptopData {
    val listLaptop: List<Laptop> = listOf(
        Laptop(
            id = 1,
            nama = "Asus ROG Strix G15",
            harga = 25000000,
            gambarResId = R.drawable.laptop_asus,
            spesifikasi = mapOf("gaming" to 5, "desain" to 4, "video" to 4, "programming" to 4, "kantoran" to 2, "baterai" to 2, "ringan" to 2, "layar" to 4),
            cpu = "AMD Ryzen 9 5900HX",
            ram = "16GB DDR4",
            storage = "1TB M.2 NVMe PCIe 3.0 SSD",
            gpu = "NVIDIA GeForce RTX 3070",
            display = "15.6-inch FHD (1920 x 1080) 300Hz"
        ),
        Laptop(
            id = 2,
            nama = "Acer Swift 3",
            harga = 12000000,
            gambarResId = R.drawable.laptop_acer,
            spesifikasi = mapOf("gaming" to 2, "desain" to 3, "video" to 2, "programming" to 4, "kantoran" to 5, "baterai" to 5, "ringan" to 5, "layar" to 3),
            cpu = "Intel Core i5-1135G7",
            ram = "16GB LPDDR4X",
            storage = "512GB PCIe Gen3 NVMe SSD",
            gpu = "Intel Iris Xe Graphics",
            display = "14-inch FHD (1920 x 1080) IPS"
        )
        // ... update laptop lainnya dengan data yang sama
    )
}