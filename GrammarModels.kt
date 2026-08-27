package com.example.data.model

// ==========================================
// 1. GRAMMAR CATEGORY MODEL
// ==========================================
data class GrammarCategory(
    val id: String,
    val orderNumber: Int,
    val titleTa: String,
    val titleEn: String,
    val transliteration: String,
    val descriptionTa: String,
    val descriptionEn: String,
    val iconName: String,
    val lessonCount: Int = 1,
    val contentStatus: String = "verified" // "verified" or "placeholder"
)

// ==========================================
// 2. GRAMMAR EXAMPLE WITH SYNTACTIC BREAKDOWN
// ==========================================
data class GrammarToken(
    val word: String,
    val roleTa: String,
    val roleEn: String
)

data class GrammarExample(
    val tamil: String,
    val english: String,
    val breakdown: List<GrammarToken> = emptyList(),
    val explanationTa: String = "",
    val explanationEn: String = ""
)

// ==========================================
// 3. GRAMMAR RULES & COMMON MISTAKES
// ==========================================
data class GrammarRule(
    val titleTa: String,
    val titleEn: String,
    val descTa: String,
    val descEn: String
)

data class GrammarMistake(
    val incorrectTa: String,
    val correctTa: String,
    val explanationTa: String,
    val explanationEn: String
)

// ==========================================
// 4. PRACTICE & QUIZ QUESTION MODELS
// ==========================================
data class GrammarPracticeQuestion(
    val id: String,
    val questionTa: String,
    val questionEn: String,
    val optionsTa: List<String>,
    val optionsEn: List<String>,
    val correctIndex: Int,
    val explanationTa: String,
    val explanationEn: String
)

data class GrammarQuizQuestion(
    val id: String,
    val questionTa: String,
    val questionEn: String,
    val type: String = "mcq", // "mcq", "identify_category", "fill_blank", "match"
    val optionsTa: List<String>,
    val optionsEn: List<String>,
    val correctIndex: Int,
    val explanationTa: String,
    val explanationEn: String
)

// ==========================================
// 5. GRAMMAR LESSON
// ==========================================
data class GrammarLesson(
    val id: String,
    val categoryId: String,
    val order: Int,
    val titleTa: String,
    val titleEn: String,
    val icon: String = "edit_note",
    val simpleExplanationTa: String,
    val simpleExplanationEn: String,
    val detailedExplanationTa: String = "",
    val detailedExplanationEn: String = "",
    val examples: List<GrammarExample> = emptyList(),
    val rules: List<GrammarRule> = emptyList(),
    val commonMistakes: List<GrammarMistake> = emptyList(),
    val practiceQuestions: List<GrammarPracticeQuestion> = emptyList(),
    val quizQuestions: List<GrammarQuizQuestion> = emptyList(),
    val contentStatus: String = "verified" // "verified" or "placeholder"
)

// ==========================================
// 6. WORD GRAMMAR ANALYSIS & LITERATURE CONNECT
// ==========================================
data class GrammarWordAnalysis(
    val word: String,
    val rootWord: String = "",
    val categoryTa: String,
    val categoryEn: String,
    val meaningTa: String,
    val meaningEn: String,
    val grammaticalBreakdown: String = "",
    val exampleSentenceTa: String = "",
    val exampleSentenceEn: String = "",
    val isAvailable: Boolean = true
)

data class PoemGrammarAnalysis(
    val poemId: String,
    val words: List<GrammarWordAnalysis> = emptyList(),
    val specialNotesTa: String = "",
    val specialNotesEn: String = "",
    val isAvailable: Boolean = true
)
