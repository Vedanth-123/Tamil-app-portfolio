package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TravelExplore
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PlaybackState
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.LiteraryCategory
import com.example.data.model.LiteraryWork
import com.example.data.model.PoemItem
import com.example.data.model.GrammarLesson
import com.example.ui.components.LanguageSwitchToggle
import com.example.ui.components.PoemCard
import com.example.ui.components.TamizhosaiLogo
import com.example.ui.components.TamizhosaiLogoVariant
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishSurface

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    searchQuery: String,
    searchFilter: String,
    categoryFilter: String = "all",
    workFilter: String = "all",
    themeFilter: String = "all",
    authorFilter: String = "all",
    statusFilter: String = "all",
    audioOnlyFilter: Boolean = false,
    searchResults: List<PoemItem>,
    grammarSearchResults: List<GrammarLesson> = emptyList(),
    categories: List<LiteraryCategory> = emptyList(),
    works: List<LiteraryWork> = emptyList(),
    playbackState: PlaybackState,
    bookmarkedPoemIds: Set<String>,
    onQueryChanged: (String) -> Unit,
    onFilterChanged: (String) -> Unit,
    onCategoryFilterChanged: (String) -> Unit = {},
    onWorkFilterChanged: (String) -> Unit = {},
    onThemeFilterChanged: (String) -> Unit = {},
    onAuthorFilterChanged: (String) -> Unit = {},
    onStatusFilterChanged: (String) -> Unit = {},
    onToggleAudioFilter: () -> Unit = {},
    onResetAllFilters: () -> Unit = {},
    onPoemSelected: (String) -> Unit,
    onTogglePlayPause: (PoemItem) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onGrammarLessonSelected: (String) -> Unit = {},
    language: AppLanguage = AppLanguage.EN,
    onLanguageSelected: (AppLanguage) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current
    val isTa = language == AppLanguage.TA

    var showAdvancedFilters by remember { mutableStateOf(false) }

    val hasActiveFilters = categoryFilter != "all" || workFilter != "all" ||
            themeFilter != "all" || authorFilter != "all" || statusFilter != "all" ||
            audioOnlyFilter || searchFilter != "all"

    // Primary Target Scope Filters
    val targetTypeFilters: List<Pair<String, String>> = listOf(
        "all" to AppStrings.tr(language, "filter_all"),
        "works" to AppStrings.tr(language, "filter_works"),
        "poems" to AppStrings.tr(language, "filter_poems"),
        "verses" to AppStrings.tr(language, "filter_verses"),
        "words" to AppStrings.tr(language, "filter_words"),
        "themes" to AppStrings.tr(language, "filter_themes"),
        "authors" to AppStrings.tr(language, "filter_authors")
    )

    // Major Literary Themes
    val themeOptions: List<Pair<String, String>> = listOf(
        "all" to if (isTa) "அனைத்துத் திணைகள்" else "All Themes",
        "theme_love" to AppStrings.tr(language, "theme_love"),
        "theme_virtue" to AppStrings.tr(language, "theme_virtue"),
        "theme_nature" to AppStrings.tr(language, "theme_nature"),
        "theme_friendship" to AppStrings.tr(language, "theme_friendship"),
        "theme_war" to AppStrings.tr(language, "theme_war"),
        "theme_wisdom" to AppStrings.tr(language, "theme_wisdom"),
        "theme_philosophy" to AppStrings.tr(language, "theme_philosophy")
    )

    // Category Options
    val categoryOptions: List<Pair<String, String>> = listOf(
        "all" to if (isTa) "அனைத்துப் பிரிவுகள்" else "All Categories",
        "sangam" to if (isTa) "சங்க இலக்கியம்" else "Sangam Literature",
        "ettuthokai" to if (isTa) "எட்டுத்தொகை" else "Ettuthokai",
        "pathupattu" to if (isTa) "பத்துப்பாட்டு" else "Pathupattu",
        "pathinenkilkanakku" to if (isTa) "பதினெண்கீழ்க்கணக்கு" else "Pathinenkilkanakku",
        "epics" to if (isTa) "ஐம்பெருங்காப்பியங்கள்" else "Five Great Epics",
        "devotional" to if (isTa) "பக்தி / செவ்வியல்" else "Devotional & Classical"
    )

    // Popular Quick Search Keywords (Bilingual)
    val popularSearches = if (isTa) {
        listOf("அன்பு", "அறம்", "இயற்கை", "நட்பு", "ஞானம்", "திருக்குறள்", "குறுந்தொகை", "புறநானூறு", "கபிலர்", "அவ்வையார்")
    } else {
        listOf("Love", "Virtue", "Nature", "Friendship", "Wisdom", "Thirukkural", "Kuruntokai", "Purananuru", "Kapilar", "Avvaiyar")
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("search_screen"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Search Bar & Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                // Header Bar with Language Switcher
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        TamizhosaiLogo(
                            variant = TamizhosaiLogoVariant.ICON_ONLY,
                            iconSize = 34.dp
                        )
                        Column {
                            Text(
                                text = AppStrings.tr(language, "search_title"),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Black,
                                color = PolishMaroon
                            )
                            Text(
                                text = AppStrings.tr(language, "search_subtitle"),
                                style = MaterialTheme.typography.bodySmall,
                                color = PolishSlate400
                            )
                        }
                    }

                    LanguageSwitchToggle(
                        currentLanguage = language,
                        onLanguageSelected = onLanguageSelected
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Primary Large Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onQueryChanged,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_input_field"),
                    placeholder = {
                        Text(
                            text = if (isTa) "தமிழ் இலக்கியத்தைத் தேடுங்கள்..." else "Search Tamil Literature...",
                            color = PolishSlate400
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = AppStrings.tr(language, "nav_search"),
                            tint = PolishCrimson
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onQueryChanged("") }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear",
                                    tint = PolishSlate400
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PolishCrimson,
                        unfocusedBorderColor = PolishOutline,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = PolishSurface
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Primary Target Scope Filters Row
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(targetTypeFilters) { filterItem ->
                        val key = filterItem.first
                        val label = filterItem.second
                        FilterChip(
                            selected = searchFilter == key,
                            onClick = { onFilterChanged(key) },
                            label = { Text(label, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PolishCrimson,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Filter toggle & quick reset row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { showAdvancedFilters = !showAdvancedFilters }
                            .padding(vertical = 4.dp, horizontal = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FilterList,
                            contentDescription = "Filter",
                            tint = if (hasActiveFilters) PolishCrimson else PolishSlate400,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (showAdvancedFilters) {
                                if (isTa) "வடிகட்டிகளை மறை" else "Hide Filters"
                            } else {
                                if (isTa) "கூடுதல் வடிகட்டிகள்" else "Detailed Filters"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (hasActiveFilters) PolishCrimson else PolishSlate700
                        )
                        if (hasActiveFilters) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = PolishCrimson
                            ) {
                                Text(
                                    text = "•",
                                    color = Color.White,
                                    fontSize = 10.sp,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                            }
                        }
                    }

                    if (hasActiveFilters) {
                        Text(
                            text = AppStrings.tr(language, "clear_filters"),
                            style = MaterialTheme.typography.labelSmall,
                            color = PolishCrimson,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clickable { onResetAllFilters() }
                                .padding(4.dp)
                        )
                    }
                }

                // Collapsible Advanced Filter Section
                AnimatedVisibility(
                    visible = showAdvancedFilters,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(PolishCreamCard)
                            .padding(12.dp)
                    ) {
                        // Category Filters
                        Text(
                            text = AppStrings.tr(language, "filter_category"),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate700
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(categoryOptions) { cat ->
                                FilterChip(
                                    selected = categoryFilter == cat.first,
                                    onClick = { onCategoryFilterChanged(cat.first) },
                                    label = { Text(cat.second, fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PolishMaroon,
                                        selectedLabelColor = Color.White
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Theme Filters
                        Text(
                            text = AppStrings.tr(language, "filter_theme"),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate700
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(themeOptions) { th ->
                                FilterChip(
                                    selected = themeFilter == th.first,
                                    onClick = { onThemeFilterChanged(th.first) },
                                    label = { Text(th.second, fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = PolishGold,
                                        selectedLabelColor = Color.Black
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Content Status & Audio Filters Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Status Filter Chip
                            FilterChip(
                                selected = statusFilter == "verified",
                                onClick = {
                                    onStatusFilterChanged(if (statusFilter == "verified") "all" else "verified")
                                },
                                label = {
                                    Text(
                                        text = "✓ ${AppStrings.tr(language, "status_verified")}",
                                        fontSize = 11.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF2E7D32),
                                    selectedLabelColor = Color.White
                                )
                            )

                            FilterChip(
                                selected = statusFilter == "placeholder",
                                onClick = {
                                    onStatusFilterChanged(if (statusFilter == "placeholder") "all" else "placeholder")
                                },
                                label = {
                                    Text(
                                        text = "⚠ ${AppStrings.tr(language, "status_placeholder")}",
                                        fontSize = 11.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFFE65100),
                                    selectedLabelColor = Color.White
                                )
                            )

                            // Audio Available Chip
                            FilterChip(
                                selected = audioOnlyFilter,
                                onClick = { onToggleAudioFilter() },
                                label = {
                                    Text(
                                        text = "♫ ${AppStrings.tr(language, "filter_audio")}",
                                        fontSize = 11.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PolishCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }

                // Quick Popular Search Pills (When query is empty)
                if (searchQuery.isEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = AppStrings.tr(language, "popular_searches"),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate700
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(popularSearches) { suggestion ->
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = PolishCrimsonContainer.copy(alpha = 0.5f),
                                border = BorderStroke(1.dp, PolishCrimson.copy(alpha = 0.2f)),
                                modifier = Modifier.clickable { onQueryChanged(suggestion) }
                            ) {
                                Text(
                                    text = suggestion,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = PolishCrimson,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Search Results Header with Dynamic Count
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (searchQuery.isBlank() && !hasActiveFilters) {
                            AppStrings.tr(language, "all_poems")
                        } else {
                            AppStrings.tr(language, "search_results")
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900
                    )

                    val totalCount = searchResults.size + grammarSearchResults.size
                    val countText = if (isTa) {
                        if (totalCount == 1) {
                            "1 ${AppStrings.tr(language, "result_found_singular")}"
                        } else {
                            "$totalCount ${AppStrings.tr(language, "results_found_suffix")}"
                        }
                    } else {
                        if (totalCount == 1) {
                            "1 ${AppStrings.tr(language, "result_found_singular")}"
                        } else {
                            "$totalCount ${AppStrings.tr(language, "results_found_suffix")}"
                        }
                    }

                    Text(
                        text = countText,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishCrimson
                    )
                }
            }
        }

        // Search Results List or Friendly Bilingual Empty State
        if (searchResults.isEmpty() && grammarSearchResults.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(PolishCreamCard)
                            .border(1.dp, PolishCreamBorder, RoundedCornerShape(20.dp))
                            .padding(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.TravelExplore,
                            contentDescription = "No results",
                            modifier = Modifier.size(56.dp),
                            tint = PolishCrimson.copy(alpha = 0.6f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = AppStrings.tr(language, "no_results_title"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = AppStrings.tr(language, "no_results_sub"),
                            style = MaterialTheme.typography.bodySmall,
                            color = PolishSlate700,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = if (isTa) "பரிந்துரைக்கப்பட்ட தேடல்கள்:" else "Suggested Searches:",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate400
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        FlowRow(
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            popularSearches.take(6).forEach { sugg ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color.White,
                                    border = BorderStroke(1.dp, PolishCreamBorder),
                                    modifier = Modifier
                                        .padding(4.dp)
                                        .clickable {
                                            onResetAllFilters()
                                            onQueryChanged(sugg)
                                        }
                                ) {
                                    Text(
                                        text = sugg,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = PolishCrimson,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (grammarSearchResults.isNotEmpty()) {
                item {
                    Text(
                        text = if (isTa) "✍️ இலக்கணம்" else "✍️ Grammar",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }
                items(grammarSearchResults, key = { it.id }) { lesson ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onGrammarLessonSelected(lesson.id) },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            border = BorderStroke(1.dp, PolishCreamBorder)
                        ) {
                            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(PolishCrimsonContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = "✍️", fontSize = 20.sp)
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text(
                                        text = if (isTa) lesson.titleTa else lesson.titleEn,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishSlate900
                                    )
                                    Text(
                                        text = if (isTa) lesson.titleEn else lesson.titleTa,
                                        fontSize = 12.sp,
                                        color = PolishSlate500
                                    )
                                }
                            }
                        }
                    }
                }
            }
            if (searchResults.isNotEmpty()) {
                item {
                    Text(
                        text = if (isTa) "📚 இலக்கியம்" else "📚 Literature",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }
                items(searchResults, key = { it.id }) { poem ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        PoemCard(
                            poem = poem,
                            isPlaying = playbackState.currentPoem?.id == poem.id && playbackState.isPlaying,
                            isBookmarked = bookmarkedPoemIds.contains(poem.id),
                            onReadClick = onPoemSelected,
                            onListenClick = onTogglePlayPause,
                            onBookmarkToggle = onBookmarkToggle,
                            language = language
                        )
                    }
                }
            }
        }
    }
}
