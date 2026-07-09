package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Emotes

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.asd041getfffdailydiamondsguide2.databinding.ItemEmoteBinding
import com.example.asd041getfffdailydiamondsguide2.domain.model.Emotes

class EmoteAdapter(private val onItemClick: (Emotes) -> Unit) :
    ListAdapter<Emotes, EmoteAdapter.EmoteViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmoteViewHolder {
        return EmoteViewHolder(
            ItemEmoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: EmoteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class EmoteViewHolder(private val binding: ItemEmoteBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(emote: Emotes) {
            // Hiển thị ảnh emote (hiện tại dùng iconRes từ model)
            binding.ivIcon.setImageResource(emote.iconRes)

            // Xử lý sự kiện click
            binding.root.setOnClickListener { onItemClick(emote) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Emotes>() {
        override fun areItemsTheSame(oldItem: Emotes, newItem: Emotes) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Emotes, newItem: Emotes) = oldItem == newItem
    }
}