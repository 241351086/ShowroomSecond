package com.project.showroomsecond

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ListAnggotaAdapter(private val listAnggota: ArrayList<Anggota>) :
    RecyclerView.Adapter<ListAnggotaAdapter.ListViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_row_anggota, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val anggota = listAnggota[position]
        holder.imgPhoto.setImageResource(anggota.photo)
        holder.tvName.text = anggota.name
        holder.tvDescription.text = anggota.description
    }

    override fun getItemCount(): Int = listAnggota.size

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.item_photo_anggota)
        val tvName: TextView = itemView.findViewById(R.id.tv_anggota_name)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_anggota_description)
    }
}
