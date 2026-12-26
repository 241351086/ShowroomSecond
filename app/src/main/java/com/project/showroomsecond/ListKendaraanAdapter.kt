package com.project.showroomsecond

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ListKendaraanAdapter(private val listKendaraan: ArrayList<Kendaraan>) :
    RecyclerView.Adapter<ListKendaraanAdapter.ListViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_row_kendaraan, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val kendaraan = listKendaraan[position]
        holder.imgPhoto.setImageResource(kendaraan.photo)
        holder.tvName.text = kendaraan.name
        holder.tvDescription.text = kendaraan.description
    }

    override fun getItemCount(): Int = listKendaraan.size

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_item_photo)
        val tvName: TextView = itemView.findViewById(R.id.tv_item_name)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_item_description)
    }
}
