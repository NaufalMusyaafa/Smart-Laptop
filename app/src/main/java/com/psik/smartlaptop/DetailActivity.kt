package com.psik.smartlaptop

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_LAPTOP_ID = "extra_laptop_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgLaptop: ImageView = findViewById(R.id.imgDetailLaptop)
        val tvNama: TextView = findViewById(R.id.tvDetailNama)
        val tvHarga: TextView = findViewById(R.id.tvDetailHarga)
        val tvCpu: TextView = findViewById(R.id.tvDetailCpu)
        val tvRam: TextView = findViewById(R.id.tvDetailRam)
        val tvStorage: TextView = findViewById(R.id.tvDetailStorage)
        val tvGpu: TextView = findViewById(R.id.tvDetailGpu)
        val tvDisplay: TextView = findViewById(R.id.tvDetailDisplay)

        val laptopId = intent.getIntExtra(EXTRA_LAPTOP_ID, -1)
        val laptop = LaptopData.listLaptop.find { it.id == laptopId }

        laptop?.let {
            imgLaptop.setImageResource(it.gambarResId)
            tvNama.text = it.nama
            val formattedHarga = NumberFormat.getCurrencyInstance(Locale("in", "ID")).format(it.harga)
            tvHarga.text = formattedHarga.replace(",00", "")
            tvCpu.text = "CPU: ${it.cpu}"
            tvRam.text = "RAM: ${it.ram}"
            tvStorage.text = "Storage: ${it.storage}"
            tvGpu.text = "GPU: ${it.gpu}"
            tvDisplay.text = "Display: ${it.display}"
        }
    }
}