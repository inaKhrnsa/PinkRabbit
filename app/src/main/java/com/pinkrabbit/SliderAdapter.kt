package com.pinkrabbit

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

// Adapter untuk menampilkan gambar di banner slider.
class SliderAdapter(private val imageList: List<Int>) :
    RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {

    // ViewHolder untuk setiap item gambar slider.
    class SliderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.image_view_slider)
    }

    // Membuat ViewHolder baru.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.slider_item, parent, false)
        return SliderViewHolder(view)
    }

    // Mengikat data gambar ke ViewHolder.
    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
        holder.imageView.setImageResource(imageList[position])
    }

    // Mengembalikan jumlah total gambar.
    override fun getItemCount(): Int {
        return imageList.size
    }
}
