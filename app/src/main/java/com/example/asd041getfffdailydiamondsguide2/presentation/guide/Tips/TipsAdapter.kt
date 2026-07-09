package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Tips

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.asd041getfffdailydiamondsguide2.domain.model.Tips
import com.example.asd041getfffdailydiamondsguide2.databinding.ItemTipBinding


class TipsAdapter(private val onItemClick: (Tips) -> Unit) :
    ListAdapter<Tips, TipsAdapter.TipsViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipsViewHolder {
        val binding = ItemTipBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TipsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TipsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class TipsViewHolder(private val binding: ItemTipBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(tips: Tips) {
            binding.root.setOnClickListener { onItemClick(tips) }
            // Assuming Tips model has a title or similar field; adjust based on actual model
            binding.tvTitle.text = tips.title
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Tips>() {
        override fun areItemsTheSame(oldItem: Tips, newItem: Tips): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Tips, newItem: Tips): Boolean = oldItem == newItem
    }
}