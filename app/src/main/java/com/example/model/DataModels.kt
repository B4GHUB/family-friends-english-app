package com.example.model

data class BookLevel(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val iconEmoji: String,
    val units: List<UnitTopic>
)

data class UnitTopic(
    val id: Int,
    val title: String,
    val description: String,
    val symbol: String,
    val questions: List<Question>,
    val vocabulary: List<Flashcard>
)

data class Question(
    val id: Int,
    val prompt: String,
    val symbol: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Flashcard(
    val id: Int,
    val englishWord: String,
    val persianMeaning: String,
    val symbol: String,
    val exampleSentence: String
)
