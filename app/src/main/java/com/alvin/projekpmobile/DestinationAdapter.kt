package com.alvin.projekpmobile

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.alvin.projekpmobile.databinding.ItemDestinationBinding

class DestinationAdapter(
    private val items: List<Destination>,
    private val onClick: (Destination) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemDestinationBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Destination) {
            binding.tvTitle.text = item.name
            binding.tvLocation.text = item.location
            binding.tvPrice.text = item.type.capitalize()   // tampilkan jenis
            binding.ratingBar.rating = item.rating
            binding.ivPhoto.setImageResource(item.imageRes)

            binding.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemDestinationBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount() = items.size
}
