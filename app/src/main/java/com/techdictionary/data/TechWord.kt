package com.techdictionary.data

data class TechWord(
    val id: Int,
    val word: String,
    val alphabet: Char,
    val meaningUrdu: String,
    val explanationUrdu: String,
    var isFavourite: Boolean = false
)