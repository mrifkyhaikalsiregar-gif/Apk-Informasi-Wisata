package com.example.purwakartatourism

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var rvTourism: RecyclerView
    private val list = ArrayList<Tourism>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        rvTourism = findViewById(R.id.rv_tourism)
        rvTourism.setHasFixedSize(true)

        list.addAll(getListTourism())
        showRecyclerList()

        val mainLayout = findViewById< View>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.about_page -> { // ID ini harus sama dengan yang di menu_main.xml
                val intent = Intent(this@MainActivity, AboutActivity::class.java)
                startActivity(intent)
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun getListTourism(): ArrayList<Tourism> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)
        val dataLocation = resources.getStringArray(R.array.data_location)
        val dataMapsLink = resources.getStringArray(R.array.data_maps_link)
        val listTourism = ArrayList<Tourism>()
        for (i in dataName.indices) {
            val tourism = Tourism(
                dataName[i],
                dataDescription[i],
                dataPhoto.getResourceId(i, -1), // Variabel dataPhoto dipanggil di sini
                dataLocation[i],
                dataMapsLink[i]
            )
            listTourism.add(tourism)
        }

        dataPhoto.recycle()
        return listTourism
    }


    private fun showRecyclerList() {
        rvTourism.layoutManager = LinearLayoutManager(this)
        val listTourismAdapter = ListTourismAdapter(list)
        rvTourism.adapter = listTourismAdapter

        listTourismAdapter.setOnItemClickCallback(object : ListTourismAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Tourism) {
                val intent = Intent(this@MainActivity, DetailActivity::class.java)
                intent.putExtra("EXTRA_TOURISM", data)
                startActivity(intent)
            }
        })
    }

}