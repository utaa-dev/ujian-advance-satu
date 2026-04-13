package com.example.happenix.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.happenix.data.local.entity.EventEntity
import com.example.happenix.data.remote.response.ListEventsItem
import com.example.happenix.databinding.ItemEventBinding


class EventAdapter(
    private val onItemClick: (EventEntity) -> Unit
): ListAdapter<EventEntity, EventAdapter.ViewHolder>(DIFF_CALLBACK) {


    class ViewHolder(private val binding: ItemEventBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: EventEntity, onClick: (EventEntity) -> Unit) {
            binding.tvTitle.text = item.name
            binding.tvDate.text = item.beginTime

            Glide.with(binding.root.context)
                .load(item.imageLogo)
                .into(binding.ivEvent)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEventBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = getItem(position)
        holder.bind(event, onItemClick)

        holder.itemView.setOnClickListener {
            onItemClick(event)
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