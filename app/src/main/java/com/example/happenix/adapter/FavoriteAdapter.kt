package com.example.happenix.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.happenix.R
import com.example.happenix.data.local.entity.EventEntity
import com.example.happenix.databinding.ItemFavoriteBinding

class FavoriteAdapter(
    private val onClick: (EventEntity) -> Unit,
    private val onFavoriteClick: (EventEntity) -> Unit
) : ListAdapter<EventEntity, FavoriteAdapter.ViewHolder>(DIFF_CALLBACK) {

    class ViewHolder(val binding: ItemFavoriteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: EventEntity) {
            binding.tvTitle.text = item.name
            binding.tvOwnerName.text = item.ownerName
            binding.tvSummary.text = item.summary

            Glide.with(binding.root.context)
                .load(item.imageLogo)
                .into(binding.ivLogo)

            binding.ivFavorite.setImageResource(R.drawable.ic_favorite_red)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = getItem(position)
        holder.bind(event)

        holder.binding.root.setOnClickListener {
            onClick(event)
        }

        holder.binding.ivFavorite.setOnClickListener {
            onFavoriteClick(event)
        }


    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<EventEntity>() {
            override fun areItemsTheSame(oldItem: EventEntity, newItem: EventEntity) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: EventEntity, newItem: EventEntity) =
                oldItem == newItem
        }
    }
}