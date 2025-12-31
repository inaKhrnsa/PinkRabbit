package com.pinkrabbit

import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adapter untuk menampilkan daftar produk di RecyclerView.
class ProductAdapter(
    private var productList: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    // ViewHolder untuk setiap item produk.
    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.product_image)
        val name: TextView = view.findViewById(R.id.product_name)
        val desc: TextView = view.findViewById(R.id.product_description)
        val price: TextView = view.findViewById(R.id.product_price)
        val rating: TextView = view.findViewById(R.id.product_rating_text)
    }

    // Membuat ViewHolder baru.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_search, parent, false)
        return ProductViewHolder(view)
    }

    // Mengikat data produk ke ViewHolder.
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        holder.image.setImageResource(product.imageResId)
        holder.name.text = product.name
        holder.desc.text = product.description
        holder.price.text = product.price

        // Atur warna teks untuk rating dan jumlah review.
        val ratingText = product.rating
        val reviewText = " ${product.reviewCount}"
        val spannable = SpannableString(ratingText + reviewText)
        spannable.setSpan(ForegroundColorSpan(Color.BLACK), 0, ratingText.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannable.setSpan(ForegroundColorSpan(Color.DKGRAY), ratingText.length, spannable.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        holder.rating.text = spannable

        holder.itemView.setOnClickListener {
            onItemClick(product)
        }
    }

    // Mengembalikan jumlah total item.
    override fun getItemCount() = productList.size

    // Memperbarui daftar produk dan me-refresh adapter.
    fun updateData(newList: List<Product>) {
        productList = newList
        notifyDataSetChanged()
    }
}
