package com.diana.resepapp.ui.favorite

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.diana.resepapp.data.local.entity.BookmarkEntity
import com.diana.resepapp.databinding.ItemBookmarkBinding

class BookmarkAdapter(
    private val onItemClick: (BookmarkEntity) -> Unit,
    private val onDeleteClick: (BookmarkEntity) -> Unit
) : ListAdapter<BookmarkEntity, BookmarkAdapter.BookmarkViewHolder>(DiffCallback()) {

    inner class BookmarkViewHolder(private val binding: ItemBookmarkBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: BookmarkEntity) {
            binding.tvMealName.text = item.mealName
            binding.tvCategory.text = item.category
            binding.tvArea.text = item.area

            Glide.with(binding.root.context)
                .load(item.mealThumb)
                .centerCrop()
                .placeholder(android.R.color.darker_gray)
                .into(binding.ivMealThumb)

            binding.root.setOnClickListener { onItemClick(item) }
            binding.btnDelete.setOnClickListener { onDeleteClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookmarkViewHolder {
        val binding = ItemBookmarkBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookmarkViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookmarkViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<BookmarkEntity>() {
        override fun areItemsTheSame(o: BookmarkEntity, n: BookmarkEntity) = o.id == n.id
        override fun areContentsTheSame(o: BookmarkEntity, n: BookmarkEntity) = o == n
    }
}
