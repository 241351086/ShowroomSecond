package com.project.showroomsecond

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AboutActivity : AppCompatActivity() {

    private lateinit var rvAnggota: RecyclerView
    private val list = ArrayList<Anggota>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        supportActionBar?.title = "About"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        rvAnggota = findViewById(R.id.rv_anggota)
        rvAnggota.setHasFixedSize(true)

        list.addAll(getListAnggota())
        showRecyclerList()
    }

    private fun getListAnggota(): ArrayList<Anggota> {
        val dataName = resources.getStringArray(R.array.data_name_mahasiswa)
        val dataDescription = resources.getStringArray(R.array.data_description_mahasiswa)
        val dataPhoto = resources.obtainTypedArray(R.array.data_photo_mahasiswa)
        val listAnggota = ArrayList<Anggota>()

        for (i in dataName.indices) {
            val anggota = Anggota(
                dataName[i],
                dataDescription[i],
                dataPhoto.getResourceId(i, -1)
            )
            listAnggota.add(anggota)
        }
        dataPhoto.recycle()
        return listAnggota
    }

    private fun showRecyclerList() {
        rvAnggota.layoutManager = LinearLayoutManager(this)
        val listAnggotaAdapter = ListAnggotaAdapter(list)
        rvAnggota.adapter = listAnggotaAdapter
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
