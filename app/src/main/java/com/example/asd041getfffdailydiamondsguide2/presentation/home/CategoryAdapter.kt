package com.example.asd041getfffdailydiamondsguide2.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.asd041getfffdailydiamondsguide2.databinding.ItemCategoryBinding
import com.example.asd041getfffdailydiamondsguide2.domain.model.GuideCategory

class CategoryAdapter(private val onItemClick: (GuideCategory) -> Unit) :
    ListAdapter<GuideCategory, CategoryAdapter.CategoryViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        return CategoryViewHolder(
            ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(category: GuideCategory) {
            binding.tvTitle.text = category.title
            binding.tvDescription.text = category.description
            binding.ivIcon.setImageResource(category.iconRes)
            binding.root.setOnClickListener { onItemClick(category) }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<GuideCategory>() {
        override fun areItemsTheSame(oldItem: GuideCategory, newItem: GuideCategory) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: GuideCategory, newItem: GuideCategory) = oldItem == newItem
    }
}