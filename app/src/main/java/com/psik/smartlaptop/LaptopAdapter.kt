package com.psik.smartlaptop

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class LaptopAdapter(private val rekomendasiList: List<LaptopRekomendasi>) :
    RecyclerView.Adapter<LaptopAdapter.LaptopViewHolder>() {

    class LaptopViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgLaptop: ImageView = itemView.findViewById(R.id.imgLaptop)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvPercentage: TextView = itemView.findViewById(R.id.tvPercentage)
        val tvSpec: TextView = itemView.findViewById(R.id.tvSpec)
        val btnDetail: Button = itemView.findViewById(R.id.btnDetail)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LaptopViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_laptop, parent, false)
        return LaptopViewHolder(view)
    }

    override fun onBindViewHolder(holder: LaptopViewHolder, position: Int) {
        val rekomendasi = rekomendasiList[position]
        val laptop = rekomendasi.laptop

        holder.imgLaptop.setImageResource(laptop.gambarResId)
        holder.tvName.text = laptop.nama
        holder.tvPercentage.text = "${rekomendasi.persentase}%"
        holder.tvSpec.text = "Harga: Rp ${"%,d".format(laptop.harga)}"

        holder.btnDetail.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java).apply {
                // Kirim ID laptop yang di-klik ke DetailActivity
                putExtra(DetailActivity.EXTRA_LAPTOP_ID, laptop.id)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = rekomendasiList.size
}