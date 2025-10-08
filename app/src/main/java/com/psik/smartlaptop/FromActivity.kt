package com.psik.smartlaptop

import android.content.Intent
import android.os.Bundle
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import java.text.NumberFormat
import java.util.Locale

class FormActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        val rgKebutuhan: RadioGroup = findViewById(R.id.rgKebutuhan)
        val seekBarBudget: SeekBar = findViewById(R.id.seekBarBudget)
        val tvBudgetDisplay: TextView = findViewById(R.id.tvBudgetDisplay)
        val cbBaterai: CheckBox = findViewById(R.id.cbBaterai)
        val cbRingan: CheckBox = findViewById(R.id.cbRingan)
        val cbLayar: CheckBox = findViewById(R.id.cbLayar)
        val btnTampilkan: MaterialButton = findViewById(R.id.btnTampilkan)

        // Atur nilai awal TextView saat activity pertama kali dibuka
        updateBudgetText(seekBarBudget.progress, tvBudgetDisplay)

        // Pasang Listener pada SeekBar
        seekBarBudget.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // Panggil fungsi untuk update teks setiap kali bar digeser
                updateBudgetText(progress, tvBudgetDisplay)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
                // Tidak perlu diubah
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                // Tidak perlu diubah
            }
        })

        btnTampilkan.setOnClickListener {
            val selectedKebutuhanId = rgKebutuhan.checkedRadioButtonId
            val kebutuhan = when (selectedKebutuhanId) {
                R.id.rbGaming -> "gaming"
                R.id.rbDesainGrafis -> "desain"
                R.id.rbEditingVideo -> "video"
                R.id.rbProgramming -> "programming"
                R.id.rbKantoran -> "kantoran"
                else -> ""
            }

            val budget = (seekBarBudget.progress * 1000000) + 3000000
            val inginBateraiAwet = cbBaterai.isChecked
            val inginRingan = cbRingan.isChecked
            val inginLayarBesar = cbLayar.isChecked

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("KEBUTUHAN", kebutuhan)
                putExtra("BUDGET", budget)
                putExtra("BATERAI", inginBateraiAwet)
                putExtra("RINGAN", inginRingan)
                putExtra("LAYAR", inginLayarBesar)
            }
            startActivity(intent)
        }
    }

    // Fungsi baru untuk memformat dan menampilkan teks budget
    private fun updateBudgetText(progress: Int, textView: TextView) {
        val budget = (progress * 1000000) + 3000000
        // Format angka menjadi format mata uang Rupiah
        val formattedBudget = NumberFormat.getCurrencyInstance(Locale("in", "ID")).format(budget)
        // Hapus ,00 di akhir agar tampilan lebih bersih
        textView.text = "Budget: ${formattedBudget.replace(",00", "")}"
    }
}