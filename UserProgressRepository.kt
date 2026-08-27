package com.example.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.data.localization.AppLanguage
import com.example.data.model.Badge
import com.example.data.model.LiteraryItem
import com.example.data.model.ReadingHistoryItem
import com.example.data.model.SavedWord
import com.example.data.model.UserAccount
import com.example.data.model.UserSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class ListeningHistoryItem(
    val poemId: String,
    val titleTa: String,
    val titleEn: String,
    val workTitleTa: String,
    val workTitleEn: String,
    val playbackPositionSeconds: Int,
    val totalDurationSeconds: Int,
    val lastListenedTimestamp: Long = System.currentTimeMillis(),
    val isCompleted: Boolean = false
) {
    val progressFraction: Float
        get() = if (totalDurationSeconds > 0) (playbackPositionSeconds.toFloat() / totalDurationSeconds.toFloat()).coerceIn(0f, 1f) else 0f
}

data class UserActivityItem(
    val id: String = java.util.UUID.randomUUID().toString(),
    val type: String, // "read", "listen", "grammar", "quiz", "vocab"
    val titleTa: String,
    val titleEn: String,
    val icon: String = "auto_stories",
    val xpEarned: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
) {
    val actionTa: String get() = titleTa
    val actionEn: String get() = titleEn
}

data class XPNotification(
    val id: String = java.util.UUID.randomUUID().toString(),
    val amount: Int,
    val messageTa: String,
    val messageEn: String,
    val icon: String = "⭐"
) {
    val message: String get() = messageEn
}

data class UserProfileState(
    val userId: String = "user_arun_101",
    val userName: String = "அருண் (Arun)",
    val userEmail: String = "arun@tamizhosai.org",
    val xp: Int = 350,
    val level: Int = 3,
    val levelTitleTa: String = "தமிழ் மாணவர்",
    val levelTitleEn: String = "Classical Scholar",
    val currentStreak: Int = 5,
    val longestStreak: Int = 7,
    val streakDays: Int = 5,
    val lastActivityDate: String = "",
    val dailyGoalXP: Int = 20,
    val dailyEarnedXP: Int = 12,
    val lastDailyGoalDate: String = "",
    val literatureExploredCount: Int = 8,
    val itemsListenedCount: Int = 14,
    val completedAudioCount: Int = 14,
    val totalListeningTimeSeconds: Int = 1920,
    val quizCompletedCount: Int = 6,
    val quizScorePercentage: Int = 92,
    val savedVocabulary: List<SavedWord> = emptyList(),
    val bookmarkedPoemIds: Set<String> = emptySet(),
    val listenedPoemIds: Set<String> = emptySet(),
    val exploredPoemIds: Set<String> = emptySet(),
    val readingHistory: List<ReadingHistoryItem> = emptyList(),
    val listeningHistory: List<ListeningHistoryItem> = emptyList(),
    val badges: List<Badge> = emptyList(),
    val appLanguage: AppLanguage = AppLanguage.EN,
    val grammarLessonsOpened: Set<String> = emptySet(),
    val grammarLessonsCompleted: Set<String> = emptySet(),
    val grammarPracticeAttempts: Int = 8,
    val grammarQuizScores: Map<String, Int> = emptyMap(),
    val recentActivities: List<UserActivityItem> = emptyList(),
    val userSettings: UserSettings = UserSettings(),
    val activeXpNotification: XPNotification? = null,
    val activeBadgeNotification: Badge? = null
) {
    val xpProgressInLevel: Float get() = levelProgressFraction
    val nextLevelXpThreshold: Int get() = levelNextXP
    val dailyXpEarned: Int get() = dailyEarnedXP
    val dailyXpGoal: Int get() = dailyGoalXP
    val dailyGoalCompleted: Boolean get() = dailyGoalAchieved

    val dailyGoalAchieved: Boolean
        get() = dailyEarnedXP >= dailyGoalXP

    val grammarLessonsCompletedCount: Int
        get() = grammarLessonsCompleted.size
        
    val grammarPracticeCount: Int
        get() = grammarPracticeAttempts
        
    val grammarQuizTakenCount: Int
        get() = grammarQuizScores.size
        
    val grammarQuizScorePercentage: Int
        get() = if (grammarQuizScores.isNotEmpty()) {
            val totalScore = grammarQuizScores.values.sum()
            val maxScore = grammarQuizScores.size * 5
            if (maxScore > 0) (totalScore.toFloat() / maxScore * 100).toInt() else 0
        } else 0

    val levelMinXP: Int
        get() = when (level) {
            5 -> 1000
            4 -> 500
            3 -> 250
            2 -> 100
            else -> 0
        }

    val levelNextXP: Int
        get() = when (level) {
            5 -> 1000
            4 -> 1000
            3 -> 500
            2 -> 250
            else -> 100
        }

    val levelProgressFraction: Float
        get() {
            if (level >= 5) return 1.0f
            val start = levelMinXP
            val next = levelNextXP
            val range = next - start
            return if (range > 0) ((xp - start).toFloat() / range.toFloat()).coerceIn(0f, 1f) else 1f
        }

    val xpNeededForNextLevel: Int
        get() {
            if (level >= 5) return 0
            return (levelNextXP - xp).coerceAtLeast(0)
        }
}

class UserProgressRepository(private val context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("tamizhosai_user_progress", Context.MODE_PRIVATE)
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    private fun getTodayDateString(): String = dateFormat.format(Date())

    private fun getYesterdayDateString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return dateFormat.format(cal.time)
    }

    private var activeUserId: String = "user_arun_101"

    private val _userProfile = MutableStateFlow(loadProfileForUser("user_arun_101", "அருண் (Arun)", "arun@tamizhosai.org", "ta"))
    val userProfile: StateFlow<UserProfileState> = _userProfile.asStateFlow()

    private fun k(key: String): String = "u_${activeUserId}_$key"

    /**
     * Switch active user and load their isolated progress and preferences.
     */
    fun loadForUser(user: UserAccount) {
        activeUserId = user.id
        _userProfile.value = loadProfileForUser(user.id, user.name, user.email, user.preferredLanguage)
    }

    private fun loadProfileForUser(userId: String, userName: String, userEmail: String, prefLang: String): UserProfileState {
        val today = getTodayDateString()
        val userPrefix = "u_${userId}_"
        val hasData = prefs.contains("${userPrefix}initialized")

        if (!hasData) {
            // Check if this is the default Arun account
            if (userId == "user_arun_101" || userEmail.equals("arun@tamizhosai.org", ignoreCase = true)) {
                return seedArunProfile(userId, userName, userEmail, prefLang, today)
            } else {
                // New registered user: clean start
                return createFreshUserProfile(userId, userName, userEmail, prefLang)
            }
        }

        val xp = prefs.getInt("${userPrefix}xp", 0)
        val level = calculateLevel(xp)
        val streak = prefs.getInt("${userPrefix}streak", 0)
        val longestStreak = prefs.getInt("${userPrefix}longest_streak", 0)
        val lastDate = prefs.getString("${userPrefix}last_activity_date", "") ?: ""
        val lastDailyDate = prefs.getString("${userPrefix}last_daily_date", today) ?: today
        val dailyEarned = if (lastDailyDate == today) prefs.getInt("${userPrefix}daily_earned_xp", 0) else 0
        val dailyGoal = prefs.getInt("${userPrefix}daily_goal_xp", 20)

        val langCode = prefs.getString("${userPrefix}app_language", prefLang) ?: prefLang
        val appLanguage = AppLanguage.fromCode(langCode)

        val vocabList = loadSavedVocabulary(userId)
        val readingList = loadReadingHistory(userId)
        val listeningList = loadListeningHistory(userId)
        val activitiesList = loadRecentActivities(userId)

        val bookmarks = prefs.getStringSet("${userPrefix}bookmarks", emptySet()) ?: emptySet()
        val listenedIds = prefs.getStringSet("${userPrefix}listened_ids", emptySet()) ?: emptySet()
        val exploredIds = prefs.getStringSet("${userPrefix}explored_ids", emptySet()) ?: emptySet()
        val grammarOpened = prefs.getStringSet("${userPrefix}grammar_opened", emptySet()) ?: emptySet()
        val grammarCompleted = prefs.getStringSet("${userPrefix}grammar_completed", emptySet()) ?: emptySet()

        val grammarScores = loadGrammarScores(userId)

        val settings = UserSettings(
            language = appLanguage,
            audioVoice = prefs.getString("${userPrefix}audio_voice", "arun_standard") ?: "arun_standard",
            audioSpeed = prefs.getFloat("${userPrefix}audio_speed", 1.0f),
            audioVolume = prefs.getFloat("${userPrefix}audio_volume", 1.0f),
            dailyGoalXP = dailyGoal,
            notifDailyLearning = prefs.getBoolean("${userPrefix}notif_daily", true),
            notifStreakReminder = prefs.getBoolean("${userPrefix}notif_streak", true),
            notifNewLiterature = prefs.getBoolean("${userPrefix}notif_lit", true)
        )

        val state = UserProfileState(
            userId = userId,
            userName = userName,
            userEmail = userEmail,
            xp = xp,
            level = level,
            levelTitleTa = getLevelTitle(level),
            levelTitleEn = getLevelTitleEn(level),
            currentStreak = streak,
            longestStreak = longestStreak,
            streakDays = streak,
            lastActivityDate = lastDate,
            dailyGoalXP = dailyGoal,
            dailyEarnedXP = dailyEarned,
            lastDailyGoalDate = lastDailyDate,
            literatureExploredCount = exploredIds.size,
            itemsListenedCount = listenedIds.size,
            completedAudioCount = prefs.getInt("${userPrefix}completed_audio_count", listenedIds.size),
            totalListeningTimeSeconds = prefs.getInt("${userPrefix}total_listening_time", 0),
            quizCompletedCount = prefs.getInt("${userPrefix}quiz_count", 0),
            quizScorePercentage = prefs.getInt("${userPrefix}quiz_score", 0),
            savedVocabulary = vocabList,
            bookmarkedPoemIds = bookmarks,
            listenedPoemIds = listenedIds,
            exploredPoemIds = exploredIds,
            readingHistory = readingList,
            listeningHistory = listeningList,
            badges = emptyList(),
            appLanguage = appLanguage,
            grammarLessonsOpened = grammarOpened,
            grammarLessonsCompleted = grammarCompleted,
            grammarPracticeAttempts = prefs.getInt("${userPrefix}grammar_practice_attempts", 0),
            grammarQuizScores = grammarScores,
            recentActivities = activitiesList,
            userSettings = settings
        )

        return state.copy(badges = evaluateBadges(state))
    }

    private fun seedArunProfile(userId: String, userName: String, userEmail: String, prefLang: String, today: String): UserProfileState {
        val userPrefix = "u_${userId}_"
        val initialVocab = listOf(
            SavedWord("செம்புலம்", "செம்மண் நிலம் (Red soil land)", "Red earth landscape", "குறுந்தொகை", "kurunthokai_40"),
            SavedWord("புணை", "தெப்பம் / மிதவை (Raft)", "A float or raft on river", "புறநானூறு", "purananuru_192"),
            SavedWord("கசடற", "குற்றமற / சந்தேகமின்றி (Flawlessly)", "Without defect or doubt", "திருக்குறள்", "thirukkural_391"),
            SavedWord("எழிலி", "கார்மேகம் (Rain cloud)", "Monsoon rain cloud", "முல்லைப்பாட்டு", "mullaippattu_1"),
            SavedWord("உண்டி", "உணவு (Food/Nourishment)", "Sustenance/Food", "மணிமேகலை", "manimekalai_1")
        )

        val initialReading = listOf(
            ReadingHistoryItem("kurunthokai_40", "யாயும் ஞாயும் யாராகியரோ", "Red Earth and Pouring Rain", "குறுந்தொகை", "Kuruntokai", System.currentTimeMillis() - 1800000),
            ReadingHistoryItem("purananuru_192", "யாதும் ஊரே யாவரும் கேளிர்", "Every Country is My Home", "புறநானூறு", "Purananuru", System.currentTimeMillis() - 7200000),
            ReadingHistoryItem("thirukkural_391", "கற்க கசடறக் கற்பவை", "Learn Flawlessly", "திருக்குறள்", "Tirukkural", System.currentTimeMillis() - 86400000),
            ReadingHistoryItem("silappathikaram_1", "திங்களைப் போற்றுதும்", "Praise to the Moon and Sun", "சிலப்பதிகாரம்", "Silappathikaram", System.currentTimeMillis() - 172800000)
        )

        val initialListening = listOf(
            ListeningHistoryItem(
                poemId = "kurunthokai_40",
                titleTa = "யாயும் ஞாயும் யாராகியரோ",
                titleEn = "Red Earth and Pouring Rain",
                workTitleTa = "குறுந்தொகை",
                workTitleEn = "Kuruntokai",
                playbackPositionSeconds = 45,
                totalDurationSeconds = 45,
                lastListenedTimestamp = System.currentTimeMillis() - 3600000,
                isCompleted = true
            ),
            ListeningHistoryItem(
                poemId = "purananuru_192",
                titleTa = "யாதும் ஊரே யாவரும் கேளிர்",
                titleEn = "Every Country is My Home",
                workTitleTa = "புறநானூறு",
                workTitleEn = "Purananuru",
                playbackPositionSeconds = 32,
                totalDurationSeconds = 48,
                lastListenedTimestamp = System.currentTimeMillis() - 7200000,
                isCompleted = false
            ),
            ListeningHistoryItem(
                poemId = "thirukkural_391",
                titleTa = "கற்க கசடறக் கற்பவை",
                titleEn = "Learn Flawlessly",
                workTitleTa = "திருக்குறள்",
                workTitleEn = "Tirukkural",
                playbackPositionSeconds = 18,
                totalDurationSeconds = 35,
                lastListenedTimestamp = System.currentTimeMillis() - 86400000,
                isCompleted = false
            )
        )

        val initialActivities = listOf(
            UserActivityItem(type = "quiz", titleTa = "அரும்பத வினாடி வினா முடித்தீர்கள்", titleEn = "Completed Daily Vocabulary Quiz", icon = "school", xpEarned = 20, timestamp = System.currentTimeMillis() - 1800000),
            UserActivityItem(type = "listen", titleTa = "குறுந்தொகை 40 கேட்டீர்கள்", titleEn = "Listened to Kuruntokai 40", icon = "headphones", xpEarned = 5, timestamp = System.currentTimeMillis() - 3600000),
            UserActivityItem(type = "read", titleTa = "புறநானூறு 192 படித்தீர்கள்", titleEn = "Read Purananuru 192", icon = "auto_stories", xpEarned = 5, timestamp = System.currentTimeMillis() - 7200000),
            UserActivityItem(type = "grammar", titleTa = "எழுத்தியல் பாடம் முடித்தீர்கள்", titleEn = "Completed Tamil Letters Lesson", icon = "edit_note", xpEarned = 10, timestamp = System.currentTimeMillis() - 86400000)
        )

        val bookmarks = setOf("kurunthokai_40", "purananuru_192", "silappathikaram_1")
        val listenedIds = setOf("kurunthokai_40", "purananuru_192")
        val exploredIds = setOf("kurunthokai_40", "purananuru_192", "thirukkural_391", "silappathikaram_1", "manimekalai_1")

        val state = UserProfileState(
            userId = userId,
            userName = userName,
            userEmail = userEmail,
            xp = 350,
            level = 3,
            levelTitleTa = getLevelTitle(3),
            levelTitleEn = getLevelTitleEn(3),
            currentStreak = 5,
            longestStreak = 7,
            streakDays = 5,
            lastActivityDate = today,
            dailyGoalXP = 20,
            dailyEarnedXP = 12,
            lastDailyGoalDate = today,
            literatureExploredCount = 8,
            itemsListenedCount = 14,
            completedAudioCount = 14,
            totalListeningTimeSeconds = 1920,
            quizCompletedCount = 6,
            quizScorePercentage = 92,
            savedVocabulary = initialVocab,
            bookmarkedPoemIds = bookmarks,
            listenedPoemIds = listenedIds,
            exploredPoemIds = exploredIds,
            readingHistory = initialReading,
            listeningHistory = initialListening,
            badges = emptyList(),
            appLanguage = AppLanguage.fromCode(prefLang),
            grammarLessonsOpened = setOf("lesson_noun", "lesson_verb"),
            grammarLessonsCompleted = setOf("lesson_ezhuthiyal"),
            grammarPracticeAttempts = 8,
            grammarQuizScores = mapOf("lesson_ezhuthiyal" to 5),
            recentActivities = initialActivities,
            userSettings = UserSettings(language = AppLanguage.fromCode(prefLang))
        )

        // Save seed data to SharedPreferences
        saveUserProfileToStorage(userId, state)
        return state.copy(badges = evaluateBadges(state))
    }

    private fun createFreshUserProfile(userId: String, userName: String, userEmail: String, prefLang: String): UserProfileState {
        val appLanguage = AppLanguage.fromCode(prefLang)
        val state = UserProfileState(
            userId = userId,
            userName = userName,
            userEmail = userEmail,
            xp = 0,
            level = 1,
            levelTitleTa = getLevelTitle(1),
            levelTitleEn = getLevelTitleEn(1),
            currentStreak = 0,
            longestStreak = 0,
            streakDays = 0,
            lastActivityDate = "",
            dailyGoalXP = 20,
            dailyEarnedXP = 0,
            lastDailyGoalDate = "",
            literatureExploredCount = 0,
            itemsListenedCount = 0,
            completedAudioCount = 0,
            totalListeningTimeSeconds = 0,
            quizCompletedCount = 0,
            quizScorePercentage = 0,
            savedVocabulary = emptyList(),
            bookmarkedPoemIds = emptySet(),
            listenedPoemIds = emptySet(),
            exploredPoemIds = emptySet(),
            readingHistory = emptyList(),
            listeningHistory = emptyList(),
            badges = emptyList(),
            appLanguage = appLanguage,
            grammarLessonsOpened = emptySet(),
            grammarLessonsCompleted = emptySet(),
            grammarPracticeAttempts = 0,
            grammarQuizScores = emptyMap(),
            recentActivities = emptyList(),
            userSettings = UserSettings(language = appLanguage)
        )
        saveUserProfileToStorage(userId, state)
        return state.copy(badges = evaluateBadges(state))
    }

    private fun saveUserProfileToStorage(userId: String, state: UserProfileState) {
        val p = "u_${userId}_"
        prefs.edit()
            .putBoolean("${p}initialized", true)
            .putInt("${p}xp", state.xp)
            .putInt("${p}streak", state.currentStreak)
            .putInt("${p}longest_streak", state.longestStreak)
            .putString("${p}last_activity_date", state.lastActivityDate)
            .putInt("${p}daily_goal_xp", state.dailyGoalXP)
            .putInt("${p}daily_earned_xp", state.dailyEarnedXP)
            .putString("${p}last_daily_date", state.lastDailyGoalDate)
            .putStringSet("${p}bookmarks", state.bookmarkedPoemIds)
            .putStringSet("${p}listened_ids", state.listenedPoemIds)
            .putStringSet("${p}explored_ids", state.exploredPoemIds)
            .putStringSet("${p}grammar_opened", state.grammarLessonsOpened)
            .putStringSet("${p}grammar_completed", state.grammarLessonsCompleted)
            .putInt("${p}quiz_count", state.quizCompletedCount)
            .putInt("${p}quiz_score", state.quizScorePercentage)
            .putInt("${p}completed_audio_count", state.completedAudioCount)
            .putInt("${p}total_listening_time", state.totalListeningTimeSeconds)
            .putInt("${p}grammar_practice_attempts", state.grammarPracticeAttempts)
            .putString("${p}app_language", state.appLanguage.code)
            .apply()

        saveSavedVocabulary(userId, state.savedVocabulary)
        saveReadingHistory(userId, state.readingHistory)
        saveListeningHistory(userId, state.listeningHistory)
        saveRecentActivities(userId, state.recentActivities)
        saveGrammarScores(userId, state.grammarQuizScores)
    }

    private fun calculateLevel(xp: Int): Int {
        return when {
            xp >= 1000 -> 5
            xp >= 500 -> 4
            xp >= 250 -> 3
            xp >= 100 -> 2
            else -> 1
        }
    }

    private fun getLevelTitle(level: Int): String {
        return when (level) {
            5 -> "செம்மொழிச் செல்வர்"
            4 -> "செம்மொழி ஆய்வாளர்"
            3 -> "தமிழ் மாணவர்"
            2 -> "இலக்கிய ஆர்வலர்"
            else -> "தமிழ் தொடக்கநிலை"
        }
    }

    private fun getLevelTitleEn(level: Int): String {
        return when (level) {
            5 -> "Grand Master"
            4 -> "Classical Researcher"
            3 -> "Classical Scholar"
            2 -> "Literature Explorer"
            else -> "Tamil Beginner"
        }
    }

    private fun evaluateBadges(state: UserProfileState): List<Badge> {
        val exploredCount = maxOf(state.exploredPoemIds.size, state.literatureExploredCount)
        val listenedCount = maxOf(state.completedAudioCount, state.listenedPoemIds.size)
        val grammarCompleted = state.grammarLessonsCompleted.size
        val quizCount = state.quizCompletedCount
        val streak = maxOf(state.currentStreak, state.streakDays)
        val vocabCount = state.savedVocabulary.size
        val xp = state.xp

        return listOf(
            Badge(
                id = "first_explorer",
                titleTa = "முதல் ஆராய்ச்சியாளர்",
                titleEn = "First Explorer",
                descriptionTa = "முதல் சங்க இலக்கியப் பாடலைக் கற்றுணர்ந்தீர்கள்.",
                descriptionEn = "Complete your first classical literature exploration.",
                icon = "explore",
                isUnlocked = exploredCount >= 1,
                progress = (exploredCount.toFloat() / 1f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "first_listener",
                titleTa = "முதல் கேட்பாளர்",
                titleEn = "First Listener",
                descriptionTa = "முதல் செம்மொழி ஒலிப்பதிவைக் கேட்டீர்கள்.",
                descriptionEn = "Listen to your first classical recitation.",
                icon = "headphones",
                isUnlocked = listenedCount >= 1,
                progress = (listenedCount.toFloat() / 1f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "grammar_beginner",
                titleTa = "இலக்கண தொடக்கநிலை",
                titleEn = "Grammar Beginner",
                descriptionTa = "முதல் தமிழ் இலக்கணப் பாடத்தை நிறைவு செய்தீர்கள்.",
                descriptionEn = "Complete your first Tamil grammar lesson.",
                icon = "edit_note",
                isUnlocked = grammarCompleted >= 1,
                progress = (grammarCompleted.toFloat() / 1f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "quiz_starter",
                titleTa = "வினாடி வினா தொடக்கம்",
                titleEn = "Quiz Starter",
                descriptionTa = "முதல் வினாடி வினா தேர்வை முடித்தீர்கள்.",
                descriptionEn = "Complete your first knowledge quiz.",
                icon = "school",
                isUnlocked = quizCount >= 1,
                progress = (quizCount.toFloat() / 1f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "seven_day_learner",
                titleTa = "7 நாள் தொடர் கற்போர்",
                titleEn = "7-Day Learner",
                descriptionTa = "7 நாட்கள் தொடர்ந்து தமிழ் பயின்றீர்கள்.",
                descriptionEn = "Maintain a 7-day literature learning streak.",
                icon = "local_fire_department",
                isUnlocked = streak >= 7,
                progress = (streak.toFloat() / 7f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "literature_explorer",
                titleTa = "இலக்கிய ஆய்வாளர்",
                titleEn = "Literature Explorer",
                descriptionTa = "10 செவ்வியல் இலக்கியப் பாடல்களை ஆராய்ந்தீர்கள்.",
                descriptionEn = "Explore 10 classical literature items.",
                icon = "auto_stories",
                isUnlocked = exploredCount >= 10,
                progress = (exploredCount.toFloat() / 10f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "word_learner",
                titleTa = "சொல் பயில்வோர்",
                titleEn = "Word Learner",
                descriptionTa = "25 இலக்கிய அரும்பதங்களைச் சேமித்தீர்கள்.",
                descriptionEn = "Learn and save 25 vocabulary words.",
                icon = "psychology",
                isUnlocked = vocabCount >= 25,
                progress = (vocabCount.toFloat() / 25f).coerceIn(0f, 1f)
            ),
            Badge(
                id = "tamil_learner",
                titleTa = "செம்மொழிச் செல்வர்",
                titleEn = "Tamil Learner",
                descriptionTa = "நிலை 5 முதுபுலவர் நிலையை அடைந்தீர்கள்.",
                descriptionEn = "Reach Level 5 Grand Master status.",
                icon = "emoji_events",
                isUnlocked = state.level >= 5 || xp >= 1000,
                progress = (xp.toFloat() / 1000f).coerceIn(0f, 1f)
            )
        )
    }

    private fun checkStreakAndDaily(earnedXp: Int, current: UserProfileState): Pair<UserProfileState, Boolean> {
        val today = getTodayDateString()
        val yesterday = getYesterdayDateString()
        
        var newStreak = current.currentStreak
        if (current.lastActivityDate.isEmpty()) {
            newStreak = 1
        } else if (current.lastActivityDate == yesterday) {
            newStreak += 1
        } else if (current.lastActivityDate != today) {
            newStreak = 1
        }
        val newLongestStreak = maxOf(current.longestStreak, newStreak)

        val isNewDay = current.lastDailyGoalDate != today
        val newDailyEarned = if (isNewDay) earnedXp else current.dailyEarnedXP + earnedXp
        val wasGoalAchieved = current.dailyEarnedXP >= current.dailyGoalXP
        val isGoalAchievedNow = newDailyEarned >= current.dailyGoalXP
        val justAchievedGoal = !wasGoalAchieved && isGoalAchievedNow

        val updated = current.copy(
            currentStreak = newStreak,
            longestStreak = newLongestStreak,
            streakDays = newStreak,
            lastActivityDate = today,
            dailyEarnedXP = newDailyEarned,
            lastDailyGoalDate = today
        )

        val p = "u_${activeUserId}_"
        prefs.edit()
            .putInt("${p}streak", newStreak)
            .putInt("${p}longest_streak", newLongestStreak)
            .putString("${p}last_activity_date", today)
            .putInt("${p}daily_earned_xp", newDailyEarned)
            .putString("${p}last_daily_date", today)
            .apply()

        return Pair(updated, justAchievedGoal)
    }

    fun recordPoemExplored(poem: LiteraryItem) {
        val current = _userProfile.value
        val isFirstTime = poem.id !in current.exploredPoemIds
        val earnedXp = if (isFirstTime) 5 else 0
        
        val updatedExplored = current.exploredPoemIds + poem.id
        val newXp = current.xp + earnedXp
        val newLevel = calculateLevel(newXp)

        val activity = UserActivityItem(
            type = "read",
            titleTa = "${poem.titleTa} படித்தீர்கள்",
            titleEn = "Read ${poem.titleEn}",
            icon = "auto_stories",
            xpEarned = earnedXp
        )

        val readingItem = ReadingHistoryItem(
            poemId = poem.id,
            titleTa = poem.titleTa,
            titleEn = poem.titleEn,
            workTitleTa = poem.workTitleTa,
            workTitleEn = poem.workTitleEn,
            lastViewedTimestamp = System.currentTimeMillis(),
            progressPercent = 100
        )
        val updatedReadingHistory = (listOf(readingItem) + current.readingHistory.filterNot { it.poemId == poem.id }).take(30)

        val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
        val oldBadges = current.badges
        val baseUpdated = stateAfterStreak.copy(
            xp = newXp,
            level = newLevel,
            levelTitleTa = getLevelTitle(newLevel),
            levelTitleEn = getLevelTitleEn(newLevel),
            exploredPoemIds = updatedExplored,
            literatureExploredCount = updatedExplored.size,
            readingHistory = updatedReadingHistory,
            recentActivities = (listOf(activity) + current.recentActivities).take(15)
        )

        val newBadges = evaluateBadges(baseUpdated)
        val newlyUnlockedBadge = newBadges.find { nb ->
            nb.isUnlocked && oldBadges.find { ob -> ob.id == nb.id }?.isUnlocked == false
        }

        val notification = if (earnedXp > 0) {
            XPNotification(amount = earnedXp, messageTa = "+$earnedXp XP பாடல் வாசிப்பு!", messageEn = "+$earnedXp XP Poem Read!", icon = "📖")
        } else null

        val finalState = baseUpdated.copy(
            badges = newBadges,
            activeXpNotification = notification,
            activeBadgeNotification = newlyUnlockedBadge
        )

        _userProfile.value = finalState

        val p = "u_${activeUserId}_"
        prefs.edit()
            .putInt("${p}xp", newXp)
            .putStringSet("${p}explored_ids", updatedExplored)
            .apply()

        saveReadingHistory(activeUserId, updatedReadingHistory)
        saveRecentActivities(activeUserId, finalState.recentActivities)
    }

    fun savePlaybackPosition(
        poem: LiteraryItem,
        positionSeconds: Int,
        totalDurationSeconds: Int
    ) {
        val current = _userProfile.value
        val isCompleted = positionSeconds >= (totalDurationSeconds * 0.85f).toInt() || (totalDurationSeconds > 0 && positionSeconds >= totalDurationSeconds - 2)
        val isFirstTimeCompletion = isCompleted && poem.id !in current.listenedPoemIds
        val earnedXp = if (isFirstTimeCompletion) 5 else 0

        val historyItem = ListeningHistoryItem(
            poemId = poem.id,
            titleTa = poem.titleTa,
            titleEn = poem.titleEn,
            workTitleTa = poem.workTitleTa,
            workTitleEn = poem.workTitleEn,
            playbackPositionSeconds = positionSeconds,
            totalDurationSeconds = if (totalDurationSeconds > 0) totalDurationSeconds else 45,
            lastListenedTimestamp = System.currentTimeMillis(),
            isCompleted = isCompleted
        )

        val updatedHistory = (listOf(historyItem) + current.listeningHistory.filterNot { it.poemId == poem.id }).take(20)
        val updatedListened = if (isCompleted) current.listenedPoemIds + poem.id else current.listenedPoemIds
        val updatedCompletedCount = if (isFirstTimeCompletion) current.completedAudioCount + 1 else current.completedAudioCount
        val updatedTotalTime = current.totalListeningTimeSeconds + 1
        val newXp = current.xp + earnedXp
        val newLevel = calculateLevel(newXp)

        val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
        val oldBadges = current.badges

        val activity = if (isFirstTimeCompletion) {
            UserActivityItem(
                type = "listen",
                titleTa = "${poem.titleTa} கேட்டீர்கள்",
                titleEn = "Listened to ${poem.titleEn}",
                icon = "headphones",
                xpEarned = earnedXp
            )
        } else null

        val baseUpdated = stateAfterStreak.copy(
            xp = newXp,
            level = newLevel,
            levelTitleTa = getLevelTitle(newLevel),
            levelTitleEn = getLevelTitleEn(newLevel),
            listeningHistory = updatedHistory,
            listenedPoemIds = updatedListened,
            itemsListenedCount = updatedListened.size,
            completedAudioCount = updatedCompletedCount,
            totalListeningTimeSeconds = updatedTotalTime,
            recentActivities = if (activity != null) (listOf(activity) + current.recentActivities).take(15) else current.recentActivities
        )

        val newBadges = evaluateBadges(baseUpdated)
        val newlyUnlockedBadge = newBadges.find { nb ->
            nb.isUnlocked && oldBadges.find { ob -> ob.id == nb.id }?.isUnlocked == false
        }

        val notification = if (earnedXp > 0) {
            XPNotification(amount = earnedXp, messageTa = "+$earnedXp XP ஒலிப்பதிவு கேட்டீர்கள்!", messageEn = "+$earnedXp XP Audio Listened!", icon = "🎧")
        } else null

        val finalState = baseUpdated.copy(
            badges = newBadges,
            activeXpNotification = notification,
            activeBadgeNotification = newlyUnlockedBadge
        )

        _userProfile.value = finalState

        val p = "u_${activeUserId}_"
        prefs.edit()
            .putInt("${p}pos_${poem.id}", positionSeconds)
            .putInt("${p}dur_${poem.id}", totalDurationSeconds)
            .putLong("${p}time_${poem.id}", System.currentTimeMillis())
            .putBoolean("${p}comp_${poem.id}", isCompleted)
            .putStringSet("${p}listened_ids", updatedListened)
            .putInt("${p}completed_audio_count", updatedCompletedCount)
            .putInt("${p}total_listening_time", updatedTotalTime)
            .putInt("${p}xp", newXp)
            .apply()

        saveListeningHistory(activeUserId, updatedHistory)
        if (activity != null) {
            saveRecentActivities(activeUserId, finalState.recentActivities)
        }
    }

    fun getSavedPlaybackPosition(poemId: String): Int {
        return prefs.getInt("u_${activeUserId}_pos_$poemId", 0)
    }

    fun recordPoemListened(poemId: String) {
        val current = _userProfile.value
        val isFirst = poemId !in current.listenedPoemIds
        val earnedXp = if (isFirst) 5 else 0
        val updatedListened = current.listenedPoemIds + poemId
        val updatedCompletedCount = if (isFirst) current.completedAudioCount + 1 else current.completedAudioCount
        val newXp = current.xp + earnedXp
        val newLevel = calculateLevel(newXp)

        val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
        val base = stateAfterStreak.copy(
            xp = newXp,
            level = newLevel,
            levelTitleTa = getLevelTitle(newLevel),
            levelTitleEn = getLevelTitleEn(newLevel),
            listenedPoemIds = updatedListened,
            itemsListenedCount = updatedListened.size,
            completedAudioCount = updatedCompletedCount
        )

        _userProfile.value = base.copy(badges = evaluateBadges(base))
        val p = "u_${activeUserId}_"
        prefs.edit()
            .putInt("${p}completed_audio_count", updatedCompletedCount)
            .putStringSet("${p}listened_ids", updatedListened)
            .putInt("${p}xp", newXp)
            .apply()
    }

    fun toggleBookmark(poemId: String) {
        val current = _userProfile.value
        val bookmarks = current.bookmarkedPoemIds.toMutableSet()
        if (bookmarks.contains(poemId)) {
            bookmarks.remove(poemId)
        } else {
            bookmarks.add(poemId)
        }
        val updated = current.copy(bookmarkedPoemIds = bookmarks)
        _userProfile.value = updated
        prefs.edit().putStringSet("u_${activeUserId}_bookmarks", bookmarks).apply()
    }

    fun addSavedWord(word: SavedWord) {
        val current = _userProfile.value
        if (current.savedVocabulary.none { it.word == word.word }) {
            val earnedXp = 2
            val updatedList = current.savedVocabulary + word
            val updatedXp = current.xp + earnedXp
            val updatedLevel = calculateLevel(updatedXp)

            val activity = UserActivityItem(
                type = "vocab",
                titleTa = "'${word.word}' அரும்பதம் சேமித்தீர்கள்",
                titleEn = "Saved '${word.word}' Vocabulary",
                icon = "psychology",
                xpEarned = earnedXp
            )

            val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
            val oldBadges = current.badges
            val base = stateAfterStreak.copy(
                savedVocabulary = updatedList,
                xp = updatedXp,
                level = updatedLevel,
                levelTitleTa = getLevelTitle(updatedLevel),
                levelTitleEn = getLevelTitleEn(updatedLevel),
                recentActivities = (listOf(activity) + current.recentActivities).take(15)
            )

            val newBadges = evaluateBadges(base)
            val newlyUnlockedBadge = newBadges.find { nb ->
                nb.isUnlocked && oldBadges.find { ob -> ob.id == nb.id }?.isUnlocked == false
            }

            val notification = XPNotification(
                amount = earnedXp,
                messageTa = "+$earnedXp XP அரும்பதம் கற்றீர்கள்!",
                messageEn = "+$earnedXp XP Vocabulary Learned!",
                icon = "🔤"
            )

            _userProfile.value = base.copy(
                badges = newBadges,
                activeXpNotification = notification,
                activeBadgeNotification = newlyUnlockedBadge
            )

            val p = "u_${activeUserId}_"
            prefs.edit().putInt("${p}xp", updatedXp).apply()
            saveSavedVocabulary(activeUserId, updatedList)
            saveRecentActivities(activeUserId, base.recentActivities)
        }
    }

    fun removeSavedWord(wordText: String) {
        val current = _userProfile.value
        val updatedList = current.savedVocabulary.filterNot { it.word == wordText }
        _userProfile.value = current.copy(savedVocabulary = updatedList)
        saveSavedVocabulary(activeUserId, updatedList)
    }

    fun recordQuizCompletion(quizTitleTa: String = "இலக்கியத் தேர்வு", quizTitleEn: String = "Literature Quiz", score: Int, totalQuestions: Int, isFirstTime: Boolean = true) {
        val current = _userProfile.value
        val earnedXp = if (isFirstTime) 20 else 5
        val updatedXp = current.xp + earnedXp
        val updatedLevel = calculateLevel(updatedXp)
        val updatedQuizCount = current.quizCompletedCount + 1
        val accuracy = if (totalQuestions > 0) (score * 100 / totalQuestions) else 100
        val updatedScorePercent = if (current.quizCompletedCount > 0) {
            ((current.quizScorePercentage * current.quizCompletedCount + accuracy) / updatedQuizCount)
        } else {
            accuracy
        }

        val activity = UserActivityItem(
            type = "quiz",
            titleTa = "$quizTitleTa முடித்தீர்கள் ($score/$totalQuestions)",
            titleEn = "Completed $quizTitleEn ($score/$totalQuestions)",
            icon = "school",
            xpEarned = earnedXp
        )

        val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
        val oldBadges = current.badges
        val base = stateAfterStreak.copy(
            xp = updatedXp,
            level = updatedLevel,
            levelTitleTa = getLevelTitle(updatedLevel),
            levelTitleEn = getLevelTitleEn(updatedLevel),
            quizCompletedCount = updatedQuizCount,
            quizScorePercentage = updatedScorePercent,
            recentActivities = (listOf(activity) + current.recentActivities).take(15)
        )

        val newBadges = evaluateBadges(base)
        val newlyUnlockedBadge = newBadges.find { nb ->
            nb.isUnlocked && oldBadges.find { ob -> ob.id == nb.id }?.isUnlocked == false
        }

        val notification = XPNotification(
            amount = earnedXp,
            messageTa = "+$earnedXp XP வினாடி வினா வெற்றி!",
            messageEn = "+$earnedXp XP Quiz Complete!",
            icon = "🏆"
        )

        _userProfile.value = base.copy(
            badges = newBadges,
            activeXpNotification = notification,
            activeBadgeNotification = newlyUnlockedBadge
        )

        val p = "u_${activeUserId}_"
        prefs.edit()
            .putInt("${p}xp", updatedXp)
            .putInt("${p}quiz_count", updatedQuizCount)
            .putInt("${p}quiz_score", updatedScorePercent)
            .apply()

        saveRecentActivities(activeUserId, base.recentActivities)
    }

    fun recordGrammarLessonOpened(lessonId: String) {
        val current = _userProfile.value
        val opened = current.grammarLessonsOpened.toMutableSet().apply { add(lessonId) }
        _userProfile.value = current.copy(grammarLessonsOpened = opened)
        prefs.edit().putStringSet("u_${activeUserId}_grammar_opened", opened).apply()
    }

    fun recordGrammarLessonCompleted(lessonId: String, lessonTitleTa: String = "இலக்கணப் பாடம்", lessonTitleEn: String = "Grammar Lesson") {
        val current = _userProfile.value
        val isFirst = lessonId !in current.grammarLessonsCompleted
        val earnedXp = if (isFirst) 10 else 0

        val completed = current.grammarLessonsCompleted.toMutableSet().apply { add(lessonId) }
        val updatedXp = current.xp + earnedXp
        val updatedLevel = calculateLevel(updatedXp)

        val activity = if (isFirst) {
            UserActivityItem(
                type = "grammar",
                titleTa = "$lessonTitleTa நிறைவு செய்தீர்கள்",
                titleEn = "Completed $lessonTitleEn",
                icon = "edit_note",
                xpEarned = earnedXp
            )
        } else null

        val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
        val oldBadges = current.badges
        val base = stateAfterStreak.copy(
            xp = updatedXp,
            level = updatedLevel,
            levelTitleTa = getLevelTitle(updatedLevel),
            levelTitleEn = getLevelTitleEn(updatedLevel),
            grammarLessonsCompleted = completed,
            recentActivities = if (activity != null) (listOf(activity) + current.recentActivities).take(15) else current.recentActivities
        )

        val newBadges = evaluateBadges(base)
        val newlyUnlockedBadge = newBadges.find { nb ->
            nb.isUnlocked && oldBadges.find { ob -> ob.id == nb.id }?.isUnlocked == false
        }

        val notification = if (earnedXp > 0) {
            XPNotification(
                amount = earnedXp,
                messageTa = "+$earnedXp XP இலக்கணப் பாடம் முடித்தீர்கள்!",
                messageEn = "+$earnedXp XP Grammar Lesson Completed!",
                icon = "✍️"
            )
        } else null

        _userProfile.value = base.copy(
            badges = newBadges,
            activeXpNotification = notification,
            activeBadgeNotification = newlyUnlockedBadge
        )

        val p = "u_${activeUserId}_"
        prefs.edit()
            .putStringSet("${p}grammar_completed", completed)
            .putInt("${p}xp", updatedXp)
            .apply()

        if (activity != null) {
            saveRecentActivities(activeUserId, base.recentActivities)
        }
    }

    fun recordGrammarPracticeAttempt() {
        val current = _userProfile.value
        val attempts = current.grammarPracticeAttempts + 1
        _userProfile.value = current.copy(grammarPracticeAttempts = attempts)
        prefs.edit().putInt("u_${activeUserId}_grammar_practice_attempts", attempts).apply()
    }

    fun recordGrammarQuizScore(lessonId: String, score: Int, lessonTitleTa: String = "இலக்கணத் தேர்வு", lessonTitleEn: String = "Grammar Quiz") {
        val current = _userProfile.value
        val isFirst = lessonId !in current.grammarQuizScores
        val earnedXp = if (isFirst) 20 else 5

        val updatedScores = current.grammarQuizScores.toMutableMap().apply { put(lessonId, score) }
        val completed = current.grammarLessonsCompleted.toMutableSet().apply { add(lessonId) }
        val updatedXp = current.xp + earnedXp
        val updatedLevel = calculateLevel(updatedXp)
        val updatedQuizCount = current.quizCompletedCount + 1

        val activity = UserActivityItem(
            type = "quiz",
            titleTa = "$lessonTitleTa முடித்தீர்கள் ($score/5)",
            titleEn = "Completed $lessonTitleEn ($score/5)",
            icon = "school",
            xpEarned = earnedXp
        )

        val (stateAfterStreak, _) = checkStreakAndDaily(earnedXp, current)
        val oldBadges = current.badges
        val base = stateAfterStreak.copy(
            xp = updatedXp,
            level = updatedLevel,
            levelTitleTa = getLevelTitle(updatedLevel),
            levelTitleEn = getLevelTitleEn(updatedLevel),
            grammarQuizScores = updatedScores,
            grammarLessonsCompleted = completed,
            quizCompletedCount = updatedQuizCount,
            recentActivities = (listOf(activity) + current.recentActivities).take(15)
        )

        val newBadges = evaluateBadges(base)
        val newlyUnlockedBadge = newBadges.find { nb ->
            nb.isUnlocked && oldBadges.find { ob -> ob.id == nb.id }?.isUnlocked == false
        }

        val notification = XPNotification(
            amount = earnedXp,
            messageTa = "+$earnedXp XP இலக்கணத் தேர்வு வெற்றி!",
            messageEn = "+$earnedXp XP Grammar Quiz Won!",
            icon = "🏆"
        )

        _userProfile.value = base.copy(
            badges = newBadges,
            activeXpNotification = notification,
            activeBadgeNotification = newlyUnlockedBadge
        )

        val p = "u_${activeUserId}_"
        prefs.edit()
            .putStringSet("${p}grammar_completed", completed)
            .putInt("${p}xp", updatedXp)
            .putInt("${p}quiz_count", updatedQuizCount)
            .apply()

        saveGrammarScores(activeUserId, updatedScores)
        saveRecentActivities(activeUserId, base.recentActivities)
    }

    fun setAppLanguage(language: AppLanguage) {
        val current = _userProfile.value
        val updatedSettings = current.userSettings.copy(language = language)
        _userProfile.value = current.copy(appLanguage = language, userSettings = updatedSettings)
        prefs.edit().putString("u_${activeUserId}_app_language", language.code).apply()
    }

    fun updateDailyGoal(goalXp: Int) {
        val current = _userProfile.value
        val updatedSettings = current.userSettings.copy(dailyGoalXP = goalXp)
        _userProfile.value = current.copy(dailyGoalXP = goalXp, userSettings = updatedSettings)
        prefs.edit().putInt("u_${activeUserId}_daily_goal_xp", goalXp).apply()
    }

    fun updateUserSettings(newSettings: UserSettings) {
        val current = _userProfile.value
        _userProfile.value = current.copy(
            appLanguage = newSettings.language,
            dailyGoalXP = newSettings.dailyGoalXP,
            userSettings = newSettings
        )
        val p = "u_${activeUserId}_"
        prefs.edit()
            .putString("${p}app_language", newSettings.language.code)
            .putString("${p}audio_voice", newSettings.audioVoice)
            .putFloat("${p}audio_speed", newSettings.audioSpeed)
            .putFloat("${p}audio_volume", newSettings.audioVolume)
            .putInt("${p}daily_goal_xp", newSettings.dailyGoalXP)
            .putBoolean("${p}notif_daily", newSettings.notifDailyLearning)
            .putBoolean("${p}notif_streak", newSettings.notifStreakReminder)
            .putBoolean("${p}notif_lit", newSettings.notifNewLiterature)
            .apply()
    }

    fun updateUserName(name: String) {
        val current = _userProfile.value
        _userProfile.value = current.copy(userName = name)
    }

    fun dismissXPNotification() {
        _userProfile.value = _userProfile.value.copy(activeXpNotification = null)
    }

    fun dismissBadgeNotification() {
        _userProfile.value = _userProfile.value.copy(activeBadgeNotification = null)
    }

    fun resetAllProgress() {
        val current = _userProfile.value
        val fresh = createFreshUserProfile(current.userId, current.userName, current.userEmail, current.appLanguage.code)
        _userProfile.value = fresh
    }

    // JSON Persistence helpers
    private fun saveSavedVocabulary(userId: String, list: List<SavedWord>) {
        try {
            val arr = JSONArray()
            for (item in list) {
                val obj = JSONObject()
                obj.put("word", item.word)
                obj.put("meaningTa", item.meaningTa)
                obj.put("meaningEn", item.meaningEn)
                obj.put("sourcePoemTitle", item.sourcePoemTitle)
                obj.put("poemId", item.poemId)
                obj.put("dateAdded", item.dateAdded)
                arr.put(obj)
            }
            prefs.edit().putString("u_${userId}_vocab_json", arr.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadSavedVocabulary(userId: String): List<SavedWord> {
        val raw = prefs.getString("u_${userId}_vocab_json", null) ?: return emptyList()
        val list = mutableListOf<SavedWord>()
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    SavedWord(
                        word = obj.getString("word"),
                        meaningTa = obj.getString("meaningTa"),
                        meaningEn = obj.getString("meaningEn"),
                        sourcePoemTitle = obj.optString("sourcePoemTitle", ""),
                        poemId = obj.optString("poemId", ""),
                        dateAdded = obj.optLong("dateAdded", System.currentTimeMillis())
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveReadingHistory(userId: String, list: List<ReadingHistoryItem>) {
        try {
            val arr = JSONArray()
            for (item in list) {
                val obj = JSONObject()
                obj.put("poemId", item.poemId)
                obj.put("titleTa", item.titleTa)
                obj.put("titleEn", item.titleEn)
                obj.put("workTitleTa", item.workTitleTa)
                obj.put("workTitleEn", item.workTitleEn)
                obj.put("lastViewedTimestamp", item.lastViewedTimestamp)
                obj.put("progressPercent", item.progressPercent)
                arr.put(obj)
            }
            prefs.edit().putString("u_${userId}_reading_json", arr.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadReadingHistory(userId: String): List<ReadingHistoryItem> {
        val raw = prefs.getString("u_${userId}_reading_json", null) ?: return emptyList()
        val list = mutableListOf<ReadingHistoryItem>()
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    ReadingHistoryItem(
                        poemId = obj.getString("poemId"),
                        titleTa = obj.getString("titleTa"),
                        titleEn = obj.getString("titleEn"),
                        workTitleTa = obj.getString("workTitleTa"),
                        workTitleEn = obj.getString("workTitleEn"),
                        lastViewedTimestamp = obj.optLong("lastViewedTimestamp", System.currentTimeMillis()),
                        progressPercent = obj.optInt("progressPercent", 100)
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveListeningHistory(userId: String, list: List<ListeningHistoryItem>) {
        try {
            val arr = JSONArray()
            for (item in list) {
                val obj = JSONObject()
                obj.put("poemId", item.poemId)
                obj.put("titleTa", item.titleTa)
                obj.put("titleEn", item.titleEn)
                obj.put("workTitleTa", item.workTitleTa)
                obj.put("workTitleEn", item.workTitleEn)
                obj.put("pos", item.playbackPositionSeconds)
                obj.put("dur", item.totalDurationSeconds)
                obj.put("time", item.lastListenedTimestamp)
                obj.put("comp", item.isCompleted)
                arr.put(obj)
            }
            prefs.edit().putString("u_${userId}_listening_json", arr.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadListeningHistory(userId: String): List<ListeningHistoryItem> {
        val raw = prefs.getString("u_${userId}_listening_json", null) ?: return emptyList()
        val list = mutableListOf<ListeningHistoryItem>()
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    ListeningHistoryItem(
                        poemId = obj.getString("poemId"),
                        titleTa = obj.getString("titleTa"),
                        titleEn = obj.getString("titleEn"),
                        workTitleTa = obj.getString("workTitleTa"),
                        workTitleEn = obj.getString("workTitleEn"),
                        playbackPositionSeconds = obj.optInt("pos", 0),
                        totalDurationSeconds = obj.optInt("dur", 45),
                        lastListenedTimestamp = obj.optLong("time", System.currentTimeMillis()),
                        isCompleted = obj.optBoolean("comp", false)
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveRecentActivities(userId: String, list: List<UserActivityItem>) {
        try {
            val arr = JSONArray()
            for (item in list) {
                val obj = JSONObject()
                obj.put("id", item.id)
                obj.put("type", item.type)
                obj.put("titleTa", item.titleTa)
                obj.put("titleEn", item.titleEn)
                obj.put("icon", item.icon)
                obj.put("xpEarned", item.xpEarned)
                obj.put("timestamp", item.timestamp)
                arr.put(obj)
            }
            prefs.edit().putString("u_${userId}_activities_json", arr.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadRecentActivities(userId: String): List<UserActivityItem> {
        val raw = prefs.getString("u_${userId}_activities_json", null) ?: return emptyList()
        val list = mutableListOf<UserActivityItem>()
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    UserActivityItem(
                        id = obj.optString("id", java.util.UUID.randomUUID().toString()),
                        type = obj.getString("type"),
                        titleTa = obj.getString("titleTa"),
                        titleEn = obj.getString("titleEn"),
                        icon = obj.optString("icon", "auto_stories"),
                        xpEarned = obj.optInt("xpEarned", 0),
                        timestamp = obj.optLong("timestamp", System.currentTimeMillis())
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveGrammarScores(userId: String, map: Map<String, Int>) {
        try {
            val obj = JSONObject()
            for ((k, v) in map) {
                obj.put(k, v)
            }
            prefs.edit().putString("u_${userId}_grammar_scores_json", obj.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadGrammarScores(userId: String): Map<String, Int> {
        val raw = prefs.getString("u_${userId}_grammar_scores_json", null) ?: return emptyMap()
        val map = mutableMapOf<String, Int>()
        try {
            val obj = JSONObject(raw)
            val keys = obj.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                map[k] = obj.getInt(k)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return map
    }
}
