package com.example.data.localization

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String) {
    EN("en", "English", "English"),
    TA("ta", "Tamil", "தமிழ்");

    companion object {
        fun fromCode(code: String): AppLanguage =
            values().find { it.code.equals(code, ignoreCase = true) } ?: EN
    }
}

object AppStrings {
    private val translationsEn = mapOf(
        "app_name" to "Tamizhosai",
        "app_tagline" to "Listen. Understand. Learn Tamil.",
        "nav_home" to "Home",
        "nav_explore" to "Explore",
        "nav_search" to "Search",
        "nav_ai" to "AI Scholar",
        "nav_profile" to "Profile",
        "listen" to "Listen",
        "pause" to "Pause",
        "read" to "Read",
        "share" to "Share",
        "today_selection" to "Today's Selection",
        "streak_badge" to "Days Streak",
        "explore_all_title" to "Explore All",
        "explore_all_sub" to "Sangam to Epics",
        "ai_scholar_title" to "Ask AI",
        "ai_scholar_sub" to "Tamil Scholar",
        "daily_quiz_title" to "Daily Vocabulary Quiz",
        "daily_quiz_sub" to "Test your classical Tamil words & meanings",
        "start_quiz_btn" to "Start Quiz (+20 XP)",
        "cont_listening_header" to "CONTINUE LISTENING",
        "categories_header" to "EXPLORE CATEGORIES",
        "view_all" to "View All",
        "popular_verses_header" to "MASTERPIECES OF TAMIL LITERATURE",
        "verse_of_day_title" to "Verse of the Day",
        "quick_audio" to "Quick Audio Recitation",
        "works_count" to "works",
        "verses_count" to "verses",
        "poet_label" to "Poet",
        "meter_label" to "Meter",
        "era_label" to "Era",
        "glossary_label" to "Glossary",
        "theme_label" to "Theme / Landscape",
        "context_label" to "Context / Setting",
        "source_label" to "Source Citation",
        "line_count" to "lines",
        "search_title" to "Literature Search",
        "search_subtitle" to "Search classical poems, verses, words, themes & authors",
        "search_placeholder" to "Search Tamil Literature...",
        "filter_all" to "All",
        "filter_works" to "Works",
        "filter_poems" to "Poems",
        "filter_verses" to "Verses",
        "filter_words" to "Words",
        "filter_themes" to "Themes",
        "filter_authors" to "Authors",
        "filter_category" to "Category",
        "filter_work" to "Literary Work",
        "filter_theme" to "Theme",
        "filter_author" to "Author",
        "filter_status" to "Content Status",
        "filter_audio" to "Audio Available",
        "popular_searches" to "Popular Searches",
        "all_poems" to "All Classical Poems",
        "search_results" to "Search Results",
        "results_found_suffix" to "results found",
        "result_found_singular" to "result found",
        "no_results_title" to "No literature found.",
        "no_results_sub" to "Try another Tamil word, English word, theme, or literary work.",
        "theme_love" to "Love / அன்பு",
        "theme_virtue" to "Virtue / அறம்",
        "theme_nature" to "Nature / இயற்கை",
        "theme_friendship" to "Friendship / நட்பு",
        "theme_war" to "War & Valour / போர்",
        "theme_wisdom" to "Wisdom / ஞானம்",
        "theme_philosophy" to "Philosophy / மெய்யியல்",
        "clear_filters" to "Reset Filters",
        "ai_title" to "Tamil Nanban",
        "ai_badge" to "AI Scholar",
        "ai_sub" to "Classical Tamil Literature AI Guide",
        "ai_thinking" to "Tamil Nanban is contemplating...",
        "ai_placeholder" to "Ask about classical poems, words, meters...",
        "send" to "Send",
        "suggested_prompts_title" to "Suggested Inquiries",
        "profile_title" to "Learning Profile",
        "profile_subtitle" to "Track your classical Tamil mastery & milestones",
        "profile_level_prefix" to "Level",
        "stat_streak" to "Streak",
        "stat_xp" to "Total Score",
        "stat_listened" to "Listened",
        "stat_quiz" to "Quiz Mastery",
        "profile_tab_words" to "Saved Words",
        "profile_tab_bookmarks" to "Bookmarks",
        "profile_tab_listening" to "Listening History",
        "profile_tab_badges" to "Badges",
        "empty_listening_desc" to "You have not listened to any recitations yet. Explore the literature catalog and tap listen!",
        "words_empty_title" to "No saved words yet",
        "words_empty_sub" to "Tap '+' on word glossaries while reading poems to save classical vocabulary.",
        "bookmarks_empty_title" to "No bookmarks yet",
        "bookmarks_empty_sub" to "Use the bookmark icon on poems to save them for easy access.",
        "badges_title" to "Achievements & Milestones",
        "original_text_title" to "Original Tamil Text",
        "simple_meaning_title" to "Simple Tamil Meaning",
        "commentary_title" to "Literary Commentary",
        "english_meaning_title" to "English Meaning & Translation",
        "word_glossary_title" to "Word Meanings (Glossary)",
        "theme_context_title" to "Theme, Context & Source",
        "related_literature_title" to "Related Classical Literature",
        "learn_poem_btn" to "Learn this Poem (Quiz • +20 XP)",
        "ask_ai_scholar_btn" to "Ask AI Scholar (Tamil Nanban)",
        "speed_normal" to "1.0x Normal",
        "quiz_title" to "Literature Quiz",
        "quiz_congrats" to "Congratulations! Quiz Completed!",
        "quiz_score_msg" to "questions answered correctly!",
        "xp_added" to "XP Added!",
        "quiz_complete" to "Complete",
        "question_prefix" to "Question",
        "explanation_label" to "Explanation",
        "quiz_submit" to "Submit Answer",
        "quiz_next" to "Next Question",
        "quiz_finish" to "View Results",
        "unlocked" to "Unlocked",
        "pts" to "pts",
        "transliteration_label" to "Transliteration",
        "learning_progress" to "Learning Progress",
        "day_streak" to "Day Streak",
        "completed_count" to "completed",
        "level_title_5" to "Grand Scholar",
        "level_title_4" to "Classical Researcher",
        "level_title_3" to "Avid Scholar",
        "level_title_2" to "Literature Explorer",
        "level_title_1" to "Tamil Beginner",
        "level_title_default" to "Tamil Beginner",
        "badge_desc_streak" to "Maintain a 7-day literature learning streak",
        "badge_desc_scholar" to "Reach 1,000 XP in Tamil literature study",
        "badge_desc_epics" to "Explore all Five Great Tamil Epics",
        "badge_desc_kural" to "Master 50 Thirukkural couplets with meaning",
        "tree_view_title" to "Tamil Classical Literature Hierarchy",
        "tree_view_subtitle" to "Sangam, Epics, Ethical, and Devotional heritage lineage",
        "tab_tree_view" to "Taxonomy Tree",
        "tab_grid_view" to "Categories Grid",
        "sangam_literature" to "Sangam Literature",
        "sangam_sub" to "Over 2000 years of classical Tamil poetic heritage",
        "ettuthokai_title" to "Ettuthokai (Eight Anthologies)",
        "ettuthokai_sub" to "8 Classical Akam and Puram Anthologies",
        "pathupattu_title" to "Pathupattu (Ten Idylls)",
        "pathupattu_sub" to "10 Long Narrative Poetic Masterpieces",
        "pathinenkilkanakku_title" to "Pathinenkilkanakku (18 Ethical Works)",
        "pathinenkilkanakku_sub" to "18 Didactic & Ethical Masterpieces",
        "five_great_epics_title" to "Five Great Epics",
        "five_great_epics_sub" to "Pancha Mahakavya of Classical Tamil",
        "other_classical_title" to "Other Classical Works",
        "other_classical_sub" to "Grammar, Bhakti & Universal Poetry",
        "expand_all" to "Expand All",
        "collapse_all" to "Collapse All",
        "explore_work" to "Explore Work",
        "tree_search_placeholder" to "Filter tree branches or works...",
        "status_verified" to "Verified Content",
        "status_placeholder" to "Demo Content",
        "badge_verified_full" to "Verified Classical Source",
        "badge_demo_full" to "Demo / Unverified Content",
        "ai_teacher_title" to "தமிழ் நண்பன்",
        "ai_teacher_header_sub" to "Your AI companion for Tamil Classical Literature",
        "ai_teacher_role_sub" to "Tamil Classical Literature AI Teacher",
        "ai_context_discussing" to "Discussing",
        "ai_clear_context" to "Clear context",
        "ai_clear_chat" to "Clear chat",
        "ai_level_beginner" to "Beginner",
        "ai_level_intermediate" to "Intermediate",
        "ai_level_detailed" to "Detailed",
        "ai_level_label" to "Explanation Level",
        "explore_poem_btn" to "Explore",
        "ask_tamil_nanban_btn" to "Ask தமிழ் நண்பன்",
        "audio_player_title" to "Tamil Classical Recitation",
        "audio_player_subtitle" to "Listen and follow the classical verses",
        "audio_available" to "Audio Available",
        "audio_coming_soon" to "🔒 Audio Coming Soon",
        "audio_coming_soon_desc" to "High-quality classical recitation for this work is currently in preparation.",
        "continue_from" to "Continue from",
        "speed" to "Speed",
        "volume" to "Volume",
        "replay" to "Replay",
        "next_track" to "Next",
        "prev_track" to "Previous",
        "mute" to "Mute",
        "unmute" to "Unmute",
        "loop_track" to "Loop Track",
        "audio_completed" to "✓ Listened",
        "stat_listening_time" to "Listening Time",
        "stat_completed_tracks" to "Listened Tracks",
        "continue_listening" to "Continue Listening",
        "continue_listening_empty" to "Start listening to classical Tamil poems below",
        "learn_tamil_grammar" to "Learn Tamil Grammar",
        "learn_tamil_grammar_sub" to "Lessons, rules, examples & practice",
        "grammar_title" to "Tamil Grammar",
        "grammar_subtitle" to "Learn Tamil grammar simply through lessons, examples and practice.",
        "grammar_categories" to "Grammar Categories",
        "grammar_progress_title" to "Your Grammar Progress",
        "grammar_lessons_stat" to "Grammar Lessons",
        "grammar_practice_stat" to "Grammar Practice",
        "grammar_quiz_score_stat" to "Grammar Quiz Score",
        "simple_explanation_label" to "Simple Explanation",
        "important_rules_label" to "Important Rules",
        "common_mistakes_label" to "Common Mistakes",
        "practice_btn" to "Practice",
        "quiz_btn" to "Quiz",
        "correct_answer_label" to "Correct Answer",
        "correct_badge" to "Correct ✅",
        "try_again_badge" to "Try Again ❌",
        "score_label" to "Score",
        "learn_grammar_from_this" to "Learn Grammar From This",
        "grammar_analysis_not_available" to "Grammar analysis not available for this item yet.",
        "grammar_explorer_title" to "Word Grammar Explorer",
        "grammar_explorer_desc" to "Enter any Tamil word to see root form, category, and grammatical analysis",
        "grammar_explorer_not_found" to "Grammar analysis not available for this word yet.",
        "grammar_explorer_placeholder" to "e.g. சென்றான், கற்க, யாதும், மரம்...",
        "demo_content_badge" to "Demo Content",
        "verified_content_badge" to "Verified Content",
        "ask_tamil_nanban" to "Ask தமிழ் நண்பன்",
        "grammar_search_category" to "Grammar",
        "literature_search_category" to "Literature",
        "continue_grammar_lesson" to "Continue Grammar",
        "recommended_grammar_lesson" to "Recommended Lesson",
        "explore_grammar_btn" to "Explore Grammar",
        "grammar_token_breakdown" to "Grammar Breakdown",
        "daily_goal" to "Daily Goal",
        "daily_goal_complete" to "Daily Goal Completed! 🎉",
        "daily_goal_target" to "Daily Target",
        "xp_needed_next_level" to "XP to Next Level",
        "level_progress" to "Level Progress",
        "current_level" to "Current Level",
        "current_streak" to "Current Streak",
        "longest_streak" to "Longest Streak",
        "recent_activity" to "Recent Learning Activity",
        "recent_activity_empty" to "Start reading, listening, or taking quizzes to record activity.",
        "badge_unlocked_title" to "Badge Unlocked! 🏆",
        "xp_earned_title" to "XP Earned! ⭐",
        "retry_quiz" to "Retry Quiz",
        "continue_learning" to "Continue Learning",
        "daily_quiz_practice" to "Daily Quiz Practice",
        "daily_quiz_practice_sub" to "5 questions to sharpen your Tamil grammar and literature skills",
        "reset_progress_title" to "Reset Learning Data",
        "reset_progress_msg" to "Are you sure you want to reset all your learning points, streak, and quiz scores?",
        "reset_progress_btn" to "Reset Progress",
        "cancel_btn" to "Cancel",
        "confirm_btn" to "Confirm",
        "badge_first_explorer_title" to "First Explorer",
        "badge_first_explorer_desc" to "Complete your first classical literature exploration",
        "badge_first_listener_title" to "First Listener",
        "badge_first_listener_desc" to "Listen to your first classical recitation",
        "badge_grammar_beginner_title" to "Grammar Beginner",
        "badge_grammar_beginner_desc" to "Complete your first Tamil grammar lesson",
        "badge_quiz_starter_title" to "Quiz Starter",
        "badge_quiz_starter_desc" to "Complete your first knowledge quiz",
        "badge_seven_day_learner_title" to "7-Day Learner",
        "badge_seven_day_learner_desc" to "Maintain a 7-day literature learning streak",
        "badge_literature_explorer_title" to "Literature Explorer",
        "badge_literature_explorer_desc" to "Explore 10 classical literature items",
        "badge_word_learner_title" to "Word Learner",
        "badge_word_learner_desc" to "Learn and save 25 vocabulary words",
        "badge_tamil_learner_title" to "Tamil Learner",
        "badge_tamil_learner_desc" to "Reach Level 5 Grand Master status",
        "activity_read_poem" to "Read Poem",
        "activity_listened_poem" to "Listened to Poem",
        "activity_grammar_lesson" to "Completed Grammar Lesson",
        "activity_quiz" to "Completed Quiz",
        "activity_vocab" to "Saved Vocabulary Word",
        "now_listening" to "Now Listening",
        "voice_settings" to "Audio & Voice Settings",
        "voice_selection" to "Tamil Voice",
        "voice_male" to "Male Voice",
        "voice_female" to "Female Voice",
        "no_tamil_voice_device" to "No suitable Tamil voice is available on this device.",
        "unable_to_play_audio" to "Unable to play audio. Please try again.",
        "tamil_voice_unavailable" to "Tamil voice is not available.",
        "audio_source_priority" to "Audio Source",
        "source_human_recorded" to "Verified Human Recitation",
        "source_verified_file" to "Verified Audio Recording",
        "source_approved_tts" to "Approved Tamil Voice (TTS)",
        "source_unavailable" to "Audio Unavailable",
        "speed" to "Speed",
        "volume" to "Volume",
        "available_voices" to "Available Voices",
        "default_tamil_voice" to "Default Tamil Voice (ta-IN)",
        "verified_content_coming_soon" to "Verified content will be added soon.",
        "audio_coming_soon_notice" to "Audio will be added soon.",
        "more_verified_literature_soon" to "More verified literature will be added soon.",
        "ai_unverified_context_notice" to "Verified information for this content is currently unavailable.",
        "source_label_pure" to "Source",
        "source_url_label" to "Source Archive",
        "validation_status" to "Validation Status",
        "status_unavailable" to "Unavailable",
        
        // Auth & Onboarding Strings
        "welcome_title" to "Welcome to Tamizhosai!",
        "welcome_subtitle" to "Listen • Understand • Learn Tamil",
        "btn_login" to "Log In",
        "btn_signup" to "Sign Up",
        "btn_create_account" to "Create an account",
        "btn_create_account_submit" to "Create your account",
        "already_have_account" to "Already have an account? Log in",
        "dont_have_account" to "Don't have an account? Create one",
        "forgot_password" to "Forgot password?",
        "forgot_password_title" to "Reset Password",
        "forgot_password_desc" to "Enter your registered email and your new password to reset your access.",
        "reset_password_btn" to "Reset Password",
        "field_name" to "Name",
        "field_email" to "Email",
        "field_password" to "Password",
        "field_confirm_password" to "Confirm Password",
        "field_new_password" to "New Password",
        "preferred_language" to "Preferred Language",
        "val_enter_name" to "Please enter your name.",
        "val_enter_email" to "Please enter your email.",
        "val_valid_email" to "Please enter a valid email.",
        "val_enter_password" to "Please enter your password.",
        "val_short_password" to "Password must be at least 6 characters.",
        "val_passwords_mismatch" to "Passwords do not match.",
        "val_invalid_credentials" to "Email or password is incorrect.",
        "val_account_exists" to "An account with this email already exists.",
        "val_account_not_found" to "No account found with this email.",
        "password_reset_success" to "Password has been reset successfully!",
        "account_created_success" to "Account created successfully!",
        
        // Home Screen Personalized UX
        "home_welcome_first_title" to "Welcome to Tamizhosai! 👋",
        "home_welcome_first_subtitle" to "Listen to a piece of Tamil literature and start learning.",
        "home_welcome_first_empty_hint" to "You haven't started anything yet. Pick something and start learning today.",
        "home_welcome_returning_title" to "Welcome back!",
        "home_welcome_returning_subtitle" to "Continue where you left off.",
        "home_greeting_what_to_learn" to "What would you like to learn today?",
        "btn_start_exploring" to "Start Exploring",
        "btn_learn_grammar" to "Learn Grammar",
        "continue_reading_header" to "CONTINUE READING",
        "continue_reading_empty" to "Open classical verses from Explore to track your reading history.",
        "greeting_hello" to "Welcome",
        "greeting_morning" to "Good Morning",
        "greeting_afternoon" to "Good Afternoon",
        "greeting_evening" to "Good Evening",
        
        // Personal Vocabulary & History
        "words_learned_title" to "Words Learned",
        "recently_read_title" to "Recently Read",
        "grammar_progress_title_section" to "Grammar Progress",
        "word_learned_date_prefix" to "Learned on",
        "found_in_work_prefix" to "Literary Work",
        "btn_learn_word" to "Learn this word",
        "word_learned_toast" to "Added to Words Learned!",
        "reading_history_empty" to "You have not read any classical items yet. Explore the literature catalog and start reading!",
        
        // Settings Strings
        "settings_title" to "Settings",
        "settings_language" to "Language",
        "settings_language_desc" to "App interface language (Original classical Tamil texts remain unchanged)",
        "settings_audio" to "Audio Settings",
        "settings_audio_voice" to "Voice Selection",
        "settings_audio_speed" to "Playback Speed",
        "settings_audio_volume" to "Volume",
        "settings_learning" to "Learning Settings",
        "settings_daily_goal" to "Daily Goal Target",
        "settings_notifications" to "Notifications",
        "settings_notif_daily" to "Daily learning reminder",
        "settings_notif_streak" to "Streak reminder",
        "settings_notif_literature" to "New literature notification",
        "settings_account" to "Account",
        "settings_account_name" to "Name",
        "settings_account_email" to "Email",
        "settings_account_edit_name" to "Edit Name",
        "settings_account_change_pwd" to "Change Password",
        "settings_privacy" to "Privacy",
        "settings_privacy_desc" to "Your learning progress is used to remember what you have read, listened to and learned.",
        "settings_about" to "About Tamizhosai",
        "settings_about_desc" to "A learning platform to listen to, read, understand and learn Tamil Classical Literature.",
        "settings_about_aurex" to "Aurex'26",
        "settings_logout" to "Log Out",
        "logout_confirm_title" to "Are you sure you want to log out?",
        "logout_confirm_desc" to "Your learning progress and personal milestones will be safely preserved.",
        "btn_logout" to "Log Out",
        "btn_cancel" to "Cancel",
        "btn_save" to "Save",
        "btn_update" to "Update"
    )

    private val translationsTa = mapOf(
        "app_name" to "தமிழோசை",
        "app_tagline" to "கேளுங்கள். உணருங்கள். தமிழைக் கற்க.",
        "nav_home" to "முகப்பு",
        "nav_explore" to "ஆராய்க",
        "nav_search" to "தேடல்",
        "nav_ai" to "தமிழ் நண்பன்",
        "nav_profile" to "சுயவிவரம்",
        "listen" to "கேட்க",
        "pause" to "நிறுத்து",
        "read" to "படிக்க",
        "share" to "பகிர்",
        "today_selection" to "இன்றைய தெரிவு",
        "streak_badge" to "நாட்கள் தொடர்",
        "explore_all_title" to "அனைத்தும் காண்க",
        "explore_all_sub" to "சங்கம் முதல் காப்பியம்",
        "ai_scholar_title" to "தமிழ் நண்பன்",
        "ai_scholar_sub" to "இலக்கிய ஆசான்",
        "daily_quiz_title" to "அரும்பதத் தேர்வு",
        "daily_quiz_sub" to "செவ்வியல் சொற்களையும் பொருளையும் சோதிக்கவும்",
        "start_quiz_btn" to "தேர்வைத் தொடங்குக (+20 XP)",
        "cont_listening_header" to "தொடர்ந்து கேட்க",
        "categories_header" to "இலக்கியப் பிரிவுகள்",
        "view_all" to "அனைத்தும்",
        "popular_verses_header" to "செவ்வியல் தமிழ் இலக்கிய நயங்கள்",
        "verse_of_day_title" to "இன்றைய சிறப்புக் கவிதை",
        "quick_audio" to "விரைவு ஒலிபெயர்ப்பு",
        "works_count" to "நூல்கள்",
        "verses_count" to "பாடல்கள்",
        "poet_label" to "புலவர்",
        "meter_label" to "பாவகை",
        "era_label" to "காலம்",
        "glossary_label" to "அரும்பதவுரை",
        "theme_label" to "திணை / பாடுபொருள்",
        "context_label" to "துறை / சூழல்",
        "source_label" to "ஆதாரம் (நூல் குறிப்பு)",
        "line_count" to "வரிகள்",
        "search_title" to "இலக்கியத் தேடல்",
        "search_subtitle" to "பாடல்கள், வரிகள், அரும்பதங்கள், திணைகள், புலவர்களைத் தேடுக",
        "search_placeholder" to "தமிழ் இலக்கியத்தைத் தேடுங்கள்...",
        "filter_all" to "அனைத்தும்",
        "filter_works" to "நூல்கள்",
        "filter_poems" to "பாடல்கள்",
        "filter_verses" to "வரிகள்",
        "filter_words" to "சொற்கள்",
        "filter_themes" to "திணைகள் / பாடுபொருள்",
        "filter_authors" to "புலவர்கள்",
        "filter_category" to "பிரிவு",
        "filter_work" to "இலக்கிய நூல்",
        "filter_theme" to "கருப்பொருள் / திணை",
        "filter_author" to "புலவர்",
        "filter_status" to "சரிபார்ப்பு நிலை",
        "filter_audio" to "ஒலிப்பதிவு உள்ளது",
        "popular_searches" to "பிரபலமான தேடல்கள்",
        "all_poems" to "அனைத்துப் பாடல்கள்",
        "search_results" to "தேடல் முடிவுகள்",
        "results_found_suffix" to "முடிவுகள் கிடைத்தன",
        "result_found_singular" to "முடிவு கிடைத்தது",
        "no_results_title" to "இலக்கியம் எதுவும் கிடைக்கவில்லை.",
        "no_results_sub" to "வேறு தமிழ் சொல், ஆங்கில சொல், கருத்து அல்லது இலக்கியப் பெயரை முயற்சிக்கவும்.",
        "theme_love" to "அன்பு / காதல்",
        "theme_virtue" to "அறம் / ஒழுக்கம்",
        "theme_nature" to "இயற்கை / ஐந்திணை",
        "theme_friendship" to "நட்பு / தோழமை",
        "theme_war" to "போர் / வீரம்",
        "theme_wisdom" to "ஞானம் / கல்வி",
        "theme_philosophy" to "மெய்யியல் / தத்துவம்",
        "clear_filters" to "வடிகட்டிகளை நீக்குக",
        "ai_title" to "தமிழ் நண்பன்",
        "ai_badge" to "AI ஆசான்",
        "ai_sub" to "செவ்வியல் தமிழ் இலக்கிய வழிகாட்டி",
        "ai_thinking" to "தமிழ் நண்பன் சிந்திக்கிறார்...",
        "ai_placeholder" to "இலக்கிய ஐயங்களைக் கேளுங்கள்...",
        "send" to "அனுப்பு",
        "suggested_prompts_title" to "பரிந்துரைக்கப்பட்ட வினாக்கள்",
        "profile_title" to "கற்றல் விவரம்",
        "profile_subtitle" to "உங்கள் தமிழ் இலக்கிய சாதனைகள் மற்றும் முன்னேற்றம்",
        "profile_level_prefix" to "நிலை",
        "stat_streak" to "தொடர் கற்றல்",
        "stat_xp" to "மொத்தப் புள்ளிகள்",
        "stat_listened" to "கேட்டவை",
        "stat_quiz" to "தேர்வுத் திறன்",
        "profile_tab_words" to "கற்ற சொற்கள்",
        "profile_tab_bookmarks" to "விருப்பப் பாடல்கள்",
        "profile_tab_listening" to "கேட்டவை",
        "profile_tab_badges" to "விருதுகள்",
        "empty_listening_desc" to "நீங்கள் இன்னும் எந்தப் பாடலின் ஒலிப்பதிவையும் கேட்கவில்லை. இலக்கியப் பட்டியலிலிருந்து கேட்டு மகிழுங்கள்!",
        "words_empty_title" to "சேமிக்கப்பட்ட சொற்கள் இல்லை",
        "words_empty_sub" to "பாடல்களைப் படிக்கும்போது '+' குறியீட்டைத் தட்டி அரும்பதங்களைச் சேமித்துக் கொள்ளலாம்.",
        "bookmarks_empty_title" to "விருப்பப் பாடல்கள் இல்லை",
        "bookmarks_empty_sub" to "பாடல்களைச் சேமிக்க புக்மார்க் குறியீட்டைப் பயன்படுத்தவும்.",
        "badges_title" to "வெற்றிகள் மற்றும் விருதுகள்",
        "original_text_title" to "தூய தமிழ் மூலப் பாடல்",
        "simple_meaning_title" to "எளிய தமிழ் உரை",
        "commentary_title" to "விளக்கவுரை",
        "english_meaning_title" to "ஆங்கில உரை & மொழிபெயர்ப்பு",
        "word_glossary_title" to "சொற்பொருள் (அரும்பத உரை)",
        "theme_context_title" to "திணை, துறை & பின்னணி",
        "related_literature_title" to "தொடர்புடைய இலக்கியங்கள்",
        "learn_poem_btn" to "இப்பாடலைக் கற்க (தேர்வு • +20 XP)",
        "ask_ai_scholar_btn" to "தமிழ் நண்பனிடம் கேட்க (AI ஆசான்)",
        "speed_normal" to "1.0x இயல்பு",
        "quiz_title" to "கற்றல் தேர்வு",
        "quiz_congrats" to "வாழ்த்துகள்! நற்றமிழ்த் தேர்வில் வெற்றி!",
        "quiz_score_msg" to "வினாக்களுக்குச் சரியான விடை!",
        "xp_added" to "XP சேர்க்கப்பட்டது!",
        "quiz_complete" to "முடிக்க",
        "question_prefix" to "வினா",
        "explanation_label" to "விளக்கம்",
        "quiz_submit" to "விடையைச் சரிபார்",
        "quiz_next" to "அடுத்த வினா",
        "quiz_finish" to "முடிவுகளைக் காண்க",
        "unlocked" to "வெற்றி",
        "pts" to "புள்ளிகள்",
        "transliteration_label" to "ஒலிபெயர்ப்பு",
        "learning_progress" to "கற்றல் முன்னேற்றம்",
        "day_streak" to "நாட்கள் தொடர்",
        "completed_count" to "நிறைவுற்றவை",
        "level_title_5" to "முதுபுலவர்",
        "level_title_4" to "செம்மொழி ஆய்வாளர்",
        "level_title_3" to "தமிழ் மாணவர்",
        "level_title_2" to "இலக்கிய ஆர்வலர்",
        "level_title_1" to "தமிழ் தொடக்கநிலை",
        "level_title_default" to "தமிழ் தொடக்கநிலை",
        "badge_desc_streak" to "7 நாட்கள் தொடர்ந்து தமிழ் இலக்கியம் கற்றல்",
        "badge_desc_scholar" to "தமிழ் இலக்கியப் படிப்பில் 1,000 XP அடைதல்",
        "badge_desc_epics" to "ஐம்பெருங் காப்பியங்களின் பாடல்களைக் கற்றல்",
        "badge_desc_kural" to "50 திருக்குறள்களைப் பொருளுடன் கற்றல்",
        "tree_view_title" to "தமிழ் செவ்வியல் இலக்கிய மரபு வரைபடம்",
        "tree_view_subtitle" to "சங்க இலக்கியம், காப்பியம், அறநெறி & பக்தி மரபு வரிசை",
        "tab_tree_view" to "மரபு வரைபடம்",
        "tab_grid_view" to "பிரிவுகள் கட்டம்",
        "sangam_literature" to "சங்க இலக்கியம்",
        "sangam_sub" to "ஈராயிரம் ஆண்டுகளுக்கு முற்பட்ட சங்கத் தமிழ் பொக்கிஷம்",
        "ettuthokai_title" to "எட்டுத்தொகை",
        "ettuthokai_sub" to "8 அகம் மற்றும் புறம் சார்ந்த செய்யுள் தொகுப்புகள்",
        "pathupattu_title" to "பத்துப்பாட்டு",
        "pathupattu_sub" to "10 நீண்ட சங்க அகவற்பா நெடும் பாடல்கள்",
        "pathinenkilkanakku_title" to "பதினெண்கீழ்க்கணக்கு",
        "pathinenkilkanakku_sub" to "18 நீதி, அறநெறி மற்றும் வாழ்வியல் நூல்கள்",
        "five_great_epics_title" to "ஐம்பெருங் காப்பியங்கள்",
        "five_great_epics_sub" to "தமிழின் தலைசிறந்த பேரிலக்கியக் காப்பியங்கள்",
        "other_classical_title" to "பிற செவ்வியல் நூல்கள்",
        "other_classical_sub" to "இலக்கணம், பக்தி & பொதுமைப் பாடல்கள்",
        "expand_all" to "அனைத்தும் விரி",
        "collapse_all" to "அனைத்தும் சுருக்கு",
        "explore_work" to "நூலைக் காண்க",
        "tree_search_placeholder" to "மரபுப் பிரிவுகள் அல்லது நூல்களைத் தேடுக...",
        "status_verified" to "சரிபார்க்கப்பட்டது",
        "status_placeholder" to "மாதிரிப் பதிவு",
        "badge_verified_full" to "சரிபார்க்கப்பட்ட செவ்வியல் உரை",
        "badge_demo_full" to "மாதிரிப் பதிவு / மாதிரி உள்ளடக்கம்",
        "ai_teacher_title" to "தமிழ் நண்பன்",
        "ai_teacher_header_sub" to "தமிழ் செவ்வியல் இலக்கியத்திற்கான உங்கள் AI நண்பன்",
        "ai_teacher_role_sub" to "தமிழ் செவ்வியல் இலக்கிய ஆசான்",
        "ai_context_discussing" to "கலந்துரையாடல்",
        "ai_clear_context" to "சூழலை நீக்குக",
        "ai_clear_chat" to "உரையாடலை அழிக்க",
        "ai_level_beginner" to "தொடக்கநிலை",
        "ai_level_intermediate" to "இடைநிலை",
        "ai_level_detailed" to "விரிவான விளக்கம்",
        "ai_level_label" to "விளக்க நிலை",
        "explore_poem_btn" to "பார்க்க",
        "ask_tamil_nanban_btn" to "தமிழ் நண்பனிடம் கேளுங்கள்",
        "audio_player_title" to "செவ்வியல் தமிழ் ஒலிபெயர்ப்பு",
        "audio_player_subtitle" to "செவ்வியல் வரிகளைக் கேட்டுப் பயில்க",
        "audio_available" to "ஒலிப்பதிவு உள்ளது",
        "audio_coming_soon" to "🔒 ஒலி பதிவு விரைவில் வரும்",
        "audio_coming_soon_desc" to "இப்பாடலுக்கான தூய செம்மொழி ஒலிப்பதிவு விரைவில் இணைக்கப்படும்.",
        "continue_from" to "முதல் தொடரவும்",
        "speed" to "வேகம்",
        "volume" to "ஒலி அளவு",
        "replay" to "மீண்டும் கேட்க",
        "next_track" to "அடுத்து",
        "prev_track" to "முந்தையது",
        "mute" to "ஒலியை நிறுத்து",
        "unmute" to "ஒலியை இயக்கு",
        "loop_track" to "தொடர் இயக்கம்",
        "audio_completed" to "✓ கேட்டவை",
        "stat_listening_time" to "கேட்கும் நேரம்",
        "stat_completed_tracks" to "கேட்ட பாடல்கள்",
        "continue_listening" to "தொடர்ந்து கேட்க",
        "continue_listening_empty" to "கீழே உள்ள சங்கப் பாடல்களைக் கேட்டுப் பயிலத் தொடங்குங்கள்",
        "learn_tamil_grammar" to "தமிழ் இலக்கணம் கற்க",
        "learn_tamil_grammar_sub" to "பாடங்கள், விதிகள், எளிய எடுத்துக்காட்டுகள் & பயிற்சி",
        "grammar_title" to "தமிழ் இலக்கணம்",
        "grammar_subtitle" to "எளிமையாக கற்று, பயிற்சி செய்து, தமிழை சிறப்பாகப் புரிந்துகொள்ளுங்கள்.",
        "grammar_categories" to "இலக்கணப் பிரிவுகள்",
        "grammar_progress_title" to "உங்கள் இலக்கண முன்னேற்றம்",
        "grammar_lessons_stat" to "இலக்கணப் பாடங்கள்",
        "grammar_practice_stat" to "இலக்கண பயிற்சிகள்",
        "grammar_quiz_score_stat" to "வினாடி வினா மதிப்பெண்",
        "simple_explanation_label" to "எளிய விளக்கம்",
        "important_rules_label" to "முக்கிய விதிகள்",
        "common_mistakes_label" to "தவிர்க்க வேண்டிய தவறுகள்",
        "practice_btn" to "பயிற்சி",
        "quiz_btn" to "வினாடி வினா",
        "correct_answer_label" to "சரியான பதில்",
        "correct_badge" to "சரியான பதில் ✅",
        "try_again_badge" to "மீண்டும் முயற்சிக்கவும் ❌",
        "score_label" to "மதிப்பெண்",
        "learn_grammar_from_this" to "இந்த இலக்கியத்திலிருந்து இலக்கணம் கற்க",
        "grammar_analysis_not_available" to "இந்த உரைக்கான இலக்கண பகுப்பாய்வு இன்னும் கிடைக்கவில்லை.",
        "grammar_explorer_title" to "இலக்கண சொல் ஆய்வாளர்",
        "grammar_explorer_desc" to "வேர்ச்சொல், இலக்கண வகை மற்றும் விளக்கத்தைக் காண ஏதேனும் ஒரு சொல்லை உள்ளிடுக",
        "grammar_explorer_not_found" to "இச்சொல்லுக்கான இலக்கண பகுப்பாய்வு இன்னும் கிடைக்கவில்லை.",
        "grammar_explorer_placeholder" to "எ.கா: சென்றான், கற்க, யாதும், மரம்...",
        "demo_content_badge" to "மாதிரி உள்ளடக்கம்",
        "verified_content_badge" to "சரிபார்க்கப்பட்ட உள்ளடக்கம்",
        "ask_tamil_nanban" to "தமிழ் நண்பனிடம் கேளுங்கள்",
        "grammar_search_category" to "இலக்கணம்",
        "literature_search_category" to "இலக்கியம்",
        "continue_grammar_lesson" to "தொடர்க",
        "recommended_grammar_lesson" to "பரிந்துரைக்கப்படும் பாடம்",
        "explore_grammar_btn" to "இலக்கணம் கற்க",
        "grammar_token_breakdown" to "இலக்கணப் பகுப்பாய்வு",
        "daily_goal" to "இன்றைய இலக்கு",
        "daily_goal_complete" to "இன்றைய இலக்கு முடிந்தது! 🎉",
        "daily_goal_target" to "இலக்கு",
        "xp_needed_next_level" to "அடுத்த நிலைக்கான XP",
        "level_progress" to "நிலை முன்னேற்றம்",
        "current_level" to "நடப்பு நிலை",
        "current_streak" to "நடப்பு தொடர்",
        "longest_streak" to "அதிகபட்ச தொடர்",
        "recent_activity" to "சமீபத்திய கற்றல் செயல்பாடுகள்",
        "recent_activity_empty" to "பாடல்களைப் படிக்கவும், கேட்கவும் அல்லது தேர்வுகளில் பங்கேற்கவும்.",
        "badge_unlocked_title" to "புதிய விருது வென்றீர்கள்! 🏆",
        "xp_earned_title" to "XP சேர்க்கப்பட்டது! ⭐",
        "retry_quiz" to "மீண்டும் முயற்சி",
        "continue_learning" to "தொடர்ந்து கற்க",
        "daily_quiz_practice" to "தினசரி வினாடி வினா",
        "daily_quiz_practice_sub" to "தமிழ் இலக்கணம் மற்றும் இலக்கியத் திறனை மேம்படுத்த 5 வினாக்கள்",
        "reset_progress_title" to "கற்றல் நிலையை மீட்டமைக்க",
        "reset_progress_msg" to "உங்கள் கற்றல் புள்ளிகள், தொடர் மற்றும் தேர்வு முடிவுகள் அனைத்தையும் மீட்டமைக்க விரும்புகிறீர்களா?",
        "reset_progress_btn" to "மீட்டமைக்க",
        "cancel_btn" to "ரத்து செய்",
        "confirm_btn" to "உறுதி செய்",
        "badge_first_explorer_title" to "முதல் ஆராய்ச்சியாளர்",
        "badge_first_explorer_desc" to "முதல் சங்க இலக்கியப் பாடலைக் கற்றுணர்ந்தீர்கள்",
        "badge_first_listener_title" to "முதல் கேட்பாளர்",
        "badge_first_listener_desc" to "முதல் செம்மொழி ஒலிப்பதிவைக் கேட்டீர்கள்",
        "badge_grammar_beginner_title" to "இலக்கண தொடக்கநிலை",
        "badge_grammar_beginner_desc" to "முதல் தமிழ் இலக்கணப் பாடத்தை நிறைவு செய்தீர்கள்",
        "badge_quiz_starter_title" to "வினாடி வினா தொடக்கம்",
        "badge_quiz_starter_desc" to "முதல் வினாடி வினா தேர்வை முடித்தீர்கள்",
        "badge_seven_day_learner_title" to "7 நாள் தொடர் கற்போர்",
        "badge_seven_day_learner_desc" to "7 நாட்கள் தொடர்ந்து தமிழ் பயின்றீர்கள்",
        "badge_literature_explorer_title" to "இலக்கிய ஆய்வாளர்",
        "badge_literature_explorer_desc" to "10 செவ்வியல் இலக்கியப் பாடல்களை ஆராய்ந்தீர்கள்",
        "badge_word_learner_title" to "சொல் பயில்வோர்",
        "badge_word_learner_desc" to "25 இலக்கிய அரும்பதங்களைச் சேமித்தீர்கள்",
        "badge_tamil_learner_title" to "செம்மொழிச் செல்வர்",
        "badge_tamil_learner_desc" to "நிலை 5 முதுபுலவர் நிலையை அடைந்தீர்கள்",
        "activity_read_poem" to "பாடல் வாசிப்பு",
        "activity_listened_poem" to "பாடல் ஒலிப்பதிவு",
        "activity_grammar_lesson" to "இலக்கணப் பாடம்",
        "activity_quiz" to "வினாடி வினா தேர்வு",
        "activity_vocab" to "அரும்பதம் சேமிப்பு",
        "now_listening" to "கேட்டுக்கொண்டிருக்கிறது",
        "voice_settings" to "குரல் அமைப்புகள்",
        "voice_selection" to "தமிழ் குரல்",
        "voice_male" to "ஆண் குரல்",
        "voice_female" to "பெண் குரல்",
        "no_tamil_voice_device" to "இந்த சாதனத்தில் தமிழ் குரல் கிடைக்கவில்லை.",
        "unable_to_play_audio" to "ஒலியை இயக்க முடியவில்லை. மீண்டும் முயற்சிக்கவும்.",
        "tamil_voice_unavailable" to "தமிழ் குரல் கிடைக்கவில்லை.",
        "audio_source_priority" to "ஒலி ஆதாரம்",
        "source_human_recorded" to "சரிபார்க்கப்பட்ட மனிதக் குரல் பதிவு",
        "source_verified_file" to "சரிபார்க்கப்பட்ட ஒலிப்பதிவு",
        "source_approved_tts" to "சரிபார்க்கப்பட்ட தமிழ் குரல் (TTS)",
        "source_unavailable" to "ஒலி கிடைக்கவில்லை",
        "speed" to "வேகம்",
        "volume" to "ஒலியளவு",
        "available_voices" to "கிடைக்கும் குரல்கள்",
        "default_tamil_voice" to "இயல்புநிலை தமிழ் குரல் (ta-IN)",
        "verified_content_coming_soon" to "சரிபார்க்கப்பட்ட உள்ளடக்கம் விரைவில் சேர்க்கப்படும்.",
        "audio_coming_soon_notice" to "ஒலி பதிவு விரைவில் சேர்க்கப்படும்.",
        "more_verified_literature_soon" to "மேலும் சரிபார்க்கப்பட்ட இலக்கியங்கள் விரைவில் சேர்க்கப்படும்.",
        "ai_unverified_context_notice" to "இந்த தகவலுக்கான சரிபார்க்கப்பட்ட உள்ளடக்கம் தற்போது கிடைக்கவில்லை.",
        "source_label_pure" to "மூலம்",
        "source_url_label" to "மூல இணையத்தளம்",
        "validation_status" to "சரிபார்ப்பு நிலை",
        "status_unavailable" to "கிடைக்கவில்லை",
        
        // Auth & Onboarding Strings
        "welcome_title" to "தமிழோசைக்கு வரவேற்கிறோம்!",
        "welcome_subtitle" to "கேளுங்கள் • புரிந்து கொள்ளுங்கள் • தமிழைக் கற்றுக் கொள்ளுங்கள்",
        "btn_login" to "உள்நுழைக",
        "btn_signup" to "பதிவு செய்க",
        "btn_create_account" to "புதிய கணக்கை உருவாக்குங்கள்",
        "btn_create_account_submit" to "கணக்கை உருவாக்குங்கள்",
        "already_have_account" to "கணக்கு உள்ளது? உள்நுழைக",
        "dont_have_account" to "கணக்கு இல்லையா? புதிய கணக்கை உருவாக்குங்கள்",
        "forgot_password" to "கடவுச்சொல்லை மறந்துவிட்டீர்களா?",
        "forgot_password_title" to "கடவுச்சொல்லை மீட்டமைக்கவும்",
        "forgot_password_desc" to "உங்கள் பதிவுசெய்த மின்னஞ்சல் மற்றும் புதிய கடவுச்சொல்லை உள்ளிட்டு மீட்டமைக்கலாம்.",
        "reset_password_btn" to "கடவுச்சொல்லை மீட்டமைக்கவும்",
        "field_name" to "பெயர்",
        "field_email" to "மின்னஞ்சல்",
        "field_password" to "கடவுச்சொல்",
        "field_confirm_password" to "கடவுச்சொல்லை உறுதிப்படுத்தவும்",
        "field_new_password" to "புதிய கடவுச்சொல்",
        "preferred_language" to "விருப்ப மொழி",
        "val_enter_name" to "பெயரை உள்ளிடவும்.",
        "val_enter_email" to "மின்னஞ்சலை உள்ளிடவும்.",
        "val_valid_email" to "சரியான மின்னஞ்சலை உள்ளிடவும்.",
        "val_enter_password" to "கடவுச்சொல்லை உள்ளிடவும்.",
        "val_short_password" to "கடவுச்சொல் குறைந்தது 6 எழுத்துகள் இருக்க வேண்டும்.",
        "val_passwords_mismatch" to "கடவுச்சொற்கள் பொருந்தவில்லை.",
        "val_invalid_credentials" to "மின்னஞ்சல் அல்லது கடவுச்சொல் தவறாக உள்ளது.",
        "val_account_exists" to "இந்த மின்னஞ்சலில் ஏற்கனவே கணக்கு உள்ளது.",
        "val_account_not_found" to "இந்த மின்னஞ்சலில் கணக்கு எதுவும் இல்லை.",
        "password_reset_success" to "கடவுச்சொல் வெற்றிகரமாக மீட்டமைக்கப்பட்டது!",
        "account_created_success" to "கணக்கு வெற்றிகரமாக உருவாக்கப்பட்டது!",
        
        // Home Screen Personalized UX
        "home_welcome_first_title" to "தமிழோசைக்கு வரவேற்கிறோம்! 👋",
        "home_welcome_first_subtitle" to "ஒரு பாடலைக் கேட்டு உங்கள் கற்றலைத் தொடங்குங்கள்.",
        "home_welcome_first_empty_hint" to "இன்னும் எதையும் தொடங்கவில்லை. இன்று ஒன்றைத் தேர்ந்தெடுத்து கற்கத் தொடங்குங்கள்.",
        "home_welcome_returning_title" to "மீண்டும் வரவேற்கிறோம்!",
        "home_welcome_returning_subtitle" to "நீங்கள் விட்ட இடத்திலிருந்து தொடருங்கள்.",
        "home_greeting_what_to_learn" to "இன்று என்ன கற்கலாம்?",
        "btn_start_exploring" to "கற்கத் தொடங்குங்கள்",
        "btn_learn_grammar" to "இலக்கணம் கற்க",
        "continue_reading_header" to "தொடர்ந்து படிக்க",
        "continue_reading_empty" to "பாடல்களைப் படிக்கத் தொடங்கும்போது வாசிப்பு வரலாறு இங்கே காட்டப்படும்.",
        "greeting_hello" to "வணக்கம்",
        "greeting_morning" to "காலை வணக்கம்",
        "greeting_afternoon" to "மதிய வணக்கம்",
        "greeting_evening" to "மாலை வணக்கம்",
        
        // Personal Vocabulary & History
        "words_learned_title" to "கற்ற சொற்கள்",
        "recently_read_title" to "சமீபத்தில் படித்தவை",
        "grammar_progress_title_section" to "இலக்கணக் கற்றல் முன்னேற்றம்",
        "word_learned_date_prefix" to "கற்ற நாள்",
        "found_in_work_prefix" to "இலக்கிய நூல்",
        "btn_learn_word" to "சொல்லைக் கற்க",
        "word_learned_toast" to "கற்ற சொற்களில் சேர்க்கப்பட்டது!",
        "reading_history_empty" to "நீங்கள் இன்னும் எந்த இலக்கியத்தையும் படிக்கவில்லை. செவ்வியல் நூல்களை ஆராய்ந்து படிக்கத் தொடங்குங்கள்!",
        
        // Settings Strings
        "settings_title" to "அமைப்புகள்",
        "settings_language" to "மொழி",
        "settings_language_desc" to "பயன்பாட்டு இடைமுக மொழி (தமிழ் செவ்வியல் மூல உரைகள் மாற்றப்படாது)",
        "settings_audio" to "ஒலி அமைப்புகள்",
        "settings_audio_voice" to "குரல் தேர்வு",
        "settings_audio_speed" to "வேகம்",
        "settings_audio_volume" to "ஒலியளவு",
        "settings_learning" to "கற்றல் அமைப்புகள்",
        "settings_daily_goal" to "இன்றைய கற்றல் இலக்கு",
        "settings_notifications" to "அறிவிப்புகள்",
        "settings_notif_daily" to "தினசரி கற்றல் நினைவூட்டல்",
        "settings_notif_streak" to "தொடர் நினைவூட்டல்",
        "settings_notif_literature" to "புதிய இலக்கிய அறிவிப்பு",
        "settings_account" to "கணக்கு",
        "settings_account_name" to "பெயர்",
        "settings_account_email" to "மின்னஞ்சல்",
        "settings_account_edit_name" to "பெயரை மாற்றவும்",
        "settings_account_change_pwd" to "கடவுச்சொல் மாற்றவும்",
        "settings_privacy" to "தனியுரிமை",
        "settings_privacy_desc" to "நீங்கள் படித்தவை, கேட்டவை மற்றும் கற்றவற்றை நினைவில் வைத்திருக்க உங்கள் கற்றல் முன்னேற்றம் பயன்படுத்தப்படுகிறது.",
        "settings_about" to "பயன்பாட்டைப் பற்றி",
        "settings_about_desc" to "தமிழ் செவ்வியல் இலக்கியங்களை கேட்டு, படித்து, புரிந்து, கற்றுக்கொள்ள உதவும் கற்றல் தளம்.",
        "settings_about_aurex" to "Aurex'26",
        "settings_logout" to "வெளியேறு",
        "logout_confirm_title" to "வெளியேற விரும்புகிறீர்களா?",
        "logout_confirm_desc" to "உங்கள் கற்றல் முன்னேற்றமும் மைல்கற்களும் பாதுகாப்பாக இருக்கும்.",
        "btn_logout" to "வெளியேறு",
        "btn_cancel" to "ரத்து செய்",
        "btn_save" to "சேமி",
        "btn_update" to "மாற்று"
    )

    fun tr(lang: AppLanguage, key: String): String {
        val map = if (lang == AppLanguage.TA) translationsTa else translationsEn
        return map[key] ?: translationsEn[key] ?: key
    }

    // 1. App Info & Navigation
    fun appName(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Tamizhosai"
        AppLanguage.TA -> "தமிழோசை"
    }

    fun tagline(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Listen. Understand. Learn Tamil."
        AppLanguage.TA -> "கேளுங்கள். உணருங்கள். தமிழைக் கற்க."
    }

    fun taglineShort(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "LISTEN • UNDERSTAND • LEARN"
        AppLanguage.TA -> "கேளுங்கள் • உணருங்கள் • கற்க"
    }

    fun navHome(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Home"
        AppLanguage.TA -> "முகப்பு"
    }

    fun navExplore(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Explore"
        AppLanguage.TA -> "ஆராய்க"
    }

    fun navSearch(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Search"
        AppLanguage.TA -> "தேடல்"
    }

    fun navAi(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "AI Scholar"
        AppLanguage.TA -> "தமிழ் நண்பன்"
    }

    fun navProfile(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Profile"
        AppLanguage.TA -> "சுயவிவரம்"
    }

    // 2. Home Screen
    fun greetingPrefix(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Hello"
        AppLanguage.TA -> "வணக்கம்"
    }

    fun greetingSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Ready to explore classical Tamil literature today?"
        AppLanguage.TA -> "இன்றைய செவ்வியல் தமிழ் இலக்கியப் பயணத்திற்குத் தயாரா?"
    }

    fun todaySelectionBadge(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Today's Selection"
        AppLanguage.TA -> "இன்றைய தெரிவு"
    }

    fun listen(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Listen"
        AppLanguage.TA -> "கேட்க"
    }

    fun pause(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Pause"
        AppLanguage.TA -> "நிறுத்து"
    }

    fun read(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Read"
        AppLanguage.TA -> "படிக்க"
    }

    fun exploreAllTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Explore All"
        AppLanguage.TA -> "அனைத்தும் காண்க"
    }

    fun exploreAllSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Sangam to Epics"
        AppLanguage.TA -> "சங்கம் முதல் காப்பியம்"
    }

    fun askAiTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Ask AI"
        AppLanguage.TA -> "தமிழ் நண்பன்"
    }

    fun askAiSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Tamil Scholar"
        AppLanguage.TA -> "இலக்கிய ஆசான்"
    }

    fun learningProgressTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Learning Progress"
        AppLanguage.TA -> "கற்றல் முன்னேற்றம்"
    }

    fun levelPrefix(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Level"
        AppLanguage.TA -> "நிலை"
    }

    fun currentGoalProgress(percent: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$percent% of current goal"
        AppLanguage.TA -> "$percent% இலக்கு நிறைவு"
    }

    fun dayStreak(days: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$days Day Streak"
        AppLanguage.TA -> "$days நாட்கள் தொடர்"
    }

    fun continueListeningHeader(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "CONTINUE LISTENING"
        AppLanguage.TA -> "தொடர்ந்து கேட்க"
    }

    fun exploreCategoriesHeader(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "EXPLORE CATEGORIES"
        AppLanguage.TA -> "இலக்கியப் பிரிவுகள்"
    }

    fun viewAll(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "View All"
        AppLanguage.TA -> "அனைத்தும்"
    }

    fun dailyQuizTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Daily Vocabulary Quiz"
        AppLanguage.TA -> "அரும்பதத் தேர்வு"
    }

    fun dailyQuizSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Test your classical Tamil words and meanings"
        AppLanguage.TA -> "செவ்வியல் சொற்களையும் பொருளையும் சோதிக்கவும்"
    }

    fun startQuizButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Start Quiz (+20 XP)"
        AppLanguage.TA -> "தேர்வைத் தொடங்குக (+20 XP)"
    }

    // 3. Explore Screen
    fun exploreHeaderTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Classical Literature Treasury"
        AppLanguage.TA -> "தமிழ் இலக்கியக் களஞ்சியம்"
    }

    fun exploreHeaderSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Explore Classical Tamil Literature Heritage"
        AppLanguage.TA -> "செவ்வியல் தமிழ் இலக்கிய பாரம்பரியத்தை ஆராய்க"
    }

    fun backToCategories(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Back to Categories"
        AppLanguage.TA -> "பிரிவுகளுக்குத் திரும்பு"
    }

    fun backToWorks(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Back to Works"
        AppLanguage.TA -> "நூல்களுக்குத் திரும்பு"
    }

    fun allFilter(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "All"
        AppLanguage.TA -> "அனைத்தும்"
    }

    fun allCategoriesSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "All Categories"
        AppLanguage.TA -> "அனைத்துப் பிரிவுகள்"
    }

    fun worksSection(count: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Works ($count)"
        AppLanguage.TA -> "நூல்கள் ($count)"
    }

    fun selectedPoemsSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Selected Poems"
        AppLanguage.TA -> "தேர்ந்தெடுக்கப்பட்ட பாடல்கள்"
    }

    fun emptyWorkPoems(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Additional poems will be added soon."
        AppLanguage.TA -> "இப்பிரிவில் கூடுதல் பாடல்கள் விரைவில் சேர்க்கப்படும்."
    }

    fun worksCountSuffix(count: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$count works"
        AppLanguage.TA -> "$count நூல்கள்"
    }

    fun poemsCountSuffix(count: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$count poems"
        AppLanguage.TA -> "$count பாடல்கள்"
    }

    fun poetLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Poet:"
        AppLanguage.TA -> "புலவர்:"
    }

    fun meterLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Meter:"
        AppLanguage.TA -> "பாவகை:"
    }

    fun eraLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Era:"
        AppLanguage.TA -> "காலம்:"
    }

    // 4. Search Screen
    fun searchHeaderTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Literature Search"
        AppLanguage.TA -> "இலக்கியத் தேடல்"
    }

    fun searchHeaderSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Search classical poems, verses, words, themes & authors"
        AppLanguage.TA -> "பாடல்கள், வரிகள், அரும்பதங்கள், திணைகள், புலவர்களைத் தேடுக"
    }

    fun searchPlaceholder(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Search poem, verse, poet, word..."
        AppLanguage.TA -> "பாடல், வரி, புலவர், சொல் தேடுக..."
    }

    fun filterAll(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "All"
        AppLanguage.TA -> "அனைத்தும்"
    }

    fun filterWorks(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Works"
        AppLanguage.TA -> "நூல்கள்"
    }

    fun filterPoems(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Poems"
        AppLanguage.TA -> "பாடல்கள்"
    }

    fun filterVerses(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Verses"
        AppLanguage.TA -> "வரிகள்"
    }

    fun filterWords(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Words"
        AppLanguage.TA -> "சொற்கள்"
    }

    fun filterThemes(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Themes"
        AppLanguage.TA -> "திணைகள்"
    }

    fun filterAuthors(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Authors"
        AppLanguage.TA -> "புலவர்கள்"
    }

    fun popularSearchesLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Popular Searches:"
        AppLanguage.TA -> "பிரபலமான தேடல்கள்:"
    }

    fun allPoemsLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "All Poems"
        AppLanguage.TA -> "அனைத்துப் பாடல்கள்"
    }

    fun searchResultsLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Search Results"
        AppLanguage.TA -> "தேடல் முடிவுகள்"
    }

    fun resultsCount(count: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$count results"
        AppLanguage.TA -> "$count முடிவுகள்"
    }

    fun noResultsFound(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "No matching poems found"
        AppLanguage.TA -> "பொருத்தமான பாடல்கள் கிடைக்கவில்லை"
    }

    fun tryDifferentKeywords(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Try searching with different keywords or select 'All' filter."
        AppLanguage.TA -> "வேறு சொற்களைக் கொண்டு தேடவும் அல்லது 'அனைத்தும்' பிரிவைத் தேர்வு செய்யவும்."
    }

    // 5. Literature Detail Screen
    fun audioRecitationTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Classical Tamil Recitation"
        AppLanguage.TA -> "செவ்வியல் தமிழ் ஒலிபெயர்ப்பு"
    }

    fun audioRecitationSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Listen to Poem & Commentary"
        AppLanguage.TA -> "பாடல் & உரை விளக்கத்தைக் கேட்க"
    }

    fun originalTextSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Original Tamil Text"
        AppLanguage.TA -> "தூய தமிழ் மூலப் பாடல்"
    }

    fun transliterationLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Transliteration:"
        AppLanguage.TA -> "ஒலிபெயர்ப்பு:"
    }

    fun simpleMeaningSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Simple Tamil Meaning"
        AppLanguage.TA -> "எளிய தமிழ் உரை"
    }

    fun commentaryLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Commentary:"
        AppLanguage.TA -> "விளக்கவுரை:"
    }

    fun englishTranslationSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "English Meaning & Translation"
        AppLanguage.TA -> "ஆங்கில உரை & மொழிபெயர்ப்பு"
    }

    fun wordMeaningsSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Word Meanings (Glossary)"
        AppLanguage.TA -> "சொற்பொருள் (அரும்பத உரை)"
    }

    fun wordsCount(count: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$count words"
        AppLanguage.TA -> "$count சொற்கள்"
    }

    fun themeAndContextSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Theme, Context & Source"
        AppLanguage.TA -> "திணை, துறை & பின்னணி"
    }

    fun themeRowTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Theme / Landscape:"
        AppLanguage.TA -> "திணை / பாடுபொருள்:"
    }

    fun contextRowTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Context / Setting:"
        AppLanguage.TA -> "துறை / சூழல்:"
    }

    fun sourceRowTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Source Citation:"
        AppLanguage.TA -> "ஆதாரம் (நூல் குறிப்பு):"
    }

    fun learnQuizButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Learn this Poem (Quiz • +20 XP)"
        AppLanguage.TA -> "இப்பாடலைக் கற்க (தேர்வு • +20 XP)"
    }

    fun askAiScholarButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Ask AI Scholar (Tamil Nanban)"
        AppLanguage.TA -> "தமிழ் நண்பனிடம் கேட்க (AI ஆசான்)"
    }

    fun relatedWorksSection(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Related Classical Literature"
        AppLanguage.TA -> "தொடர்புடைய இலக்கியங்கள்"
    }

    // 6. AI Teacher Screen
    fun aiTeacherTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Tamil Nanban"
        AppLanguage.TA -> "தமிழ் நண்பன்"
    }

    fun aiTeacherBadge(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "AI Scholar"
        AppLanguage.TA -> "AI ஆசான்"
    }

    fun aiTeacherSubtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Classical Tamil Literature AI Scholar"
        AppLanguage.TA -> "செவ்வியல் தமிழ் இலக்கிய வழிகாட்டி"
    }

    fun aiThinkingMessage(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Tamil Nanban is contemplating..."
        AppLanguage.TA -> "தமிழ் நண்பன் சிந்திக்கிறார்..."
    }

    fun aiInputPlaceholder(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Ask about classical poems, words, meters..."
        AppLanguage.TA -> "இலக்கிய ஐயங்களைக் கேளுங்கள்..."
    }

    fun aiIntroMessage(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Hello! I am 'Tamil Nanban', your Classical Tamil Literature AI scholar. Ask me about Sangam poems, Thirukkural, Epics, word glossaries, meters, and philosophical context!"
        AppLanguage.TA -> "வணக்கம்! நான் உங்கள் 'தமிழ் நண்பன்'. சங்க இலக்கியம், திருக்குறள், சிலப்பதிகாரம் உள்ளிட்ட செவ்வியல் தமிழ் நூல்கள், கவிதைகளின் எளிய உரை, அரும்பதங்கள் மற்றும் நயங்கள் குறித்து என்னிடம் கேளுங்கள்!"
    }

    fun aiSuggestedPrompts(lang: AppLanguage): List<String> = when (lang) {
        AppLanguage.EN -> listOf(
            "Explain the poem 'Yayum Gnayum' in simple terms.",
            "What is the philosophical depth of 'Yathum Oore'?",
            "Explain the 5 Sangam Landscapes (Ainthinai).",
            "Give meanings of important classical Tamil words.",
            "Compare Silappathikaram and Manimekalai."
        )
        AppLanguage.TA -> listOf(
            "யாயும் ஞாயும் பாடலை எளிய தமிழில் விளக்கு.",
            "யாதும் ஊரே யாவரும் கேளிர் தத்துவப் பின்னணி என்ன?",
            "சங்க இலக்கிய ஐந்திணைகளின் சிறப்புகளை விளக்குக.",
            "சங்கத் தமிழின் அரும்பதங்கள் சிலவற்றின் பொருள் தருக.",
            "சிலப்பதிகாரம் - மணிமேகலை பாத்திரங்களை ஒப்பிடுக."
        )
    }

    // 7. Profile Screen
    fun defaultUserName(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Tamil Learner"
        AppLanguage.TA -> "தமிழன்பன்"
    }

    fun userLevelTitle(level: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> when (level) {
            5 -> "Grand Scholar"
            4 -> "Classical Researcher"
            3 -> "Avid Scholar"
            2 -> "Literature Explorer"
            else -> "Tamil Beginner"
        }
        AppLanguage.TA -> when (level) {
            5 -> "முதுபுலவர்"
            4 -> "செம்மொழி ஆய்வாளர்"
            3 -> "தமிழ் மாணவர்"
            2 -> "இலக்கிய ஆர்வலர்"
            else -> "தமிழ் தொடக்கநிலை"
        }
    }

    fun statStreak(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Learning Streak"
        AppLanguage.TA -> "தொடர் கற்றல்"
    }

    fun statDaysSuffix(days: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "$days Days"
        AppLanguage.TA -> "$days நாட்கள்"
    }

    fun statTotalPoints(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Total Score"
        AppLanguage.TA -> "மொத்தப் புள்ளிகள்"
    }

    fun statListened(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Listened"
        AppLanguage.TA -> "கேட்டவை"
    }

    fun statQuizScore(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Quiz Mastery"
        AppLanguage.TA -> "தேர்வுத் திறன்"
    }

    fun profileTabVocabulary(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Saved Words"
        AppLanguage.TA -> "கற்ற சொற்கள்"
    }

    fun profileTabBookmarks(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Bookmarks"
        AppLanguage.TA -> "விருப்பப் பாடல்கள்"
    }

    fun profileTabBadges(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Badges"
        AppLanguage.TA -> "விருதுகள்"
    }

    fun emptyVocabularyMessage(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Tap '+' on word glossaries while reading poems to save classical vocabulary."
        AppLanguage.TA -> "பாடல்களைப் படிக்கும்போது '+' குறியீட்டைத் தட்டி அரும்பதங்களைச் சேமித்துக் கொள்ளலாம்."
    }

    fun emptyBookmarksMessage(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Use the bookmark icon on poems to save them for easy access."
        AppLanguage.TA -> "பாடல்களைச் சேமிக்க புக்மார்க் குறியீட்டைப் பயன்படுத்தவும்."
    }

    fun badgeUnlockedLabel(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Unlocked"
        AppLanguage.TA -> "வெற்றி"
    }

    // 8. Quiz Dialog
    fun quizTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Literature Quiz"
        AppLanguage.TA -> "கற்றல் தேர்வு"
    }

    fun questionProgress(current: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Question $current of $total"
        AppLanguage.TA -> "வினா $current / $total"
    }

    fun explanationTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Explanation:"
        AppLanguage.TA -> "விளக்கம்:"
    }

    fun checkAnswerButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Submit Answer"
        AppLanguage.TA -> "விடையைச் சரிபார்"
    }

    fun nextQuestionButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Next Question"
        AppLanguage.TA -> "அடுத்த வினா"
    }

    fun viewResultsButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "View Results"
        AppLanguage.TA -> "முடிவுகளைக் காண்க"
    }

    fun quizCompleteTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Congratulations! Quiz Completed!"
        AppLanguage.TA -> "வாழ்த்துகள்! நற்றமிழ்த் தேர்வில் வெற்றி!"
    }

    fun quizScoreSummary(correct: Int, total: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "You scored $correct out of $total questions!"
        AppLanguage.TA -> "$total-க்கு $correct வினாக்களுக்குச் சரியான விடை!"
    }

    fun xpEarnedMessage(xp: Int, lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "+$xp XP Added!"
        AppLanguage.TA -> "+$xp XP சேர்க்கப்பட்டது!"
    }

    fun completeButton(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Complete"
        AppLanguage.TA -> "முடிக்க"
    }

    fun send(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Send"
        AppLanguage.TA -> "அனுப்பு"
    }

    fun close(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> "Close"
        AppLanguage.TA -> "மூடு"
    }
}
