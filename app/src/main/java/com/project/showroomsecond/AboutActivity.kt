package com.project.showroomsecond

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        supportActionBar?.title = "About"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val imgPhoto = findViewById<ImageView>(R.id.imgPhoto)
        val tvName = findViewById<TextView>(R.id.tvName)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)

        // Data anggota kelompok
        imgPhoto.setImageResource(R.drawable.anggota1)
        tvName.text = "Dzaky Zain Aidil Fitrah"
        tvDescription.text ="241351131 | Pagi B"
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}