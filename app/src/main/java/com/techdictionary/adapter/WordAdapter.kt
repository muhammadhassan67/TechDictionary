package com.techdictionary.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.techdictionary.R
import com.techdictionary.data.TechWord

class WordAdapter(
    private val onWordClick: (TechWord) -> Unit,
    private val onFavouriteClick: (TechWord) -> Unit
) : ListAdapter<TechWord, WordAdapter.WordViewHolder>(WordDiffCallback()) {

    inner class WordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.wordCard)
        val wordText: TextView = itemView.findViewById(R.id.wordText)
        val meaningText: TextView = itemView.findViewById(R.id.meaningText)
        val favouriteBtn: TextView = itemView.findViewById(R.id.favouriteBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_word, parent, false)
        return WordViewHolder(view)
    }

    override fun onBindViewHolder(holder: WordViewHolder, position: Int) {
        val word = getItem(position)

        holder.wordText.text = word.word
        holder.meaningText.text = word.meaningUrdu

        // Favourite icon
        holder.favouriteBtn.text = if (word.isFavourite) "♥" else "♡"
        holder.favouriteBtn.setTextColor(
            if (word.isFavourite)
                holder.itemView.context.getColor(R.color.favourite_active)
            else
                holder.itemView.context.getColor(R.color.favourite_inactive)
        )

        holder.cardView.setOnClickListener {
            onWordClick(word)
        }

        holder.favouriteBtn.setOnClickListener {
            onFavouriteClick(word)
        }
    }

    class WordDiffCallback : DiffUtil.ItemCallback<TechWord>() {
        override fun areItemsTheSame(oldItem: TechWord, newItem: TechWord): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: TechWord, newItem: TechWord): Boolean {
            return oldItem == newItem
        }
    }
}