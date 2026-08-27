package com.example
 
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.ui.components.FloatingAudioPlayerBar
import com.example.ui.components.PersistentMiniPlayer
import com.example.ui.components.QuizDialog
import com.example.ui.screens.AiTeacherScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.GrammarHomeScreen
import com.example.ui.screens.GrammarLessonScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LiteratureDetailScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.auth.ForgotPasswordScreen
import com.example.ui.screens.auth.LoginScreen
import com.example.ui.screens.auth.SignupScreen
import com.example.ui.screens.auth.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.AppNavTab
import com.example.ui.viewmodel.AuthScreenState
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                TamizhosaiApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun TamizhosaiApp(viewModel: MainViewModel) {
    val isUserLoggedIn by viewModel.isUserLoggedIn.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    val authScreenState by viewModel.authScreenState.collectAsState()
    val authErrorMessage by viewModel.authErrorMessage.collectAsState()
    val authSuccessMessage by viewModel.authSuccessMessage.collectAsState()
    val isSettingsOpen by viewModel.isSettingsOpen.collectAsState()

    val appLanguage by viewModel.appLanguage.collectAsState()
    val currentTab by viewModel.currentTab.collectAsState()
    val selectedPoemId by viewModel.selectedPoemId.collectAsState()
    val selectedCategoryId by viewModel.selectedCategoryId.collectAsState()
    val selectedWorkId by viewModel.selectedWorkId.collectAsState()

    val userProfile by viewModel.userProfile.collectAsState()
    val playbackState by viewModel.playbackState.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchFilter by viewModel.searchFilter.collectAsState()
    val categoryFilter by viewModel.categoryFilter.collectAsState()
    val workFilter by viewModel.workFilter.collectAsState()
    val themeFilter by viewModel.themeFilter.collectAsState()
    val authorFilter by viewModel.authorFilter.collectAsState()
    val statusFilter by viewModel.statusFilter.collectAsState()
    val audioOnlyFilter by viewModel.audioOnlyFilter.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val grammarSearchResults by viewModel.grammarSearchResults.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()
    val isAiThinking by viewModel.isAiThinking.collectAsState()
    val activeContextPoem by viewModel.activeContextPoem.collectAsState()
    val explanationLevel by viewModel.explanationLevel.collectAsState()
    val activeQuiz by viewModel.activeQuiz.collectAsState()
    
    val isGrammarSectionOpen by viewModel.isGrammarSectionOpen.collectAsState()
    val selectedGrammarLessonId by viewModel.selectedGrammarLessonId.collectAsState()

    // 1. AUTHENTICATION SCREENS (Welcome, Login, Sign Up, Forgot Password)
    if (!isUserLoggedIn) {
        when (authScreenState) {
            AuthScreenState.WELCOME -> {
                WelcomeScreen(
                    language = appLanguage,
                    onLanguageSelected = { viewModel.setAppLanguage(it) },
                    onNavigateToLogin = { viewModel.navigateToAuth(AuthScreenState.LOGIN) },
                    onNavigateToSignup = { viewModel.navigateToAuth(AuthScreenState.SIGNUP) }
                )
            }
            AuthScreenState.LOGIN -> {
                BackHandler { viewModel.navigateToAuth(AuthScreenState.WELCOME) }
                LoginScreen(
                    language = appLanguage,
                    errorMessage = authErrorMessage,
                    successMessage = authSuccessMessage,
                    onLanguageSelected = { viewModel.setAppLanguage(it) },
                    onNavigateBack = { viewModel.navigateToAuth(AuthScreenState.WELCOME) },
                    onNavigateToSignup = { viewModel.navigateToAuth(AuthScreenState.SIGNUP) },
                    onNavigateToForgotPassword = { viewModel.navigateToAuth(AuthScreenState.FORGOT_PASSWORD) },
                    onLoginSubmit = { email, password ->
                        viewModel.login(email, password)
                    }
                )
            }
            AuthScreenState.SIGNUP -> {
                BackHandler { viewModel.navigateToAuth(AuthScreenState.WELCOME) }
                SignupScreen(
                    language = appLanguage,
                    errorMessage = authErrorMessage,
                    onLanguageSelected = { viewModel.setAppLanguage(it) },
                    onNavigateBack = { viewModel.navigateToAuth(AuthScreenState.WELCOME) },
                    onNavigateToLogin = { viewModel.navigateToAuth(AuthScreenState.LOGIN) },
                    onSignupSubmit = { name, email, password, prefLang ->
                        val ok = viewModel.signup(name, email, password, prefLang)
                        if (ok) {
                            viewModel.login(email, password)
                        }
                    }
                )
            }
            AuthScreenState.FORGOT_PASSWORD -> {
                BackHandler { viewModel.navigateToAuth(AuthScreenState.LOGIN) }
                ForgotPasswordScreen(
                    language = appLanguage,
                    errorMessage = authErrorMessage,
                    onLanguageSelected = { viewModel.setAppLanguage(it) },
                    onNavigateBack = { viewModel.navigateToAuth(AuthScreenState.LOGIN) },
                    onNavigateToLogin = { viewModel.navigateToAuth(AuthScreenState.LOGIN) },
                    onResetPasswordSubmit = { email, newPassword ->
                        val ok = viewModel.resetPassword(email, newPassword)
                        if (ok) {
                            viewModel.navigateToAuth(AuthScreenState.LOGIN)
                        }
                    }
                )
            }
        }
        return
    }

    // 2. SETTINGS SCREEN
    if (isSettingsOpen) {
        BackHandler { viewModel.closeSettings() }
        SettingsScreen(
            userProfile = userProfile,
            currentUser = currentUser,
            language = appLanguage,
            onNavigateBack = { viewModel.closeSettings() },
            onLanguageSelected = { viewModel.setAppLanguage(it) },
            onUpdateSettings = { viewModel.updateUserSettings(it) },
            onUpdateUserName = { viewModel.updateUserName(it) },
            onChangePassword = { oldPass, newPass -> viewModel.updatePassword(oldPass, newPass) },
            onLogout = { viewModel.logout() }
        )
        return
    }

    val selectedPoem = selectedPoemId?.let { viewModel.getPoemById(it) }

    // Handle System Back
    BackHandler(enabled = isGrammarSectionOpen || selectedPoemId != null || selectedWorkId != null || selectedCategoryId != null) {
        when {
            isGrammarSectionOpen -> {
                if (selectedGrammarLessonId != null) {
                    viewModel.closeGrammarLesson()
                } else {
                    viewModel.closeGrammarSection()
                }
            }
            selectedPoemId != null -> viewModel.closePoemDetail()
            selectedWorkId != null -> viewModel.selectWork(null)
            selectedCategoryId != null -> viewModel.selectCategory(null)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bottom_nav_bar"),
                containerColor = com.example.ui.theme.PolishSurface,
                tonalElevation = 4.dp
            ) {
                AppNavTab.values().forEach { tab ->
                    val isSelected = currentTab == tab && selectedPoemId == null
                    val tabLabel = when (tab) {
                        AppNavTab.HOME -> AppStrings.tr(appLanguage, "nav_home")
                        AppNavTab.EXPLORE -> AppStrings.tr(appLanguage, "nav_explore")
                        AppNavTab.SEARCH -> AppStrings.tr(appLanguage, "nav_search")
                        AppNavTab.AI -> AppStrings.tr(appLanguage, "nav_ai")
                        AppNavTab.PROFILE -> AppStrings.tr(appLanguage, "nav_profile")
                    }
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            viewModel.closePoemDetail()
                            viewModel.selectTab(tab)
                        },
                        icon = {
                            val iconVector = when (tab) {
                                AppNavTab.HOME -> Icons.Default.Home
                                AppNavTab.EXPLORE -> Icons.Default.Explore
                                AppNavTab.SEARCH -> Icons.Default.Search
                                AppNavTab.AI -> Icons.Default.Psychology
                                AppNavTab.PROFILE -> Icons.Default.Person
                            }
                            Icon(
                                imageVector = iconVector,
                                contentDescription = if (appLanguage == AppLanguage.TA) tab.titleTa else tab.titleEn
                            )
                        },
                        label = {
                            Text(
                                text = tabLabel,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = com.example.ui.theme.PolishCrimson,
                            selectedTextColor = com.example.ui.theme.PolishCrimson,
                            indicatorColor = com.example.ui.theme.PolishCrimsonContainer,
                            unselectedIconColor = com.example.ui.theme.PolishSlate400,
                            unselectedTextColor = com.example.ui.theme.PolishSlate400
                        ),
                        modifier = Modifier.testTag("bottom_nav_item_${tab.name.lowercase()}")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Main Content Area
            if (selectedPoem != null) {
                val savedPos = viewModel.getSavedPlaybackPosition(selectedPoem.id)
                LiteratureDetailScreen(
                    poem = selectedPoem,
                    allPoems = viewModel.allPoems,
                    playbackState = playbackState,
                    userProfile = userProfile,
                    language = appLanguage,
                    savedPositionSeconds = savedPos,
                    onLanguageSelected = { viewModel.setAppLanguage(it) },
                    onBackClick = { viewModel.closePoemDetail() },
                    onTogglePlayPause = { viewModel.togglePlayPause(it) },
                    onSeekAudio = { viewModel.seekAudio(it) },
                    onSetSpeed = { viewModel.setPlaybackSpeed(it) },
                    onToggleLoop = { viewModel.toggleLoop() },
                    onReplay = { viewModel.replayAudio() },
                    onPlayNext = { viewModel.playNextAudio() },
                    onPlayPrevious = { viewModel.playPreviousAudio() },
                    onSetVolume = { viewModel.setAudioVolume(it) },
                    onToggleMute = { viewModel.toggleAudioMute() },
                    onSelectVoice = { viewModel.selectAudioVoice(it) },
                    onBookmarkToggle = { viewModel.toggleBookmark(it) },
                    onSaveWord = { viewModel.saveWord(it) },
                    onStartQuiz = { viewModel.startQuizForPoem(it) },
                    onAskAi = { poem, type -> viewModel.askAiAboutCurrentPoem(poem, type) },
                    onSelectRelatedPoem = { viewModel.openPoemDetail(it) }
                )
            } else if (isGrammarSectionOpen) {
                if (selectedGrammarLessonId != null) {
                    GrammarLessonScreen(
                        lessonId = selectedGrammarLessonId!!,
                        grammarRepo = viewModel.grammarRepository,
                        language = appLanguage,
                        onNavigateBack = { viewModel.closeGrammarLesson() },
                        onSelectLesson = { lessonId ->
                            viewModel.recordGrammarLessonOpened(lessonId)
                            viewModel.openGrammarLesson(lessonId)
                        },
                        onAskAi = { prompt ->
                            viewModel.selectTab(AppNavTab.AI)
                            viewModel.sendAiMessage(prompt)
                        },
                        onRecordLessonOpened = { viewModel.recordGrammarLessonOpened(it) },
                        onRecordPracticeAttempt = { viewModel.recordGrammarPracticeAttempt() },
                        onRecordQuizScore = { lessonId, score -> viewModel.recordGrammarQuizScore(lessonId, score) }
                    )
                } else {
                    GrammarHomeScreen(
                        grammarRepo = viewModel.grammarRepository,
                        userProfile = userProfile,
                        language = appLanguage,
                        onNavigateBack = { viewModel.closeGrammarSection() },
                        onSelectLesson = { lessonId ->
                            viewModel.recordGrammarLessonOpened(lessonId)
                            viewModel.openGrammarLesson(lessonId)
                        },
                        onAskAi = { prompt ->
                            viewModel.selectTab(AppNavTab.AI)
                            viewModel.sendAiMessage(prompt)
                        }
                    )
                }
            } else {
                when (currentTab) {
                    AppNavTab.HOME -> HomeScreen(
                        todaySelection = viewModel.todaySelection,
                        allPoems = viewModel.allPoems,
                        categories = viewModel.categories,
                        userProfile = userProfile,
                        playbackState = playbackState,
                        language = appLanguage,
                        onLanguageSelected = { viewModel.setAppLanguage(it) },
                        onPoemSelected = { viewModel.openPoemDetail(it) },
                        onTogglePlayPause = { viewModel.togglePlayPause(it) },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) },
                        onCategorySelected = {
                            viewModel.selectCategory(it)
                            viewModel.selectTab(AppNavTab.EXPLORE)
                        },
                        onNavigateTab = { viewModel.selectTab(it) },
                        onStartQuiz = { viewModel.startQuizForPoem(it) },
                        onStartDailyQuiz = { viewModel.startDailyQuiz() },
                        onOpenGrammar = { viewModel.openGrammarHome() },
                        onOpenSettings = { viewModel.openSettings() }
                    )

                    AppNavTab.EXPLORE -> ExploreScreen(
                        categories = viewModel.categories,
                        selectedCategoryId = selectedCategoryId,
                        selectedWorkId = selectedWorkId,
                        worksForSelectedCategory = selectedCategoryId?.let { viewModel.getWorksForCategory(it) } ?: emptyList(),
                        poemsForSelectedWork = selectedWorkId?.let { viewModel.getPoemsForWork(it) } ?: emptyList(),
                        allPoems = viewModel.allPoems,
                        playbackState = playbackState,
                        bookmarkedPoemIds = userProfile.bookmarkedPoemIds,
                        language = appLanguage,
                        onLanguageSelected = { viewModel.setAppLanguage(it) },
                        taxonomyTree = viewModel.taxonomyTree,
                        onSelectCategory = { viewModel.selectCategory(it) },
                        onSelectWork = { viewModel.selectWork(it) },
                        onPoemSelected = { viewModel.openPoemDetail(it) },
                        onTogglePlayPause = { viewModel.togglePlayPause(it) },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) },
                        onOpenGrammar = { viewModel.openGrammarHome() }
                    )

                    AppNavTab.SEARCH -> SearchScreen(
                        searchQuery = searchQuery,
                        searchFilter = searchFilter,
                        categoryFilter = categoryFilter,
                        workFilter = workFilter,
                        themeFilter = themeFilter,
                        authorFilter = authorFilter,
                        statusFilter = statusFilter,
                        audioOnlyFilter = audioOnlyFilter,
                        searchResults = searchResults,
                        grammarSearchResults = grammarSearchResults,
                        categories = viewModel.categories,
                        works = viewModel.works,
                        playbackState = playbackState,
                        bookmarkedPoemIds = userProfile.bookmarkedPoemIds,
                        language = appLanguage,
                        onLanguageSelected = { viewModel.setAppLanguage(it) },
                        onQueryChanged = { viewModel.updateSearchQuery(it) },
                        onFilterChanged = { viewModel.updateSearchFilter(it) },
                        onCategoryFilterChanged = { viewModel.updateCategoryFilter(it) },
                        onWorkFilterChanged = { viewModel.updateWorkFilter(it) },
                        onThemeFilterChanged = { viewModel.updateThemeFilter(it) },
                        onAuthorFilterChanged = { viewModel.updateAuthorFilter(it) },
                        onStatusFilterChanged = { viewModel.updateStatusFilter(it) },
                        onToggleAudioFilter = { viewModel.toggleAudioOnlyFilter() },
                        onResetAllFilters = { viewModel.resetAllFilters() },
                        onPoemSelected = { viewModel.openPoemDetail(it) },
                        onTogglePlayPause = { viewModel.togglePlayPause(it) },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) },
                        onGrammarLessonSelected = { lessonId ->
                            viewModel.recordGrammarLessonOpened(lessonId)
                            viewModel.openGrammarLesson(lessonId)
                        }
                    )

                    AppNavTab.AI -> AiTeacherScreen(
                        chatMessages = chatMessages,
                        isAiThinking = isAiThinking,
                        activeContextPoem = activeContextPoem,
                        explanationLevel = explanationLevel,
                        language = appLanguage,
                        onLanguageSelected = { viewModel.setAppLanguage(it) },
                        onSendMessage = { viewModel.sendAiMessage(it) },
                        onSetExplanationLevel = { viewModel.setExplanationLevel(it) },
                        onClearContext = { viewModel.clearAiContext() },
                        onClearChat = { viewModel.clearChatHistory() },
                        onSelectPoem = { viewModel.openPoemDetail(it) }
                    )

                    AppNavTab.PROFILE -> ProfileScreen(
                        userProfile = userProfile,
                        allPoems = viewModel.allPoems,
                        playbackState = playbackState,
                        language = appLanguage,
                        onLanguageSelected = { viewModel.setAppLanguage(it) },
                        onPoemSelected = { viewModel.openPoemDetail(it) },
                        onTogglePlayPause = { viewModel.togglePlayPause(it) },
                        onBookmarkToggle = { viewModel.toggleBookmark(it) },
                        onRemoveSavedWord = { viewModel.removeSavedWord(it) },
                        onStartDailyQuiz = { viewModel.startDailyQuiz() },
                        onResetProgress = { viewModel.resetAllProgress() },
                        onOpenSettings = { viewModel.openSettings() }
                    )
                }
            }

            // Persistent Bottom Mini-Player (shows when audio is active and not in full poem detail view)
            if (playbackState.currentPoem != null && selectedPoemId == null) {
                PersistentMiniPlayer(
                    playbackState = playbackState,
                    language = appLanguage,
                    onTogglePlayPause = { viewModel.togglePlayPause(it) },
                    onPlayNext = { viewModel.playNextAudio() },
                    onExpandClick = { viewModel.openPoemDetail(it) },
                    onDismiss = { viewModel.dismissMiniPlayer() },
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }

            // Quiz Modal Dialog
            if (activeQuiz != null) {
                QuizDialog(
                    quizState = activeQuiz!!,
                    language = appLanguage,
                    onOptionSelected = { viewModel.selectQuizOption(it) },
                    onSubmitAnswer = { viewModel.submitQuizAnswer() },
                    onNextQuestion = { viewModel.nextQuizQuestion() },
                    onRestart = { viewModel.restartCurrentQuiz() },
                    onDismiss = { viewModel.closeQuiz() }
                )
            }

            // Floating XP Toast Notification
            userProfile.activeXpNotification?.let { notif ->
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 16.dp)
                ) {
                    androidx.compose.material3.Surface(
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
                        color = com.example.ui.theme.PolishMaroon,
                        shadowElevation = 8.dp,
                        modifier = Modifier.clickable { viewModel.dismissXpNotification() }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoStories,
                                contentDescription = null,
                                tint = com.example.ui.theme.TempleGold,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "${notif.message} (+${notif.amount} XP)",
                                color = androidx.compose.ui.graphics.Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // Badge Unlocked Modal Notification
            userProfile.activeBadgeNotification?.let { badge ->
                androidx.compose.material3.AlertDialog(
                    onDismissRequest = { viewModel.dismissBadgeNotification() },
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(text = "🏆")
                            Text(
                                text = AppStrings.tr(appLanguage, "badge_unlocked_title"),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
                    text = {
                        Column {
                            Text(
                                text = if (appLanguage == AppLanguage.TA) badge.titleTa else badge.titleEn,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = com.example.ui.theme.PolishMaroon
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (appLanguage == AppLanguage.TA) badge.descriptionTa else badge.descriptionEn,
                                fontSize = 13.sp,
                                color = com.example.ui.theme.PolishSlate700
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "+${badge.xpReward} XP Reward Added!",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = com.example.ui.theme.PalmLeafGreen
                            )
                        }
                    },
                    confirmButton = {
                        androidx.compose.material3.TextButton(
                            onClick = { viewModel.dismissBadgeNotification() }
                        ) {
                            Text(
                                text = AppStrings.tr(appLanguage, "btn_great"),
                                fontWeight = FontWeight.Bold,
                                color = com.example.ui.theme.PolishCrimson
                            )
                        }
                    }
                )
            }
        }
    }
}

