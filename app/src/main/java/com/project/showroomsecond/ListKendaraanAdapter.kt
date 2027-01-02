package com.project.showroomsecond

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.project.showroomsecond.databinding.ItemRowKendaraanBinding

class ListKendaraanAdapter(private val listKendaraan: ArrayList<Kendaraan>) :
    RecyclerView.Adapter<ListKendaraanAdapter.ListViewHolder>() {

    private var onItemClickCallback: OnItemClickCallback? = null

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Kendaraan)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemRowKendaraanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (name, description, photo) = listKendaraan[position]
        holder.binding.imgItemPhoto.setImageResource(photo)
        holder.binding.tvItemName.text = name
        holder.binding.tvItemDescription.text = description
        holder.itemView.setOnClickListener {
            onItemClickCallback?.onItemClicked(listKendaraan[holder.bindingAdapterPosition])
        }
    }

    override fun getItemCount(): Int = listKendaraan.size

    class ListViewHolder(var binding: ItemRowKendaraanBinding) :
        RecyclerView.ViewHolder(binding.root)
}
