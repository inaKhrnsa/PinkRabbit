package com.pinkrabbit

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter
    private lateinit var allProducts: List<Product>

    // --- Lifecycle ---
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        allProducts = ProductRepository.getProducts()

        setupRecyclerView()
        setupSearchInput()
    }

    // --- UI Setup ---

    // Mengatur RecyclerView dan adapter-nya.
    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.search_results_recyclerview)
        adapter = ProductAdapter(allProducts) { product ->
            // Saat item diklik, buka ProductDetailActivity dengan mengirim ID produk.
            val intent = Intent(this, ProductDetailActivity::class.java).apply {
                putExtra("PRODUCT_ID", product.id)
            }
            startActivity(intent)
        }
        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.adapter = adapter
    }

    // Mengatur input pencarian dan keyboard.
    private fun setupSearchInput() {
        val searchEditText = findViewById<EditText>(R.id.search_edit_text)
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager

        // Fokus otomatis dan tampilkan keyboard.
        searchEditText.requestFocus()
        imm.showSoftInput(searchEditText, InputMethodManager.SHOW_IMPLICIT)

        // Tangani aksi saat tombol "Search" di keyboard ditekan.
        searchEditText.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val searchQuery = v.text.toString()
                imm.hideSoftInputFromWindow(v.windowToken, 0) // Sembunyikan keyboard.
                performSearch(searchQuery)
                true
            } else {
                false
            }
        }
    }

    // --- Search Logic ---

    // Melakukan filter pada daftar produk berdasarkan query.
    private fun performSearch(query: String) {
        val filteredList = if (query.isNotEmpty()) {
            allProducts.filter {
                it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true)
            }
        } else {
            allProducts // Jika query kosong, tampilkan semua produk.
        }
        adapter.updateData(filteredList)
    }
}
