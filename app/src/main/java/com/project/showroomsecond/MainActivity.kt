package com.project.showroomsecond

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.project.showroomsecond.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val list = ArrayList<Kendaraan>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvKendaraan.setHasFixedSize(true)

        list.addAll(getListKendaraan())
        showRecyclerList()
    }

    private fun getListKendaraan(): ArrayList<Kendaraan> {
        val dataName = resources.getStringArray(R.array.data_name)
        val dataDescription = resources.getStringArray(R.array.data_description)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo)
        val listKendaraan = ArrayList<Kendaraan>()
        for (i in dataName.indices) {
            val kendaraan = Kendaraan(
                dataName[i],
                dataDescription[i],
                dataPhoto.getResourceId(i, -1)
            )
            listKendaraan.add(kendaraan)
        }
        dataPhoto.recycle()
        return listKendaraan
    }

    private fun showRecyclerList() {
        binding.rvKendaraan.layoutManager = LinearLayoutManager(this)
        val listKendaraanAdapter = ListKendaraanAdapter(list)
        binding.rvKendaraan.adapter = listKendaraanAdapter

        listKendaraanAdapter.setOnItemClickCallback(object : ListKendaraanAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Kendaraan) {
                showSelectedKendaraan(data)
            }
        })
    }

    private fun showSelectedKendaraan(kendaraan: Kendaraan) {
        Toast.makeText(this, "Kamu memilih " + kendaraan.name, Toast.LENGTH_SHORT).show()
    }
}
