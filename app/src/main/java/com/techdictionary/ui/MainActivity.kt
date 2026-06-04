package com.techdictionary.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.techdictionary.R
import com.techdictionary.adapter.WordAdapter
import com.techdictionary.data.WordDatabase
import com.techdictionary.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var wordDatabase: WordDatabase
    private lateinit var wordAdapter: WordAdapter
    private var selectedAlphabet: Char = 'A'
    private var isSearching = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        wordDatabase = WordDatabase(this)
        setupAlphabetButtons()
        setupRecyclerView()
        setupSearchBar()
        setupFavouritesButton()
        loadWordsForAlphabet('A')
        highlightButton('A')
    }

    override fun onResume() {
        super.onResume()
        if (!isSearching) {
            loadWordsForAlphabet(selectedAlphabet)
        }
    }

    private fun setupAlphabetButtons() {
        val alphabets = ('A'..'Z').toList()
        val buttons = listOf(
            binding.btnA, binding.btnB, binding.btnC, binding.btnD,
            binding.btnE, binding.btnF, binding.btnG, binding.btnH,
            binding.btnI, binding.btnJ, binding.btnK, binding.btnL,
            binding.btnM, binding.btnN, binding.btnO, binding.btnP,
            binding.btnQ, binding.btnR, binding.btnS, binding.btnT,
            binding.btnU, binding.btnV, binding.btnW, binding.btnX,
            binding.btnY, binding.btnZ
        )

        buttons.forEachIndexed { index, button ->
            button.text = alphabets[index].toString()
            button.setOnClickListener {
                selectedAlphabet = alphabets[index]
                isSearching = false
                binding.searchInput.setText("")
                loadWordsForAlphabet(selectedAlphabet)
                highlightButton(selectedAlphabet)
            }
        }
    }

    private fun highlightButton(selected: Char) {
        val buttons = listOf(
            binding.btnA, binding.btnB, binding.btnC, binding.btnD,
            binding.btnE, binding.btnF, binding.btnG, binding.btnH,
            binding.btnI, binding.btnJ, binding.btnK, binding.btnL,
            binding.btnM, binding.btnN, binding.btnO, binding.btnP,
            binding.btnQ, binding.btnR, binding.btnS, binding.btnT,
            binding.btnU, binding.btnV, binding.btnW, binding.btnX,
            binding.btnY, binding.btnZ
        )

        buttons.forEach { button ->
            if (button.text.toString() == selected.toString()) {
                button.setBackgroundColor(getColor(R.color.peach_dark))
                button.setTextColor(getColor(R.color.text_white))
            } else {
                button.setBackgroundColor(getColor(R.color.peach))
                button.setTextColor(getColor(R.color.text_primary))
            }
        }
    }

    private fun setupRecyclerView() {
        wordAdapter = WordAdapter(
            onWordClick = { word ->
                val intent = Intent(this, WordDetailActivity::class.java)
                intent.putExtra("word_id", word.id)
                startActivity(intent)
            },
            onFavouriteClick = { word ->
                if (word.isFavourite) {
                    wordDatabase.removeFavourite(word.id)
                } else {
                    wordDatabase.saveFavourite(word.id)
                }
                refreshCurrentList()
            }
        )

        binding.wordsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = wordAdapter
        }
    }

    private fun setupSearchBar() {
        binding.searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().trim()
                if (query.isEmpty()) {
                    isSearching = false
                    loadWordsForAlphabet(selectedAlphabet)
                } else {
                    isSearching = true
                    val results = wordDatabase.searchWords(query)
                    wordAdapter.submitList(results)
                    binding.sectionTitle.text = "Search Results (${results.size})"
                    binding.noResultsText.visibility =
                        if (results.isEmpty()) View.VISIBLE else View.GONE
                }
            }
        })
    }

    private fun setupFavouritesButton() {
        binding.btnFavourites.setOnClickListener {
            startActivity(Intent(this, FavouritesActivity::class.java))
        }
    }

    private fun loadWordsForAlphabet(alphabet: Char) {
        val words = wordDatabase.getWordsByAlphabet(alphabet)
        wordAdapter.submitList(words)
        binding.sectionTitle.text = "Alphabet: $alphabet (${words.size} words)"
        binding.noResultsText.visibility = View.GONE
    }

    private fun refreshCurrentList() {
        if (isSearching) {
            val results = wordDatabase.searchWords(
                binding.searchInput.text.toString()
            )
            wordAdapter.submitList(results)
        } else {
            loadWordsForAlphabet(selectedAlphabet)
        }
    }
}