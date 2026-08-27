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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PlaybackState
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.LiteraryCategory
import com.example.data.model.LiteraryWork
import com.example.data.model.LiteratureTreeNode
import com.example.data.model.PoemItem
import com.example.data.repository.TamilClassicalTaxonomy
import com.example.ui.components.CategoryCard
import com.example.ui.components.LanguageSwitchToggle
import com.example.ui.components.LiteraryWorkCard
import com.example.ui.components.LiteratureTaxonomyTreeView
import com.example.ui.components.PoemCard
import com.example.ui.components.TamizhosaiLogo
import com.example.ui.components.TamizhosaiLogoVariant
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    categories: List<LiteraryCategory>,
    selectedCategoryId: String?,
    selectedWorkId: String?,
    worksForSelectedCategory: List<LiteraryWork>,
    poemsForSelectedWork: List<PoemItem>,
    allPoems: List<PoemItem>,
    playbackState: PlaybackState,
    bookmarkedPoemIds: Set<String>,
    onSelectCategory: (String?) -> Unit,
    onSelectWork: (String?) -> Unit,
    onPoemSelected: (String) -> Unit,
    onTogglePlayPause: (PoemItem) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    language: AppLanguage = AppLanguage.EN,
    onLanguageSelected: (AppLanguage) -> Unit = {},
    taxonomyTree: LiteratureTreeNode? = null,
    onOpenGrammar: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val isTa = language == AppLanguage.TA
    val activeCategory = categories.find { it.id == selectedCategoryId }
    val activeWork = (worksForSelectedCategory.find { it.id == selectedWorkId }
        ?: TamilClassicalTaxonomy.allWorks.find { it.id == selectedWorkId })
    val tree = taxonomyTree ?: TamilClassicalTaxonomy.buildTaxonomyTree()

    var exploreViewTab by remember { mutableIntStateOf(0) } // 0 = Taxonomy Tree, 1 = Categories

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("explore_screen"),
        contentPadding = PaddingValues(bottom = 90.dp)
    ) {
        // Top Header
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                if (selectedWorkId != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            IconButton(onClick = { onSelectWork(null) }) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = PolishCrimson
                                )
                            }
                            Column(modifier = Modifier.padding(start = 4.dp)) {
                                Text(
                                    text = if (isTa) activeWork?.titleTa ?: "நூல் விவரம்" else activeWork?.titleEn ?: activeWork?.titleTa ?: "Work Details",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = "${AppStrings.tr(language, "poet_label")}: ${if (isTa) activeWork?.authorTa else activeWork?.authorEn ?: activeWork?.authorTa} • ${activeWork?.totalVerses} ${AppStrings.tr(language, "verses_count")}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PolishSlate700
                                )
                            }
                        }

                        LanguageSwitchToggle(
                            currentLanguage = language,
                            onLanguageSelected = onLanguageSelected
                        )
                    }
                } else if (selectedCategoryId != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            IconButton(onClick = { onSelectCategory(null) }) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back",
                                    tint = PolishCrimson
                                )
                            }
                            Column(modifier = Modifier.padding(start = 4.dp)) {
                                Text(
                                    text = if (isTa) activeCategory?.titleTa ?: "இலக்கியப் பிரிவு" else activeCategory?.titleEn ?: activeCategory?.titleTa ?: "Category",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = if (isTa) activeCategory?.descriptionTa ?: "" else activeCategory?.descriptionEn ?: "",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PolishSlate700,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        LanguageSwitchToggle(
                            currentLanguage = language,
                            onLanguageSelected = onLanguageSelected
                        )
                    }
                } else {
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
                                    text = AppStrings.tr(language, "nav_explore"),
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Black,
                                    color = PolishMaroon
                                )
                                Text(
                                    text = AppStrings.tr(language, "explore_subtitle"),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PolishSlate700
                                )
                            }
                        }

                        LanguageSwitchToggle(
                            currentLanguage = language,
                            onLanguageSelected = onLanguageSelected
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // View Mode Tabs: Taxonomy Tree (Hierarchy) vs Categories Grid
                    TabRow(
                        selectedTabIndex = exploreViewTab,
                        containerColor = Color.Transparent,
                        indicator = { tabPositions ->
                            TabRowDefaults.SecondaryIndicator(
                                Modifier.tabIndicatorOffset(tabPositions[exploreViewTab]),
                                color = PolishCrimson
                            )
                        },
                        divider = {}
                    ) {
                        Tab(
                            selected = exploreViewTab == 0,
                            onClick = {
                                exploreViewTab = 0
                                onSelectCategory(null)
                                onSelectWork(null)
                            },
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.AccountTree,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = if (exploreViewTab == 0) PolishCrimson else PolishSlate400
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = AppStrings.tr(language, "tree_view_tab"),
                                        fontWeight = if (exploreViewTab == 0) FontWeight.Bold else FontWeight.Normal,
                                        color = if (exploreViewTab == 0) PolishCrimson else PolishSlate400
                                    )
                                }
                            }
                        )

                        Tab(
                            selected = exploreViewTab == 1,
                            onClick = {
                                exploreViewTab = 1
                            },
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.GridView,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp),
                                        tint = if (exploreViewTab == 1) PolishCrimson else PolishSlate400
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = AppStrings.tr(language, "categories_tab"),
                                        fontWeight = if (exploreViewTab == 1) FontWeight.Bold else FontWeight.Normal,
                                        color = if (exploreViewTab == 1) PolishCrimson else PolishSlate400
                                    )
                                }
                            }
                        )
                    }
                }

                if (exploreViewTab == 1 && selectedCategoryId == null && selectedWorkId == null) {
                    Spacer(modifier = Modifier.height(12.dp))

                    // Category Filter Pills Horizontal Row
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item {
                            FilterChip(
                                selected = selectedCategoryId == null,
                                onClick = {
                                    onSelectCategory(null)
                                    onSelectWork(null)
                                },
                                label = { Text(AppStrings.tr(language, "all")) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PolishCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        items(categories) { cat ->
                            FilterChip(
                                selected = selectedCategoryId == cat.id,
                                onClick = {
                                    onSelectCategory(cat.id)
                                    onSelectWork(null)
                                },
                                label = { Text(if (isTa) cat.titleTa else cat.titleEn) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PolishCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }

        // View 1: When a specific Literary Work is opened -> show its poems list
        if (selectedWorkId != null) {
            if (poemsForSelectedWork.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoStories,
                                contentDescription = null,
                                tint = PolishMaroon,
                                modifier = Modifier.size(36.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = AppStrings.tr(language, "verified_content_coming_soon"),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = AppStrings.tr(language, "more_verified_literature_soon"),
                                style = MaterialTheme.typography.bodySmall,
                                color = PolishSlate700,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(poemsForSelectedWork) { poem ->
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
        // View 2: When a Category is selected -> show its works and popular verses
        else if (selectedCategoryId != null) {
            item {
                Text(
                    text = "${AppStrings.tr(language, "works_count")}: ${worksForSelectedCategory.size}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate900,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }

            items(worksForSelectedCategory) { work ->
                Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                    LiteraryWorkCard(
                        work = work,
                        onClick = { onSelectWork(work.id) },
                        language = language
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = AppStrings.tr(language, "selected_verses"),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate900,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
            }

            val categoryPoems = allPoems.filter { poem ->
                worksForSelectedCategory.any { it.id == poem.workId }
            }

            items(categoryPoems) { poem ->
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
        // View 3: Default Explore screen - Taxonomy Tree or Category Cards
        else {
            if (exploreViewTab == 0) {
                item {
                    LiteratureTaxonomyTreeView(
                        rootNode = tree,
                        language = language,
                        onSelectWork = { workId ->
                            onSelectWork(workId)
                        }
                    )
                }
            } else {
                item {
                    Text(
                        text = AppStrings.tr(language, "all_categories"),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }

                items(categories) { category ->
                    Box(modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
                        CategoryCard(
                            category = category,
                            isSelected = false,
                            onClick = { onSelectCategory(category.id) },
                            language = language
                        )
                    }
                }
            }
        }
    }
}
