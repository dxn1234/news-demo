package com.example.demo.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.demo.data.model.NewsItem
import com.example.demo.databinding.ItemNewsBinding

class NewsAdapter(
    private val onClick: (NewsItem) -> Unit
) : ListAdapter<NewsItem, NewsAdapter.NewsViewHolder>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<NewsItem>() {
            override fun areItemsTheSame(oldItem: NewsItem, newItem: NewsItem) =
                oldItem.document_id == newItem.document_id

            override fun areContentsTheSame(oldItem: NewsItem, newItem: NewsItem) =
                oldItem == newItem
        }
    }

    inner class NewsViewHolder(val binding: ItemNewsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val item = getItem(position)

        holder.binding.title.text = item.title
        holder.binding.desc.text = item.description

        holder.binding.image.load(item.avatar?.href) {
            crossfade(true)
        }

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }
}