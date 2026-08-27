package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PlaybackState
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.LiteraryCategory
import com.example.data.model.PoemItem
import com.example.data.repository.UserProfileState
import com.example.ui.components.LanguageSwitchToggle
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
import com.example.ui.theme.PolishSand
import com.example.ui.theme.PolishSlate100
import com.example.ui.theme.PolishSlate200
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishSurface
import com.example.ui.theme.PolishUmber
import com.example.ui.viewmodel.AppNavTab

@Composable
fun HomeScreen(
    todaySelection: PoemItem,
    allPoems: List<PoemItem>,
    categories: List<LiteraryCategory>,
    userProfile: UserProfileState,
    playbackState: PlaybackState,
    onPoemSelected: (String) -> Unit,
    onTogglePlayPause: (PoemItem) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onCategorySelected: (String) -> Unit,
    onNavigateTab: (AppNavTab) -> Unit,
    onStartQuiz: (PoemItem) -> Unit,
    onStartDailyQuiz: () -> Unit = {},
    onOpenGrammar: () -> Unit = {},
    onOpenSettings: () -> Unit = {},
    language: AppLanguage = userProfile.appLanguage,
    onLanguageSelected: (AppLanguage) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val lang = language
    val isTa = lang == AppLanguage.TA

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PolishBackground)
            .testTag("home_screen"),
        contentPadding = PaddingValues(bottom = 110.dp)
    ) {
        // 1. Clean Educational Header (Logo + Language Switcher + Settings + User Badge)
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TamizhosaiLogo(
                    variant = TamizhosaiLogoVariant.FULL,
                    iconSize = 36.dp,
                    showTagline = false,
                    modifier = Modifier.weight(1f, fill = false)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LanguageSwitchToggle(
                        currentLanguage = lang,
                        onLanguageChange = onLanguageSelected
                    )

                    Surface(
                        shape = CircleShape,
                        color = PolishCreamCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                        modifier = Modifier
                            .size(36.dp)
                            .clickable { onOpenSettings() }
                            .testTag("home_settings_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                tint = PolishMaroon,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Surface(
                        shape = CircleShape,
                        color = PolishCreamCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                        modifier = Modifier
                            .size(36.dp)
                            .clickable { onNavigateTab(AppNavTab.PROFILE) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = userProfile.userName.take(1).ifBlank { if (isTa) "அ" else "A" },
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishUmber
                            )
                        }
                    }
                }
            }
        }

        // 2. Dignified Greeting & Subtitle
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${AppStrings.tr(lang, "greeting_hello")}, ${userProfile.userName} 👋",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate900
                )
                Text(
                    text = if (isTa) "பண்டைய தமிழ் இலக்கியக் கருவூலத்தை இன்றே பயிலுங்கள்." else "Explore the timeless treasury of classical Tamil literature.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PolishSlate500,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        // 3. Today's Classical Selection (Featured Reading Card)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp)),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishMaroon),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        // Category / Pill Tag
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.White.copy(alpha = 0.18f)
                            ) {
                                Text(
                                    text = AppStrings.tr(lang, "today_selection").uppercase(),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 0.8.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            Text(
                                text = "${if (isTa) todaySelection.workTitleTa else todaySelection.workTitleEn} • #${todaySelection.poemNumber}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Title
                        Text(
                            text = if (isTa) todaySelection.titleTa else todaySelection.titleEn,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        // Classical Verse Line
                        Text(
                            text = "\"${todaySelection.poemLinesTa.firstOrNull() ?: ""}\"",
                            fontSize = 14.sp,
                            fontStyle = FontStyle.Italic,
                            fontWeight = FontWeight.Medium,
                            color = Color.White.copy(alpha = 0.9f),
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        // Meaning Preview
                        Text(
                            text = if (isTa) todaySelection.simpleMeaningTa else todaySelection.englishMeaning,
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.85f),
                            lineHeight = 18.sp,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Dual Action Buttons: Listen & Read
                        val isPlaying = playbackState.currentPoem?.id == todaySelection.id && playbackState.isPlaying

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color.White,
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onTogglePlayPause(todaySelection) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        contentDescription = AppStrings.tr(lang, "listen"),
                                        tint = PolishMaroon,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isPlaying) AppStrings.tr(lang, "pause") else AppStrings.tr(lang, "listen"),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishMaroon
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color.White.copy(alpha = 0.15f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onPoemSelected(todaySelection.id) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(vertical = 10.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MenuBook,
                                        contentDescription = AppStrings.tr(lang, "read"),
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = AppStrings.tr(lang, "read"),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 4. Continue Listening (Audio Learning Strip)
        item {
            val audioPoems: List<PoemItem> = remember(allPoems, userProfile.listeningHistory) {
                val historyPoemIds = userProfile.listeningHistory.map { it.poemId }
                val historyPoems = historyPoemIds.mapNotNull { id -> allPoems.find { it.id == id } }
                val remainingAudioPoems = allPoems.filter { it.audioAvailable && it.id !in historyPoemIds }
                (historyPoems + remainingAudioPoems).take(6)
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.tr(lang, "continue_listening"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Headphones,
                            contentDescription = null,
                            tint = PolishCrimson,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "${allPoems.count { it.audioAvailable }} ${AppStrings.tr(lang, "recitations_available")}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishCrimson
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(audioPoems) { poem: PoemItem ->
                        val isPlayingThis = playbackState.currentPoem?.id == poem.id && playbackState.isPlaying
                        val historyItem = userProfile.listeningHistory.find { it.poemId == poem.id }
                        val progressFraction = if (historyItem != null && historyItem.totalDurationSeconds > 0) {
                            (historyItem.playbackPositionSeconds.toFloat() / historyItem.totalDurationSeconds).coerceIn(0f, 1f)
                        } else 0f

                        Surface(
                            modifier = Modifier
                                .width(210.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onPoemSelected(poem.id) },
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isPlayingThis) PolishCrimson else PolishOutline
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(if (isPlayingThis) PolishCrimson else PolishCreamCard)
                                            .clickable { onTogglePlayPause(poem) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = if (isPlayingThis) Icons.Default.Pause else Icons.Default.PlayArrow,
                                            contentDescription = "Play",
                                            tint = if (isPlayingThis) Color.White else PolishCrimson,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (isTa) poem.titleTa else poem.titleEn,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isPlayingThis) PolishCrimson else PolishSlate900,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${if (isTa) poem.workTitleTa else poem.workTitleEn} • #${poem.poemNumber}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = PolishSlate500,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }

                                if (progressFraction > 0f) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    LinearProgressIndicator(
                                        progress = { progressFraction },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(3.dp)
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

        // 4.5. Recently Read / Continue Learning (Personalized Learning History)
        if (userProfile.readingHistory.isNotEmpty()) {
            item {
                val recentPoems = remember(allPoems, userProfile.readingHistory) {
                    userProfile.readingHistory.take(5).mapNotNull { item ->
                        allPoems.find { it.id == item.poemId }
                    }
                }

                if (recentPoems.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isTa) "கற்றலைத் தொடரவும்" else "Continue Where You Left Off",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )

                            Text(
                                text = if (isTa) "${userProfile.readingHistory.size} பாடல்கள்" else "${userProfile.readingHistory.size} poems",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = PolishMaroon
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 20.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(recentPoems) { poem ->
                                Surface(
                                    modifier = Modifier
                                        .width(220.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onPoemSelected(poem.id) },
                                    shape = RoundedCornerShape(14.dp),
                                    color = PolishCreamCard,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(4.dp),
                                                color = PolishCrimson.copy(alpha = 0.12f)
                                            ) {
                                                Text(
                                                    text = if (isTa) poem.workTitleTa else poem.workTitleEn,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = PolishCrimson,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                            Text(
                                                text = "#${poem.poemNumber}",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = PolishSlate500
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Text(
                                            text = if (isTa) poem.titleTa else poem.titleEn,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = PolishSlate900,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )

                                        Spacer(modifier = Modifier.height(4.dp))

                                        Text(
                                            text = if (isTa) poem.firstLineTa else poem.firstLineEn,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = PolishSlate700,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            fontStyle = FontStyle.Italic,
                                            lineHeight = 16.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5. Explore Literature Categories (Library Section)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.tr(lang, "explore_categories"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900
                    )

                    Text(
                        text = AppStrings.tr(lang, "all"),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishCrimson,
                        modifier = Modifier.clickable { onNavigateTab(AppNavTab.EXPLORE) }
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    categories.take(5).forEach { cat ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    onCategorySelected(cat.id)
                                    onNavigateTab(AppNavTab.EXPLORE)
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(PolishCreamCard),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.AutoStories,
                                            contentDescription = null,
                                            tint = PolishUmber,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column {
                                        Text(
                                            text = if (isTa) cat.titleTa else cat.titleEn,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = PolishSlate900
                                        )
                                        Text(
                                            text = if (isTa) cat.titleEn else cat.titleTa,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = PolishSlate500
                                        )
                                    }
                                }

                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "Open",
                                    tint = PolishSlate400,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // 6. Learn Tamil Grammar (Educational Bridge)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onOpenGrammar() }
                        .testTag("home_learn_grammar_card"),
                    shape = RoundedCornerShape(14.dp),
                    color = PolishCreamCard,
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(PolishBronze),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "✍",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = AppStrings.tr(lang, "learn_tamil_grammar"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            Text(
                                text = AppStrings.tr(lang, "learn_tamil_grammar_sub"),
                                style = MaterialTheme.typography.bodySmall,
                                color = PolishSlate700
                            )
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open Grammar",
                            tint = PolishUmber,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // 7. தமிழ் நண்பன் (AI Classical Mentor Preview)
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onNavigateTab(AppNavTab.AI) },
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(PolishCrimsonContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = "AI Mentor",
                                tint = PolishCrimson,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = AppStrings.tr(lang, "ai_teacher_title"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            Text(
                                text = if (isTa) "இலக்கியக் கேள்விகள், பொருள் விளக்கம் மற்றும் வரலாற்றுப் பின்னணி கேளுங்கள்." else "Ask questions about verses, meanings, and literary history.",
                                style = MaterialTheme.typography.bodySmall,
                                color = PolishSlate500
                            )
                        }

                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open AI",
                            tint = PolishCrimson,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // 8. Learning Progress & Daily Quiz Challenge
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onNavigateTab(AppNavTab.PROFILE) }
                        .testTag("home_learning_progress_card"),
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(
                                    imageVector = Icons.Default.Stars,
                                    contentDescription = null,
                                    tint = PolishCrimson,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = AppStrings.tr(lang, "learning_progress"),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocalFireDepartment,
                                    contentDescription = "Streak",
                                    tint = PolishCrimson,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "${userProfile.streakDays} ${AppStrings.tr(lang, "day_streak")}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishCrimson
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        val xpProgress = userProfile.xpProgressInLevel.coerceIn(0f, 1f)

                        LinearProgressIndicator(
                            progress = { xpProgress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = PolishCrimson,
                            trackColor = PolishSlate100
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${userProfile.xp} / ${userProfile.nextLevelXpThreshold} XP",
                                style = MaterialTheme.typography.bodySmall,
                                color = PolishSlate500
                            )
                            Text(
                                text = "${AppStrings.tr(lang, "daily_goal_label")}: ${userProfile.dailyXpEarned}/${userProfile.dailyXpGoal} XP",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = if (userProfile.dailyGoalCompleted) PalmLeafGreen else PolishSlate700
                            )
                        }

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 12.dp),
                            color = PolishOutline
                        )

                        // Daily Quiz Action
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = AppStrings.tr(lang, "quiz_daily_challenge"),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = AppStrings.tr(lang, "quiz_daily_desc"),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PolishSlate500
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PolishMaroon,
                                modifier = Modifier.clickable { onStartDailyQuiz() }
                            ) {
                                Text(
                                    text = AppStrings.tr(lang, "start_quiz"),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
