package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PlaybackState
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.Badge
import com.example.data.model.PoemItem
import com.example.data.model.SavedWord
import com.example.data.repository.UserProfileState
import com.example.ui.components.LanguageSwitchToggle
import com.example.ui.components.PoemCard
import com.example.ui.components.TamizhosaiLogo
import com.example.ui.components.TamizhosaiLogoVariant
import com.example.ui.theme.PalmLeafGreen
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishBronze
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate100
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishUmber

@Composable
fun ProfileScreen(
    userProfile: UserProfileState,
    allPoems: List<PoemItem>,
    playbackState: PlaybackState,
    onPoemSelected: (String) -> Unit,
    onTogglePlayPause: (PoemItem) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onRemoveSavedWord: (String) -> Unit,
    onStartDailyQuiz: () -> Unit = {},
    onResetProgress: () -> Unit = {},
    onOpenSettings: () -> Unit = {},
    language: AppLanguage = AppLanguage.EN,
    onLanguageSelected: (AppLanguage) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedSubTab by remember { mutableStateOf(0) }
    var badgeFilter by remember { mutableStateOf("all") } // "all", "unlocked", "in_progress"
    var showResetDialog by remember { mutableStateOf(false) }

    val isTa = language == AppLanguage.TA
    val subTabs: List<String> = listOf(
        AppStrings.tr(language, "profile_tab_words"),
        AppStrings.tr(language, "profile_tab_bookmarks"),
        AppStrings.tr(language, "profile_tab_listening"),
        AppStrings.tr(language, "profile_tab_badges"),
        AppStrings.tr(language, "tab_activities")
    )

    val bookmarkedPoems = allPoems.filter { userProfile.bookmarkedPoemIds.contains(it.id) }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    text = AppStrings.tr(language, "reset_confirm_title"),
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = AppStrings.tr(language, "reset_confirm_msg"),
                    fontSize = 14.sp
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }
                ) {
                    Text(
                        text = AppStrings.tr(language, "reset_confirm_btn"),
                        color = Color(0xFFDC2626),
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(text = AppStrings.tr(language, "btn_cancel"))
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PolishBackground)
            .testTag("profile_screen"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // 1. User Profile & Level Header Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TamizhosaiLogo(
                                variant = TamizhosaiLogoVariant.ICON_ONLY,
                                iconSize = 28.dp
                            )
                            Text(
                                text = AppStrings.tr(language, "nav_profile"),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishMaroon
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            LanguageSwitchToggle(
                                currentLanguage = language,
                                onLanguageChange = onLanguageSelected
                            )

                            IconButton(
                                onClick = onOpenSettings,
                                modifier = Modifier
                                    .size(36.dp)
                                    .testTag("profile_settings_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Settings",
                                    tint = PolishMaroon,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Box(
                        modifier = Modifier
                            .size(74.dp)
                            .clip(CircleShape)
                            .background(PolishCrimsonContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "User Avatar",
                            tint = PolishCrimson,
                            modifier = Modifier.size(42.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = userProfile.userName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900
                    )

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PolishCreamCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Text(
                            text = "${AppStrings.tr(language, "level_prefix")} ${userProfile.level} • ${if (isTa) userProfile.levelTitleTa else userProfile.levelTitleEn}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishUmber,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Level XP Progression Bar
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${AppStrings.tr(language, "stat_points")}: ${userProfile.xp} XP",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishCrimson
                            )
                            Text(
                                text = "${AppStrings.tr(language, "next_level_label")}: ${userProfile.nextLevelXpThreshold} XP",
                                fontSize = 11.sp,
                                color = PolishSlate400
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { userProfile.xpProgressInLevel.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = PolishCrimson,
                            trackColor = PolishSlate100
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Stats Grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        StatItem(
                            icon = Icons.Default.LocalFireDepartment,
                            value = "${userProfile.streakDays} ${AppStrings.tr(language, "days_count")}",
                            label = AppStrings.tr(language, "stat_streak"),
                            color = PolishCrimson
                        )
                        StatItem(
                            icon = Icons.Default.Star,
                            value = "${userProfile.xp} XP",
                            label = AppStrings.tr(language, "stat_points"),
                            color = PolishMaroon
                        )
                        StatItem(
                            icon = Icons.Default.Headphones,
                            value = "${userProfile.itemsListenedCount}",
                            label = AppStrings.tr(language, "stat_listened"),
                            color = Color(0xFF2D6A4F)
                        )
                        StatItem(
                            icon = Icons.Default.School,
                            value = "${userProfile.quizScorePercentage}%",
                            label = AppStrings.tr(language, "stat_quiz_accuracy"),
                            color = PolishBronze
                        )
                    }
                }
            }
        }

        // 2. Daily Goal & Practice Action Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = AppStrings.tr(language, "daily_goal_label"),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            if (userProfile.dailyGoalCompleted) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = PalmLeafGreen
                                ) {
                                    Text(
                                        text = "✓ ${AppStrings.tr(language, "audio_completed")}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${userProfile.dailyXpEarned} / ${userProfile.dailyXpGoal} XP ${AppStrings.tr(language, "today_target")}",
                            fontSize = 12.sp,
                            color = PolishSlate500
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PolishMaroon,
                        modifier = Modifier.clickable { onStartDailyQuiz() }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = AppStrings.tr(language, "quiz_practice_btn"),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
        
        // 3. Grammar Stats Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = if (isTa) "இலக்கண முன்னேற்றம்" else "Grammar Progress",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        StatItem(
                            icon = Icons.Default.AutoStories,
                            value = "${userProfile.grammarLessonsCompletedCount}",
                            label = if (isTa) "இலக்கணப் பாடங்கள்" else "Grammar Lessons",
                            color = PolishBronze
                        )
                        StatItem(
                            icon = Icons.Default.Edit,
                            value = "${userProfile.grammarPracticeCount}",
                            label = if (isTa) "இலக்கண பயிற்சிகள்" else "Grammar Practice",
                            color = PolishMaroon
                        )
                        StatItem(
                            icon = Icons.Default.School,
                            value = "${if(userProfile.grammarQuizTakenCount > 0) userProfile.grammarQuizScorePercentage else 0}%",
                            label = if (isTa) "வினாடி வினா மதிப்பெண்" else "Grammar Quiz Score",
                            color = PolishCrimson
                        )
                    }
                }
            }
        }

        // Sub Tabs (Vocabulary, Bookmarks, Listening, Badges, Activities)
        item {
            ScrollableTabRow(
                selectedTabIndex = selectedSubTab,
                containerColor = Color.Transparent,
                contentColor = PolishCrimson,
                edgePadding = 20.dp,
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                subTabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedSubTab == index,
                        onClick = { selectedSubTab = index },
                        text = {
                            Text(
                                text = title,
                                fontSize = 13.sp,
                                fontWeight = if (selectedSubTab == index) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedSubTab == index) PolishCrimson else PolishSlate500
                            )
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Tab 0: Saved Vocabulary (அரும்பதக் களஞ்சியம்)
        if (selectedSubTab == 0) {
            if (userProfile.savedVocabulary.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = AppStrings.tr(language, "empty_vocab_desc"),
                            fontSize = 13.sp,
                            color = PolishSlate400,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(userProfile.savedVocabulary) { word ->
                    var isFlipped by remember { mutableStateOf(false) }

                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { isFlipped = !isFlipped },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isFlipped) PolishCrimsonContainer else Color.White
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isFlipped) PolishCrimson else PolishOutline
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = word.word,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isFlipped) PolishMaroon else PolishCrimson
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = PolishSlate100
                                        ) {
                                            Text(
                                                text = word.sourcePoemTitle,
                                                fontSize = 11.sp,
                                                color = PolishSlate700,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (isTa) word.meaningTa else word.meaningEn,
                                        fontSize = 13.sp,
                                        color = PolishSlate900
                                    )
                                    if (isTa) {
                                        Text(
                                            text = word.meaningEn,
                                            fontSize = 12.sp,
                                            color = PolishSlate500
                                        )
                                    } else {
                                        Text(
                                            text = word.meaningTa,
                                            fontSize = 12.sp,
                                            color = PolishSlate500
                                        )
                                    }
                                }

                                IconButton(onClick = { onRemoveSavedWord(word.word) }) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Remove Word",
                                        tint = Color(0xFFDC2626)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        // Tab 1: Bookmarked Poems
        else if (selectedSubTab == 1) {
            if (bookmarkedPoems.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = AppStrings.tr(language, "empty_bookmarks_desc"),
                            fontSize = 13.sp,
                            color = PolishSlate400,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(bookmarkedPoems) { poem ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        PoemCard(
                            poem = poem,
                            isPlaying = playbackState.currentPoem?.id == poem.id && playbackState.isPlaying,
                            isBookmarked = true,
                            onReadClick = onPoemSelected,
                            onListenClick = onTogglePlayPause,
                            onBookmarkToggle = onBookmarkToggle,
                            language = language
                        )
                    }
                }
            }
        }
        // Tab 2: Listening History (கேட்டவை)
        else if (selectedSubTab == 2) {
            if (userProfile.listeningHistory.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = AppStrings.tr(language, "empty_listening_desc"),
                            fontSize = 13.sp,
                            color = PolishSlate400,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(userProfile.listeningHistory) { historyItem ->
                    val poem = allPoems.find { it.id == historyItem.poemId }
                    if (poem != null) {
                        val isPlayingThis = playbackState.currentPoem?.id == poem.id && playbackState.isPlaying
                        val progressFraction = if (historyItem.totalDurationSeconds > 0) {
                            (historyItem.playbackPositionSeconds.toFloat() / historyItem.totalDurationSeconds).coerceIn(0f, 1f)
                        } else 0f

                        Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onPoemSelected(poem.id) },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isPlayingThis) PolishCrimson else PolishOutline
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(40.dp)
                                                    .clip(CircleShape)
                                                    .background(
                                                        if (isPlayingThis) PolishCrimson
                                                        else PolishCrimsonContainer
                                                    )
                                                    .clickable { onTogglePlayPause(poem) },
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Icon(
                                                    imageVector = if (isPlayingThis) Icons.Default.Pause else Icons.Default.PlayArrow,
                                                    contentDescription = "Play/Pause",
                                                    tint = if (isPlayingThis) Color.White else PolishCrimson,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            }

                                            Spacer(modifier = Modifier.width(12.dp))

                                            Column {
                                                Text(
                                                    text = if (isTa) poem.titleTa else poem.titleEn,
                                                    fontSize = 15.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isPlayingThis) PolishCrimson else PolishSlate900
                                                )
                                                Text(
                                                    text = "${if (isTa) poem.workTitleTa else poem.workTitleEn} • #${poem.poemNumber}",
                                                    fontSize = 12.sp,
                                                    color = PolishSlate500
                                                )
                                            }
                                        }

                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = if (historyItem.isCompleted) Color(0xFFE8F5E9) else PolishSlate100
                                        ) {
                                            Text(
                                                text = if (historyItem.isCompleted) AppStrings.tr(language, "audio_completed")
                                                else "${historyItem.playbackPositionSeconds}s / ${historyItem.totalDurationSeconds}s",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (historyItem.isCompleted) Color(0xFF2E7D32) else PolishSlate700,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }

                                    if (progressFraction > 0f) {
                                        Spacer(modifier = Modifier.height(10.dp))
                                        LinearProgressIndicator(
                                            progress = { progressFraction },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(4.dp)
                                                .clip(RoundedCornerShape(2.dp)),
                                            color = PolishCrimson,
                                            trackColor = PolishSlate100
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        // Tab 3: Badges & Achievements (சாதனைப் பதக்கங்கள்)
        else if (selectedSubTab == 3) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = badgeFilter == "all",
                        onClick = { badgeFilter = "all" },
                        label = { Text(AppStrings.tr(language, "filter_all_badges")) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PolishCrimsonContainer,
                            selectedLabelColor = PolishCrimson
                        )
                    )
                    FilterChip(
                        selected = badgeFilter == "unlocked",
                        onClick = { badgeFilter = "unlocked" },
                        label = { Text("${AppStrings.tr(language, "filter_unlocked")} (${userProfile.badges.count { it.isUnlocked }})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PolishCrimsonContainer,
                            selectedLabelColor = PolishCrimson
                        )
                    )
                    FilterChip(
                        selected = badgeFilter == "in_progress",
                        onClick = { badgeFilter = "in_progress" },
                        label = { Text(AppStrings.tr(language, "filter_in_progress")) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PolishCrimsonContainer,
                            selectedLabelColor = PolishCrimson
                        )
                    )
                }
            }

            val filteredBadges = userProfile.badges.filter {
                when (badgeFilter) {
                    "unlocked" -> it.isUnlocked
                    "in_progress" -> !it.isUnlocked
                    else -> true
                }
            }

            items(filteredBadges) { badge ->
                Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (badge.isUnlocked) PolishBronze.copy(alpha = 0.5f) else PolishOutline
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (badge.isUnlocked) PolishBronze.copy(alpha = 0.15f)
                                        else PolishSlate100
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (badge.isUnlocked) Icons.Default.EmojiEvents else Icons.Default.School,
                                    contentDescription = badge.titleEn,
                                    tint = if (badge.isUnlocked) PolishBronze else PolishSlate400,
                                    modifier = Modifier.size(26.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isTa) badge.titleTa else badge.titleEn,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishSlate900
                                    )
                                    if (badge.isUnlocked) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = PolishCreamCard,
                                            border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                                        ) {
                                            Text(
                                                text = "✓ ${AppStrings.tr(language, "badge_unlocked")}",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PolishUmber,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    } else {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = PolishSlate100
                                        ) {
                                            Text(
                                                text = "+${badge.xpReward} XP",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PolishSlate700,
                                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }

                                Text(
                                    text = if (isTa) badge.titleEn else badge.titleTa,
                                    fontSize = 12.sp,
                                    color = PolishBronze
                                )

                                Text(
                                    text = if (isTa) badge.descriptionTa else badge.descriptionEn,
                                    fontSize = 12.sp,
                                    color = PolishSlate500,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )

                                LinearProgressIndicator(
                                    progress = { badge.progress.coerceIn(0f, 1f) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = if (badge.isUnlocked) PolishBronze else PolishCrimson,
                                    trackColor = PolishSlate100
                                )
                            }
                        }
                    }
                }
            }
        }
        // Tab 4: Activities Stream (கற்றல் நிகழ்வுகள்)
        else {
            if (userProfile.recentActivities.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = AppStrings.tr(language, "empty_activities_desc"),
                            fontSize = 13.sp,
                            color = PolishSlate400,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(userProfile.recentActivities) { activity ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 5.dp)) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    modifier = Modifier.weight(1f),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(PolishCrimsonContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Stars,
                                            contentDescription = null,
                                            tint = PolishCrimson,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    Column {
                                        Text(
                                            text = if (isTa) activity.actionTa else activity.actionEn,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PolishSlate900
                                        )
                                        val timeAgo = remember(activity.timestamp) {
                                            val diff = System.currentTimeMillis() - activity.timestamp
                                            when {
                                                diff < 60000 -> if (isTa) "சமீபத்தில்" else "Just now"
                                                diff < 3600000 -> "${diff / 60000} ${if (isTa) "நிமிடங்களுக்கு முன்" else "min ago"}"
                                                diff < 86400000 -> "${diff / 3600000} ${if (isTa) "மணி நேரத்திற்கு முன்" else "hrs ago"}"
                                                else -> "${diff / 86400000} ${if (isTa) "நாட்களுக்கு முன்" else "days ago"}"
                                            }
                                        }
                                        Text(
                                            text = timeAgo,
                                            fontSize = 11.sp,
                                            color = PolishSlate400
                                        )
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = Color(0xFFE8F5E9)
                                ) {
                                    Text(
                                        text = "+${activity.xpEarned} XP",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF2E7D32),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Settings / Reset Data Section
        item {
            Spacer(modifier = Modifier.height(20.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedButton(
                    onClick = { showResetDialog = true },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFDC2626)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFDC2626).copy(alpha = 0.3f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = AppStrings.tr(language, "reset_progress_btn"),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Tamizhosai Brand Footer
                TamizhosaiLogo(
                    variant = TamizhosaiLogoVariant.FULL,
                    iconSize = 36.dp,
                    showTagline = true,
                    taglineText = if (isTa) "கேளுங்கள். உணருங்கள். தமிழ் கற்போம்." else "Listen. Understand. Learn Tamil."
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "தமிழோசை v2.1 • Classical Tamil Heritage & Learning",
                    fontSize = 10.sp,
                    color = PolishSlate400,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun StatItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = PolishSlate900
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = PolishSlate400
        )
    }
}
