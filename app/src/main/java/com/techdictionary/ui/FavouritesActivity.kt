package com.techdictionary.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.techdictionary.adapter.WordAdapter
import com.techdictionary.data.WordDatabase
import com.techdictionary.databinding.ActivityFavouritesBinding

class FavouritesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavouritesBinding
    private lateinit var wordDatabase: WordDatabase
    private lateinit var wordAdapter: WordAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavouritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        wordDatabase = WordDatabase(this)

        setupRecyclerView()
        setupBackButton()
        loadFavourites()
    }

    override fun onResume() {
        super.onResume()
        loadFavourites()
    }

    private fun setupRecyclerView() {
        wordAdapter = WordAdapter(
            onWordClick = { word ->
                val intent = Intent(this, WordDetailActivity::class.java)
                intent.putExtra("word_id", word.id)
                startActivity(intent)
            },
            onFavouriteClick = { word ->
                wordDatabase.removeFavourite(word.id)
                loadFavourites()
            }
        )

        binding.favouritesRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@FavouritesActivity)
            adapter = wordAdapter
        }
    }

    private fun loadFavourites() {
        val favourites = wordDatabase.getFavouriteWords()
        wordAdapter.submitList(favourites)

        if (favourites.isEmpty()) {
            binding.emptyView.visibility = android.view.View.VISIBLE
            binding.favouritesRecyclerView.visibility = android.view.View.GONE
            binding.countText.text = "0 پسندیدہ الفاظ"
        } else {
            binding.emptyView.visibility = android.view.View.GONE
            binding.favouritesRecyclerView.visibility = android.view.View.VISIBLE
            binding.countText.text = "${favourites.size} پسندیدہ الفاظ"
        }
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}