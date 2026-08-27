package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.GrammarCategory
import com.example.data.model.GrammarLesson
import com.example.data.repository.TamilGrammarRepository
import com.example.data.repository.UserProfileState
import com.example.ui.components.WordGrammarExplorerDialog
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishGoldContainer
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate100
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GrammarHomeScreen(
    grammarRepo: TamilGrammarRepository,
    userProfile: UserProfileState,
    language: AppLanguage,
    onNavigateBack: () -> Unit,
    onSelectLesson: (String) -> Unit,
    onAskAi: (String) -> Unit
) {
    val isTa = language == AppLanguage.TA
    val categories = remember { grammarRepo.categories }
    var expandedCategoryId by remember { mutableStateOf<String?>(categories.firstOrNull()?.id) }
    var showWordExplorer by remember { mutableStateOf(false) }

    if (showWordExplorer) {
        WordGrammarExplorerDialog(
            grammarRepo = grammarRepo,
            language = language,
            onDismiss = { showWordExplorer = false },
            onAskAi = onAskAi
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = AppStrings.tr(language, "grammar_title"),
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp,
                            color = PolishSlate900
                        )
                        Text(
                            text = if (isTa) "13 இலக்கணப் பிரிவுகள்" else "13 Comprehensive Categories",
                            fontSize = 11.sp,
                            color = PolishSlate500
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = PolishSlate900
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { showWordExplorer = true },
                        modifier = Modifier.testTag("open_word_explorer_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Word Explorer",
                            tint = PolishCrimson
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PolishBackground
                )
            )
        },
        containerColor = PolishBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .testTag("grammar_home_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Intro Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCrimson),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color.White.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = if (isTa) "✍️ எளிய இலக்கணம்" else "✍️ Interactive Grammar",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = PolishGoldContainer
                            ) {
                                Text(
                                    text = AppStrings.tr(language, "verified_content_badge"),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishGold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = AppStrings.tr(language, "grammar_subtitle"),
                            fontSize = 14.sp,
                            color = Color.White,
                            lineHeight = 20.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Quick Word Explorer Trigger Button
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showWordExplorer = true },
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = PolishCrimson,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = AppStrings.tr(language, "grammar_explorer_title"),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishSlate900
                                    )
                                }
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = PolishCrimson,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }

            // User Progress Tracking Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = AppStrings.tr(language, "grammar_progress_title"),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Lessons completed stat
                            ProgressStatBox(
                                value = "${userProfile.grammarLessonsCompleted.size}",
                                label = AppStrings.tr(language, "grammar_lessons_stat"),
                                icon = Icons.Default.MenuBook,
                                tint = PolishCrimson,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            // Practice attempts stat
                            ProgressStatBox(
                                value = "${userProfile.grammarPracticeAttempts}",
                                label = AppStrings.tr(language, "grammar_practice_stat"),
                                icon = Icons.Default.Psychology,
                                tint = Color(0xFF2E7D32),
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            // Quiz scores stat
                            val quizAvg = if (userProfile.grammarQuizScores.isNotEmpty()) {
                                (userProfile.grammarQuizScores.values.sum() * 100) / (userProfile.grammarQuizScores.size * 5)
                            } else 90
                            ProgressStatBox(
                                value = "$quizAvg%",
                                label = AppStrings.tr(language, "grammar_quiz_score_stat"),
                                icon = Icons.Default.Quiz,
                                tint = PolishGold,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Section Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = AppStrings.tr(language, "grammar_categories"),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900
                    )
                    Text(
                        text = "${categories.size} " + if (isTa) "பிரிவுகள்" else "Topics",
                        fontSize = 12.sp,
                        color = PolishSlate500
                    )
                }
            }

            // Categories List
            items(items = categories, key = { it.id }) { category ->
                GrammarCategoryCard(
                    category = category,
                    lessons = grammarRepo.getLessonsForCategory(category.id),
                    isExpanded = expandedCategoryId == category.id,
                    language = language,
                    completedLessonIds = userProfile.grammarLessonsCompleted,
                    onToggleExpand = {
                        expandedCategoryId = if (expandedCategoryId == category.id) null else category.id
                    },
                    onSelectLesson = onSelectLesson
                )
            }

            // Ask Tamil Nanban footer CTA
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onAskAi(if (isTa) "தமிழ் இலக்கணத்தை எளிய முறையில் கற்க வழிகாட்டவும்." else "Guide me on learning Tamil grammar systematically.")
                        },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(PolishCrimsonContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Psychology,
                                contentDescription = null,
                                tint = PolishCrimson,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = AppStrings.tr(language, "ask_tamil_nanban"),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            Text(
                                text = if (isTa) "இலக்கண சந்தேகங்களை உடனுக்குடன் தெளிவுபடுத்துங்கள்" else "Ask any Tamil grammar doubt to our AI scholar",
                                fontSize = 11.sp,
                                color = PolishSlate500
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = PolishSlate400,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ProgressStatBox(
    value: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = PolishCreamCard,
        border = BorderStroke(1.dp, PolishCreamBorder)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = PolishSlate900
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontSize = 9.sp,
                color = PolishSlate500,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun GrammarCategoryCard(
    category: GrammarCategory,
    lessons: List<GrammarLesson>,
    isExpanded: Boolean,
    language: AppLanguage,
    completedLessonIds: Set<String>,
    onToggleExpand: () -> Unit,
    onSelectLesson: (String) -> Unit
) {
    val isTa = language == AppLanguage.TA

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("grammar_category_${category.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, if (isExpanded) PolishCrimson.copy(alpha = 0.4f) else PolishCreamBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Category Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpand() },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(PolishCrimsonContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.HistoryEdu,
                            contentDescription = null,
                            tint = PolishCrimson,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (isTa) category.titleTa else category.titleEn,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Text(
                            text = if (isTa) category.descriptionTa else category.descriptionEn,
                            fontSize = 11.sp,
                            color = PolishSlate500,
                            maxLines = if (isExpanded) 3 else 1
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = PolishCreamCard
                    ) {
                        Text(
                            text = "${category.lessonCount} " + if (isTa) "பாடங்கள்" else "Lessons",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate700,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = PolishSlate400
                    )
                }
            }

            // Expanded Lessons List
            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    lessons.forEach { lesson ->
                        val isCompleted = completedLessonIds.contains(lesson.id)
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectLesson(lesson.id) }
                                .testTag("grammar_lesson_${lesson.id}"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (isCompleted) Color(0xFFF1F8E9) else PolishCreamCard,
                            border = BorderStroke(1.dp, if (isCompleted) Color(0xFFC8E6C9) else PolishCreamBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = if (isCompleted) Icons.Default.CheckCircle else Icons.Default.MenuBook,
                                        contentDescription = null,
                                        tint = if (isCompleted) Color(0xFF2E7D32) else PolishCrimson,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = if (isTa) lesson.titleTa else lesson.titleEn,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = PolishSlate900
                                        )
                                        Text(
                                            text = if (isTa) lesson.simpleExplanationTa else lesson.simpleExplanationEn,
                                            fontSize = 11.sp,
                                            color = PolishSlate500,
                                            maxLines = 1
                                        )
                                    }
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (lesson.contentStatus == "placeholder") {
                                        Surface(
                                            shape = RoundedCornerShape(4.dp),
                                            color = Color(0xFFFFF3E0)
                                        ) {
                                            Text(
                                                text = AppStrings.tr(language, "demo_content_badge"),
                                                fontSize = 9.sp,
                                                color = Color(0xFFE65100),
                                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(6.dp))
                                    }
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        tint = PolishSlate400,
                                        modifier = Modifier.size(14.dp)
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
