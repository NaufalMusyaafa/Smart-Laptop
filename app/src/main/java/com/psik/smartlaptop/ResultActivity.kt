package com.psik.smartlaptop

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val kebutuhan = intent.getStringExtra("KEBUTUHAN") ?: ""
        val budget = intent.getIntExtra("BUDGET", 0)
        val perluBaterai = intent.getBooleanExtra("BATERAI", false)
        val perluRingan = intent.getBooleanExtra("RINGAN", false)
        val perluLayar = intent.getBooleanExtra("LAYAR", false)

        val rekomendasi = cariRekomendasi(kebutuhan, budget, perluBaterai, perluRingan, perluLayar)

        val rvLaptops: RecyclerView = findViewById(R.id.rvLaptops)
        rvLaptops.layoutManager = LinearLayoutManager(this)
        rvLaptops.adapter = LaptopAdapter(rekomendasi)
    }

    private fun cariRekomendasi(
        kebutuhan: String,
        budget: Int,
        perluBaterai: Boolean,
        perluRingan: Boolean,
        perluLayar: Boolean
    ): List<LaptopRekomendasi> {
        var skorMaksimal = 0
        val bobotKebutuhanUtama = 5

        skorMaksimal += 5 * bobotKebutuhanUtama
        if (perluBaterai) skorMaksimal += 5
        if (perluRingan) skorMaksimal += 5
        if (perluLayar) skorMaksimal += 5

        val semuaLaptop = LaptopData.listLaptop
        val laptopSesuaiBudget = semuaLaptop.filter { it.harga <= budget }

        val laptopDenganSkor = laptopSesuaiBudget.map { laptop ->
            var skorLaptop = 0
            skorLaptop += (laptop.spesifikasi[kebutuhan] ?: 0) * bobotKebutuhanUtama
            if (perluBaterai) skorLaptop += laptop.spesifikasi["baterai"] ?: 0
            if (perluRingan) skorLaptop += laptop.spesifikasi["ringan"] ?: 0
            if (perluLayar) skorLaptop += laptop.spesifikasi["layar"] ?: 0

            val persentase = if (skorMaksimal > 0) {
                (skorLaptop.toDouble() / skorMaksimal * 100).toInt()
            } else {
                0
            }
            LaptopRekomendasi(laptop, persentase)
        }

        return laptopDenganSkor.sortedByDescending { it.persentase }
    }
}