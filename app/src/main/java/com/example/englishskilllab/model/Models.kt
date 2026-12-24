package com.example.englishskilllab.model

enum class QuestionCategory(val label: String) {
    SYNTAX("Syntactic Knowledge"),
    LEXICAL("Lexical Knowledge")
}

data class Question(
    val id: Int,
    val category: QuestionCategory,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val reference: String
)

data class UserProfile(
    val name: String = "",
    val level: String = "Intermediate"
)

data class TestRecord(
    val id: Long,
    val date: String,
    val category: String,
    val score: Int,
    val total: Int,
    val durationSeconds: Int
) {
    val percentage: Int get() = if (total == 0) 0 else (score * 100 / total)
}
