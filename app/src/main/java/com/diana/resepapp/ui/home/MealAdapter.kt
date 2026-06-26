package com.diana.resepapp.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.diana.resepapp.data.remote.model.MealItem
import com.diana.resepapp.databinding.ItemMealBinding

class MealAdapter(
    private val onItemClick: (MealItem) -> Unit
) : ListAdapter<MealItem, MealAdapter.MealViewHolder>(DiffCallback()) {

    inner class MealViewHolder(private val binding: ItemMealBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(meal: MealItem) {
            binding.tvMealName.text = meal.strMeal
            binding.tvCategory.text = meal.strCategory ?: "Umum"
            binding.tvArea.text = meal.strArea ?: ""

            Glide.with(binding.root.context)
                .load(meal.strMealThumb)
                .centerCrop()
                .placeholder(android.R.color.darker_gray)
                .into(binding.ivMealThumb)

            binding.root.setOnClickListener { onItemClick(meal) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MealViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<MealItem>() {
        override fun areItemsTheSame(oldItem: MealItem, newItem: MealItem) = oldItem.idMeal == newItem.idMeal
        override fun areContentsTheSame(oldItem: MealItem, newItem: MealItem) = oldItem == newItem
    }
}
