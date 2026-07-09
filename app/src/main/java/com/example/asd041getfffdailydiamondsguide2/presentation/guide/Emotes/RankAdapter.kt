package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Rank

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.asd041getfffdailydiamondsguide2.databinding.ItemEmoteBinding
import com.example.asd041getfffdailydiamondsguide2.domain.model.Rank

class RankAdapter(private val onItemClick: (Rank) -> Unit) :
    ListAdapter<Rank, RankAdapter.RankViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RankViewHolder {
        return RankViewHolder(
            ItemEmoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: RankViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class RankViewHolder(private val binding: ItemEmoteBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(emote: Rank) {
            // Hiển thị ảnh emote (hiện tại dùng iconRes từ model)
            binding.ivIcon.setImageResource(emote.iconRes)

            // Xử lý sự kiện click
            binding.root.setOnClickListener { onItemClick(emote) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Rank>() {
        override fun areItemsTheSame(oldItem: Rank, newItem: Rank) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Rank, newItem: Rank) = oldItem == newItem
    }
}