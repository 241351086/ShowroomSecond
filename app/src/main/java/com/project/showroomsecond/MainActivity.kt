package com.project.showroomsecond

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    private lateinit var rvKendaraan: RecyclerView
    private val list = ArrayList<Kendaraan>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvKendaraan = findViewById(R.id.rv_kendaraan)
        rvKendaraan.setHasFixedSize(true)

        list.addAll(getListKendaraan())
        showRecyclerList()

        // Menambahkan button About ke dalam halaman MainActivity
        val btnAbout: Button = findViewById(R.id.btn_about_activity)
        btnAbout.setOnClickListener(View.OnClickListener {
            val intent = Intent(this@MainActivity, AboutActivity::class.java)
            startActivity(intent)
        })
    }

    private fun getListKendaraan(): ArrayList<Kendaraan> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)
        val listKendaraan = ArrayList<Kendaraan>()
        for (i in dataName.indices) {
            val kendaraan = Kendaraan(dataName[i], dataDescription[i],
                dataPhoto.getResourceId(i, -1))
            listKendaraan.add(kendaraan)
        }
        dataPhoto.recycle()
        return listKendaraan
    }

    private fun showRecyclerList() {
        rvKendaraan.layoutManager = LinearLayoutManager(this)
        val listKendaraanAdapter = ListKendaraanAdapter(list)
        rvKendaraan.adapter = listKendaraanAdapter
    }
}
