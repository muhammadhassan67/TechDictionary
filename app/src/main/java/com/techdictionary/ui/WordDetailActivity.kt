package com.techdictionary.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.techdictionary.data.WordDatabase
import com.techdictionary.databinding.ActivityWordDetailBinding

class WordDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWordDetailBinding
    private lateinit var wordDatabase: WordDatabase
    private var wordId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        wordDatabase = WordDatabase(this)
        wordId = intent.getIntExtra("word_id", -1)

        loadWord()
        setupBackButton()
    }

    private fun loadWord() {
        val word = wordDatabase.getWordById(wordId) ?: return

        // Word
        binding.detailWordText.text = word.word

        // Alphabet badge
        binding.alphabetBadge.text = word.alphabet.toString()

        // Urdu Meaning
        binding.detailMeaningText.text = word.meaningUrdu

        // Urdu Explanation
        binding.detailExplanationText.text = word.explanationUrdu

        // Favourite button
        updateFavouriteButton(word.isFavourite)

        binding.btnFavourite.setOnClickListener {
            val currentWord = wordDatabase.getWordById(wordId) ?: return@setOnClickListener
            if (currentWord.isFavourite) {
                wordDatabase.removeFavourite(wordId)
                updateFavouriteButton(false)
            } else {
                wordDatabase.saveFavourite(wordId)
                updateFavouriteButton(true)
            }
        }
    }

    private fun updateFavouriteButton(isFavourite: Boolean) {
        if (isFavourite) {
            binding.btnFavourite.text = "♥ پسندیدہ سے ہٹائیں"
            binding.btnFavourite.setBackgroundColor(
                getColor(com.techdictionary.R.color.favourite_active)
            )
        } else {
            binding.btnFavourite.text = "♡ پسندیدہ میں شامل کریں"
            binding.btnFavourite.setBackgroundColor(
                getColor(com.techdictionary.R.color.peach_dark)
            )
        }
    }

    private fun setupBackButton() {
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}