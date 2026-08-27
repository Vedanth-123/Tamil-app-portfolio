package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PlaybackState
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.PoemItem
import com.example.data.model.SavedWord
import com.example.data.repository.TamilGrammarRepository
import com.example.data.repository.UserProfileState
import com.example.ui.components.AudioPlayerComponent
import com.example.ui.components.LanguageSwitchToggle
import com.example.ui.components.LiteratureGrammarSection
import com.example.ui.components.WordGrammarExplorerDialog
import com.example.ui.theme.PolishBackground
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiteratureDetailScreen(
    poem: PoemItem,
    allPoems: List<PoemItem>,
    playbackState: PlaybackState,
    userProfile: UserProfileState,
    onBackClick: () -> Unit,
    onTogglePlayPause: (PoemItem) -> Unit,
    onSeekAudio: (Int) -> Unit,
    onSetSpeed: (Float) -> Unit,
    onToggleLoop: () -> Unit,
    onReplay: () -> Unit = {},
    onPlayNext: () -> Unit = {},
    onPlayPrevious: () -> Unit = {},
    onSetVolume: (Float) -> Unit = {},
    onToggleMute: () -> Unit = {},
    onSelectVoice: (String) -> Unit = {},
    savedPositionSeconds: Int = 0,
    onBookmarkToggle: (String) -> Unit,
    onSaveWord: (SavedWord) -> Unit,
    onStartQuiz: (PoemItem) -> Unit,
    onAskAi: (PoemItem, String) -> Unit,
    onSelectRelatedPoem: (String) -> Unit,
    grammarRepo: TamilGrammarRepository = TamilGrammarRepository(),
    onNavigateToGrammarLesson: (String) -> Unit = {},
    language: AppLanguage = AppLanguage.EN,
    onLanguageSelected: (AppLanguage) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var showTransliteration by remember { mutableStateOf(false) }
    var showWordExplorer by remember { mutableStateOf(false) }
    var wordExplorerInitialWord by remember { mutableStateOf("") }
    val isPlayingThis = playbackState.currentPoem?.id == poem.id && playbackState.isPlaying
    val isBookmarked = userProfile.bookmarkedPoemIds.contains(poem.id)
    val isTa = language == AppLanguage.TA

    if (showWordExplorer) {
        WordGrammarExplorerDialog(
            initialWord = wordExplorerInitialWord,
            poemWords = poem.wordMeanings.map { it.word },
            grammarRepo = grammarRepo,
            language = language,
            onDismiss = { showWordExplorer = false },
            onAskAi = { aiPrompt ->
                onAskAi(poem, aiPrompt)
            },
            onNavigateToLesson = onNavigateToGrammarLesson
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(PolishBackground)
            .testTag("literature_detail_screen"),
        contentPadding = PaddingValues(bottom = 120.dp)
    ) {
        // Top App Bar
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick, modifier = Modifier.testTag("detail_back_button")) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = PolishCrimson
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    LanguageSwitchToggle(
                        currentLanguage = language,
                        onLanguageSelected = onLanguageSelected
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    IconButton(onClick = { showTransliteration = !showTransliteration }) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = "Toggle Transliteration",
                            tint = if (showTransliteration) PolishCrimson else PolishSlate400
                        )
                    }

                    IconButton(onClick = { onBookmarkToggle(poem.id) }) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Bookmarked" else "Bookmark",
                            tint = if (isBookmarked) PolishMaroon else PolishSlate400
                        )
                    }
                }
            }
        }

        // Header Title & Meta Tags
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PolishCreamCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                    ) {
                        Text(
                            text = "${if (isTa) poem.workTitleTa else poem.workTitleEn} • #${poem.poemNumber}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = PolishUmber,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    if (poem.audioAvailable) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PolishCrimsonContainer,
                            border = androidx.compose.foundation.BorderStroke(1.dp, PolishCrimson.copy(alpha = 0.3f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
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
                                    text = AppStrings.tr(language, "audio_available"),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishCrimson
                                )
                            }
                        }
                    }

                    if (poem.contentStatus == "verified") {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFE8F5E9),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA5D6A7))
                        ) {
                            Text(
                                text = "✓ ${AppStrings.tr(language, "badge_verified_full")}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isTa) poem.titleTa else poem.titleEn,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black,
                    color = PolishSlate900
                )

                Text(
                    text = if (isTa) poem.titleEn else poem.titleTa,
                    style = MaterialTheme.typography.titleSmall,
                    color = PolishCrimson,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    MetaChip(label = "${AppStrings.tr(language, "poet_label")}: ${if (isTa) poem.poetTa else poem.poetEn}")
                    MetaChip(label = "${AppStrings.tr(language, "meter_label")}: ${if (isTa) poem.meterTa else poem.meterEn}")
                    MetaChip(label = "${AppStrings.tr(language, "era_label")}: ${if (isTa) poem.eraTa else poem.eraEn}")
                }
            }
        }

        // Dedicated Audio Learning Player (Reusable Component)
        item {
            Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                AudioPlayerComponent(
                    poem = poem,
                    playbackState = playbackState,
                    onTogglePlayPause = onTogglePlayPause,
                    onSeekAudio = onSeekAudio,
                    onSetSpeed = onSetSpeed,
                    onToggleLoop = onToggleLoop,
                    onReplay = onReplay,
                    onPlayNext = onPlayNext,
                    onPlayPrevious = onPlayPrevious,
                    onSetVolume = onSetVolume,
                    onToggleMute = onToggleMute,
                    onSelectVoice = onSelectVoice,
                    savedPositionSeconds = savedPositionSeconds,
                    language = language
                )
            }
        }

        // Section 1: Original Tamil Text with Synchronized Line Highlighting
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.tr(language, "original_text_title"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishMaroon
                    )

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PolishCreamCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                    ) {
                        Text(
                            text = if (isTa) poem.meterTa else poem.meterEn,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = PolishUmber,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        val activeLineIndex = if (isPlayingThis) playbackState.currentLineIndex else -1

                        poem.poemLinesTa.forEachIndexed { index, line ->
                            val isHighlighted = isPlayingThis && index == activeLineIndex
                            val rowBg by animateColorAsState(
                                targetValue = if (isHighlighted) PolishCrimsonContainer else Color.Transparent,
                                label = "line_highlight_anim"
                            )

                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = rowBg,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        if (poem.poemLinesTa.isNotEmpty() && playbackState.totalDurationSeconds > 0) {
                                            val targetSec = (index.toFloat() / poem.poemLinesTa.size * playbackState.totalDurationSeconds).toInt()
                                            onSeekAudio(targetSec)
                                        }
                                    }
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = if (isHighlighted) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isHighlighted) PolishCrimson else PolishCrimson.copy(alpha = 0.6f),
                                        modifier = Modifier.width(28.dp)
                                    )
                                    Text(
                                        text = line,
                                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp),
                                        fontWeight = if (isHighlighted) FontWeight.ExtraBold else FontWeight.Bold,
                                        color = if (isHighlighted) PolishMaroon else PolishSlate900,
                                        lineHeight = 26.sp,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }

                        if (showTransliteration) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(PolishSlate100)
                                    .padding(12.dp)
                            ) {
                                Column {
                                    Text(
                                        text = "${AppStrings.tr(language, "transliteration_label")}:",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishCrimson
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    poem.transliterationLines.forEach { tLine ->
                                        Text(
                                            text = tLine,
                                            style = MaterialTheme.typography.bodySmall,
                                            fontStyle = FontStyle.Italic,
                                            color = PolishSlate700
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Section 2: Simple Meaning (எளிய உரை)
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                Text(
                    text = AppStrings.tr(language, "simple_meaning_title"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )

                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = if (isTa) poem.simpleMeaningTa else poem.englishMeaning,
                            style = MaterialTheme.typography.bodyLarge,
                            color = PolishSlate900,
                            lineHeight = 25.sp
                        )

                        if (poem.detailedMeaningTa.isNotBlank() && poem.detailedMeaningTa != poem.simpleMeaningTa) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "${AppStrings.tr(language, "commentary_title")}:",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = PolishCrimson
                            )
                            Text(
                                text = poem.detailedMeaningTa,
                                style = MaterialTheme.typography.bodyMedium,
                                color = PolishSlate700,
                                modifier = Modifier.padding(top = 2.dp),
                                lineHeight = 22.sp
                            )
                        }
                    }
                }
            }
        }

        // Section 3: English Meaning & Translation (companion in Tamil mode)
        if (isTa) {
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                    Text(
                        text = AppStrings.tr(language, "english_meaning_title"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishMaroon
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text(
                                text = poem.englishMeaning,
                                style = MaterialTheme.typography.bodyLarge,
                                color = PolishSlate900,
                                lineHeight = 24.sp
                            )
                        }
                    }
                }
            }
        }

        // Section 4: Word Meanings (அரும்பத உரை / Glossary)
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.tr(language, "word_glossary_title"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishMaroon
                    )
                    Text(
                        text = "${poem.wordMeanings.size} ${AppStrings.tr(language, "words_count")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = PolishSlate400
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    poem.wordMeanings.forEach { wordMeaning ->
                        val isSaved = userProfile.savedVocabulary.any { it.word == wordMeaning.word }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    wordExplorerInitialWord = wordMeaning.word
                                    showWordExplorer = true
                                },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = wordMeaning.word,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = PolishCrimson
                                        )
                                        if (wordMeaning.grammarType.isNotBlank()) {
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = PolishCreamCard,
                                                border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                                                modifier = Modifier.clickable {
                                                    wordExplorerInitialWord = wordMeaning.word
                                                    showWordExplorer = true
                                                }
                                            ) {
                                                Text(
                                                    text = wordMeaning.grammarType,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = PolishUmber,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (isTa) wordMeaning.meaningTa else wordMeaning.meaningEn,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = PolishSlate900
                                    )
                                    Text(
                                        text = if (isTa) wordMeaning.meaningEn else wordMeaning.meaningTa,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PolishSlate500
                                    )
                                }

                                IconButton(
                                    onClick = {
                                        onSaveWord(
                                            SavedWord(
                                                word = wordMeaning.word,
                                                meaningTa = wordMeaning.meaningTa,
                                                meaningEn = wordMeaning.meaningEn,
                                                sourcePoemTitle = if (isTa) poem.workTitleTa else poem.workTitleEn,
                                                poemId = poem.id
                                            )
                                        )
                                    }
                                ) {
                                    Icon(
                                        imageVector = if (isSaved) Icons.Default.Check else Icons.Default.Add,
                                        contentDescription = if (isSaved) "Saved" else "Save Word",
                                        tint = if (isSaved) Color(0xFF2D6A4F) else PolishCrimson
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Section 5: Theme, Context & Source
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                Text(
                    text = AppStrings.tr(language, "theme_context_title"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )

                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        InfoRow(
                            title = AppStrings.tr(language, "theme_label"),
                            value = if (isTa) poem.tinaiOrThemeTa else "${poem.tinaiOrThemeTa} (${poem.tinaiOrThemeEn})"
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        InfoRow(
                            title = AppStrings.tr(language, "context_label"),
                            value = if (isTa) poem.thuraiOrContextTa else "${poem.thuraiOrContextTa} (${poem.thuraiOrContextEn})"
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        InfoRow(
                            title = AppStrings.tr(language, "source_label"),
                            value = poem.sourceCitationTa
                        )
                    }
                }
            }
        }

        // Section 5B: Learn Grammar From This
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                LiteratureGrammarSection(
                    poemId = poem.id,
                    poemTitleTa = poem.titleTa,
                    poemTitleEn = poem.titleEn,
                    grammarRepo = grammarRepo,
                    language = language,
                    onNavigateToLesson = onNavigateToGrammarLesson,
                    onWordClick = { word ->
                        wordExplorerInitialWord = word
                        showWordExplorer = true
                    },
                    onAskAi = { aiPrompt ->
                        onAskAi(poem, aiPrompt)
                    }
                )
            }
        }

        // Section 6: Actions (Grammar Explorer + Quiz + AI Teacher)
        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val analysis = grammarRepo.getGrammarForPoem(poem.id)
                        val initial = analysis.words.firstOrNull()?.word ?: poem.wordMeanings.firstOrNull()?.word ?: ""
                        wordExplorerInitialWord = initial
                        showWordExplorer = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("detail_learn_grammar_button"),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(1.5.dp, PolishCrimson),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = PolishCrimsonContainer.copy(alpha = 0.5f),
                        contentColor = PolishCrimson
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Learn Grammar",
                        tint = PolishCrimson,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = AppStrings.tr(language, "learn_grammar_from_this"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = PolishCrimson
                    )
                }

                ElevatedButton(
                    onClick = { onStartQuiz(poem) },
                    modifier = Modifier.fillMaxWidth().testTag("detail_learn_quiz_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = PolishCrimson,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = "Quiz",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = AppStrings.tr(language, "learn_poem_btn"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                FilledTonalButton(
                    onClick = { onAskAi(poem, "context") },
                    modifier = Modifier.fillMaxWidth().testTag("detail_ask_ai_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = PolishCreamCard,
                        contentColor = PolishUmber
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = "AI Teacher",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = AppStrings.tr(language, "ask_tamil_nanban_btn"),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Section 7: Related Classical Literature
        if (poem.relatedPoemIds.isNotEmpty()) {
            val relatedPoems = allPoems.filter { it.id in poem.relatedPoemIds }
            if (relatedPoems.isNotEmpty()) {
                item {
                    Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)) {
                        Text(
                            text = AppStrings.tr(language, "related_literature_title"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PolishMaroon
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            relatedPoems.forEach { relPoem ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onSelectRelatedPoem(relPoem.id) },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (isTa) relPoem.titleTa else relPoem.titleEn,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = PolishSlate900
                                            )
                                            Text(
                                                text = "${if (isTa) relPoem.workTitleTa else relPoem.workTitleEn} • ${if (isTa) relPoem.poetTa else relPoem.poetEn}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = PolishSlate400
                                            )
                                        }
                                        Icon(
                                            imageVector = Icons.Default.ArrowBack,
                                            contentDescription = "Open",
                                            modifier = Modifier.size(18.dp),
                                            tint = PolishCrimson
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetaChip(label: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = PolishSlate100
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = PolishSlate700,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun InfoRow(title: String, value: String) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = PolishMaroon
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = PolishSlate900,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
