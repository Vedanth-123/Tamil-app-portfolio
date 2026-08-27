package com.example.data.model

import com.example.data.localization.AppLanguage

/**
 * User account representation for Tamizhosai.
 * Provides clean encapsulation of credentials and profile metadata.
 */
data class UserAccount(
    val id: String,
    val name: String,
    val email: String,
    val passwordHash: String,
    val preferredLanguage: String = "ta",
    val createdAt: Long = System.currentTimeMillis()
)

/**
 * Result wrapper for authentication operations with bilingual human-friendly feedback.
 */
sealed class AuthResult {
    data class Success(val user: UserAccount, val messageEn: String = "", val messageTa: String = "") : AuthResult()
    data class Error(val messageKey: String, val messageEn: String, val messageTa: String) : AuthResult()
}

/**
 * Reading History entry tracking classical literature items opened and read by the user.
 */
data class ReadingHistoryItem(
    val poemId: String,
    val titleTa: String,
    val titleEn: String,
    val workTitleTa: String,
    val workTitleEn: String,
    val lastViewedTimestamp: Long = System.currentTimeMillis(),
    val progressPercent: Int = 100
)

/**
 * User personal preferences and settings.
 */
data class UserSettings(
    val language: AppLanguage = AppLanguage.EN,
    val audioVoice: String = "arun_standard",
    val audioSpeed: Float = 1.0f,
    val audioVolume: Float = 1.0f,
    val dailyGoalXP: Int = 20,
    val notifDailyLearning: Boolean = true,
    val notifStreakReminder: Boolean = true,
    val notifNewLiterature: Boolean = true
)
