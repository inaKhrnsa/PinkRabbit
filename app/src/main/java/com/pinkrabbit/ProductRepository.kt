package com.pinkrabbit

// Berfungsi sebagai "gudang data" untuk produk, mensimulasikan database atau API.
object ProductRepository {

    // --- Data Produk (Versi Ringkas) ---
    private val products = listOf(
        Product(
            id = "facetology_sunscreen_01",
            name = "Facetology Triple Care Sunscreen",
            description = "Untuk kulit berjerawat dan berminyak SPF 40 PA+++ ",
            price = "Rp79.900",
            rating = "4.8",
            reviewCount = "(1.3K)",
            imageResId = R.drawable.facetology
        ),
        Product(
            id = "serum_eye_cream_01",
            name = "The Originote Serum Eye Cream",
            description = "Mencerahkan bagian mata yang gelap dan melindungi area mata dari  kerusakan akibat sinar matahari",
            price = "Rp63.000",
            rating = "4.9",
            reviewCount = "(200)",
            imageResId = R.drawable.eye_serum
        ),
        Product(
            id = "originote_moisturizer_gel_01",
            name = "The Originote Hyalucera Moisturizer Gel",
            description = "Mengunci hidrasi pada kulit sehingga kekencangan kulit terjaga",
            price = "Rp31.935",
            rating = "4.9",
            reviewCount = "(1.5K)",
            imageResId = R.drawable.mois
        ),
        Product(
            id = "glad2glow_clay_stick_01",
            name = "Glad2Glow Clay Stick & Face Mask",
            description = "Membersihkan dan menenangkan kulit yang berjerawat",
            price = "Rp40.417",
            rating = "4.8",
            reviewCount = "(10K)",
            imageResId = R.drawable.acne_clay
        ),
        Product(
            id = "low_ph_cleanser_01",
            name = "Low pH Gentle Care Cleanser",
            description = "Membersihkan kulit wajah dari debu dan kotoran",
            price = "Rp49.400",
            rating = "4.9",
            reviewCount = "(10K)",
            imageResId = R.drawable.cleanser
        ),
        Product(
            id = "peptide_lip_serum_01",
            name = "Peptide Brithening Lip Serum",
            description = "Mencerahkan bibir gelap, melembabkan, serta menghaluskan bibir",
            price = "Rp94.853",
            rating = "4.8",
            reviewCount = "(1.3K)",
            imageResId = R.drawable.lip_serum
        ),
        Product(
            id = "hanasui_serum_biru_01",
            name = "Hanasui Power Bright Serum",
            description = "Brightening Serum dengan Niacinamide & Hyaluron",
            price = "Rp32.000",
            rating = "4.8",
            reviewCount = "(800)",
            imageResId = R.drawable.hanasui
        ),
        Product(
            id = "g2g_cushion_01",
            name = "G2G Cushion",
            description = "Cushion ringan dengan hasil flawless natural",
            price = "Rp89.000",
            rating = "4.8",
            reviewCount = "(1.2K)",
            imageResId = R.drawable.cushion
        ),
        Product(
            id = "g2g_peeling_serum_merah_01",
            name = "G2G Peeling Serum",
            description = "Peeling serum AHA BHA untuk eksfoliasi",
            price = "Rp45.000",
            rating = "4.8",
            reviewCount = "(3.2K)",
            imageResId = R.drawable.ekspo
        ),
        Product(
            id = "wardah_glasting_lip_cream_01",
            name = "Wardah Glasting Lip Cream",
            description = "Lip cream glossy dengan hasil lembap dan ringan",
            price = "Rp69.000",
            rating = "4.8",
            reviewCount = "(1.5K)",
            imageResId = R.drawable.wardah
        )
    )

    // --- Data Produk (Versi Lengkap) ---
    private val productDetails = mapOf(
        "facetology_sunscreen_01" to ProductDetail(
            id = "facetology_sunscreen_01",
            title = "Facetology Sunscreen",
            fullName = "Facetology Triple Care Sunscreen For Acne & Oily Skin SPF 40 PA+++",
            price = "Rp79.900",
            rating = "4.8",
            reviewCount = "(1.3K)",
            imageResId = R.drawable.facetology,
            size = "40 ml",
            description = "Ukuran : 40ML\n\n Cocok untuk kulit berminyak, berjerawat, berpori dan kombinasi\n \n Peringatan\nHanya untuk pemakaian luar. Hindari kontak langsung dengan mata dan bilas \n sampai bersih dengan air. Jauhkan dari anak - anak",
            usage = "Waktu Penggunaan\n Pagi Hari \n\n Cara Pakai\n Tuangkan produk pada kedua ruas jari Usap dengan lembut ke seluruh wajah hingga blend in dan jangan dibilas\n Tunggu produk meresap ke dalam kulit dan mengering sebelum mengaplikasikan ke makeup"
        ),
        "serum_eye_cream_01" to ProductDetail(
            id = "serum_eye_cream_01",
            title = "Originote Eye Cream",
            fullName = "The Originote Serum Eye Cream",
            price = "Rp63.000",
            rating = "4.9",
            reviewCount = "(200)",
            imageResId = R.drawable.eye_serum,
            size = "15 ml",
            description = "Serum khusus area mata untuk membantu mencerahkan bagian mata yang gelap serta melindungi area mata dari paparan sinar matahari.",
            usage = "Gunakan secukupnya pada area bawah mata.\nTepuk lembut hingga meresap.\nGunakan pagi dan malam hari."
        ),
        "originote_moisturizer_gel_01" to ProductDetail(
            id = "originote_moisturizer_gel_01",
            title = "Originote Moisturizer",
            fullName = "The Originote Hyalucera Moisturizer Gel",
            price = "Rp31.935",
            rating = "4.9",
            reviewCount = "(1.5K)",
            imageResId = R.drawable.mois,
            size = "50 ml",
            description = "Moisturizer gel dengan kandungan Hyaluronic Acid dan Ceramide untuk mengunci hidrasi dan menjaga kekencangan kulit.",
            usage = "Aplikasikan pada wajah yang telah dibersihkan.\nGunakan pagi dan malam hari."
        ),
        "glad2glow_clay_stick_01" to ProductDetail(
            id = "glad2glow_clay_stick_01",
            title = "Glad2Glow Clay Stick",
            fullName = "Glad2Glow Clay Stick & Face Mask",
            price = "Rp40.417",
            rating = "4.8",
            reviewCount = "(10K)",
            imageResId = R.drawable.acne_clay,
            size = "40 gr",
            description = "Clay stick praktis untuk membantu membersihkan pori-pori dan menenangkan kulit yang berjerawat.",
            usage = "Oleskan pada wajah yang bersih.\nDiamkan 10–15 menit lalu bilas.\nGunakan 2–3 kali seminggu."
        ),
        "low_ph_cleanser_01" to ProductDetail(
            id = "low_ph_cleanser_01",
            title = "Low pH Cleanser",
            fullName = "Low pH Gentle Care Cleanser",
            price = "Rp49.400",
            rating = "4.9",
            reviewCount = "(10K)",
            imageResId = R.drawable.cleanser,
            size = "100 ml",
            description = "Pembersih wajah dengan pH seimbang yang membantu membersihkan debu dan kotoran tanpa membuat kulit kering.",
            usage = "Busakan secukupnya di tangan.\nPijat lembut pada wajah.\nBilas hingga bersih."
        ),
        "peptide_lip_serum_01" to ProductDetail(
            id = "peptide_lip_serum_01",
            title = "Peptide Lip Serum",
            fullName = "Peptide Brightening Lip Serum",
            price = "Rp94.853",
            rating = "4.8",
            reviewCount = "(1.3K)",
            imageResId = R.drawable.lip_serum,
            size = "5 ml",
            description = "Lip serum dengan kandungan peptide untuk membantu mencerahkan bibir gelap, melembapkan, dan menghaluskan bibir.",
            usage = "Aplikasikan pada bibir bersih.\nGunakan pagi dan malam hari."
        ),
        "hanasui_serum_biru_01" to ProductDetail(
            id = "hanasui_serum_biru_01",
            title = "Hanasui Serum",
            fullName = "Hanasui Power Bright Serum",
            price = "Rp32.000",
            rating = "4.8",
            reviewCount = "(800)",
            imageResId = R.drawable.hanasui,
            size = "20 ml",
            description = "Brightening serum dengan Niacinamide dan Hyaluron untuk membantu mencerahkan dan melembapkan kulit.",
            usage = "Teteskan 2–3 tetes ke wajah.\nRatakan dan tepuk lembut.\nGunakan pagi dan malam."
        ),
        "g2g_cushion_01" to ProductDetail(
            id = "g2g_cushion_01",
            title = "G2G Cushion",
            fullName = "G2G Cushion Flawless Natural Finish",
            price = "Rp89.000",
            rating = "4.8",
            reviewCount = "(1.2K)",
            imageResId = R.drawable.cushion,
            size = "15 gr",
            description = "Cushion ringan dengan hasil flawless natural untuk penggunaan sehari-hari.",
            usage = "Tap perlahan menggunakan puff.\nGunakan setelah skincare."
        ),
        "g2g_peeling_serum_merah_01" to ProductDetail(
            id = "g2g_peeling_serum_merah_01",
            title = "G2G Peeling Serum",
            fullName = "G2G AHA BHA Peeling Serum",
            price = "Rp45.000",
            rating = "4.8",
            reviewCount = "(3.2K)",
            imageResId = R.drawable.ekspo,
            size = "20 ml",
            description = "Peeling serum dengan AHA BHA untuk membantu eksfoliasi dan mengangkat sel kulit mati.",
            usage = "Gunakan malam hari.\nAplikasikan tipis dan bilas setelah 5–10 menit.\nGunakan 1–2 kali seminggu."
        ),
        "wardah_glasting_lip_cream_01" to ProductDetail(
            id = "wardah_glasting_lip_cream_01",
            title = "Wardah Lip Cream",
            fullName = "Wardah Glasting Lip Cream",
            price = "Rp69.000",
            rating = "4.8",
            reviewCount = "(1.5K)",
            imageResId = R.drawable.wardah,
            size = "4 gr",
            description = "Lip cream dengan hasil glossy yang lembap, ringan, dan nyaman digunakan sepanjang hari.",
            usage = "Aplikasikan langsung ke bibir.\nGunakan ulang sesuai kebutuhan."
        )
    )

    // --- Akses Data ---

    // Mengembalikan daftar semua produk (versi ringkas).
    fun getProducts(): List<Product> = products

    // Mencari dan mengembalikan detail lengkap produk berdasarkan ID.
    fun getProductDetail(id: String): ProductDetail? {
        return productDetails[id]
    }
}
