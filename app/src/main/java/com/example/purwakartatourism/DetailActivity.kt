package com.example.purwakartatourism

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {

    // Deklarasi variabel global agar bisa diakses fungsi shareTourism()
    private var tourism: Tourism? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Set Toolbar agar muncul tombol back dan menu
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // 1. Ambil data dari Intent
        tourism = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("EXTRA_TOURISM", Tourism::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Tourism>("EXTRA_TOURISM")
        }

        // 2. Hubungkan data ke UI jika data tidak null
        tourism?.let { data ->
            supportActionBar?.title = data.name

            findViewById<ImageView>(R.id.iv_detail_photo).setImageResource(data.photo)
            findViewById<TextView>(R.id.tv_detail_name).text = data.name
            findViewById<TextView>(R.id.tv_detail_description).text = data.description

            val btnMaps = findViewById<Button>(R.id.btn_maps)
            btnMaps.setOnClickListener {
                val mapIntent = Intent(Intent.ACTION_VIEW, Uri.parse(data.mapsLink))
                startActivity(mapIntent)
            }
        }

        // 3. Atur Insets agar konten tidak tertutup status bar atau navigasi bar
        val mainLayout = findViewById<View>(R.id.main_detail)
        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // Menampilkan Menu Share
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return super.onCreateOptionsMenu(menu)
    }

    // Menangani klik pada tombol Back dan Share
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            R.id.action_share -> {
                shareTourism()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun shareTourism() {
        tourism?.let {
            val shareText = "Ayo kunjungi ${it.name} di Purwakarta!\n\n${it.description}"
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, it.name)
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(shareIntent, "Bagikan via"))
        }
    }
}