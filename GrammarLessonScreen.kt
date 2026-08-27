package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.data.model.GrammarLesson
import com.example.data.repository.TamilGrammarRepository
import com.example.ui.components.GrammarPracticeDialog
import com.example.ui.components.GrammarQuizDialog
import com.example.ui.components.WordGrammarExplorerDialog
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishGoldContainer
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun GrammarLessonScreen(
    lessonId: String,
    grammarRepo: TamilGrammarRepository,
    language: AppLanguage,
    onNavigateBack: () -> Unit,
    onSelectLesson: (String) -> Unit,
    onAskAi: (String) -> Unit,
    onRecordLessonOpened: (String) -> Unit,
    onRecordPracticeAttempt: () -> Unit,
    onRecordQuizScore: (String, Int) -> Unit
) {
    val isTa = language == AppLanguage.TA
    val lesson = remember(lessonId) { grammarRepo.getLessonById(lessonId) }

    LaunchedEffect(lessonId) {
        onRecordLessonOpened(lessonId)
    }

    var showPracticeDialog by remember { mutableStateOf(false) }
    var showQuizDialog by remember { mutableStateOf(false) }
    var showWordExplorer by remember { mutableStateOf(false) }
    var wordExplorerInitialWord by remember { mutableStateOf("") }

    if (lesson == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Lesson not found", color = PolishSlate500)
        }
        return
    }

    if (showPracticeDialog) {
        GrammarPracticeDialog(
            questions = lesson.practiceQuestions,
            language = language,
            onDismiss = { showPracticeDialog = false },
            onRecordAttempt = onRecordPracticeAttempt
        )
    }

    if (showQuizDialog) {
        GrammarQuizDialog(
            lessonTitleTa = lesson.titleTa,
            lessonTitleEn = lesson.titleEn,
            questions = lesson.quizQuestions,
            language = language,
            onDismiss = { showQuizDialog = false },
            onQuizCompleted = { score, _ ->
                onRecordQuizScore(lessonId, score)
            }
        )
    }

    if (showWordExplorer) {
        WordGrammarExplorerDialog(
            initialWord = wordExplorerInitialWord,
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
                            text = if (isTa) lesson.titleTa else lesson.titleEn,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            color = PolishSlate900,
                            maxLines = 1
                        )
                        Text(
                            text = if (isTa) lesson.simpleExplanationTa else lesson.simpleExplanationEn,
                            fontSize = 11.sp,
                            color = PolishSlate500,
                            maxLines = 1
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
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (lesson.contentStatus == "placeholder") Color(0xFFFFF3E0) else PolishGoldContainer,
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Text(
                            text = if (lesson.contentStatus == "placeholder") AppStrings.tr(language, "demo_content_badge")
                            else AppStrings.tr(language, "verified_content_badge"),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (lesson.contentStatus == "placeholder") Color(0xFFE65100) else PolishGold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PolishBackground)
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp,
                border = BorderStroke(1.dp, PolishCreamBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Practice Button
                    OutlinedButton(
                        onClick = { showPracticeDialog = true },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("grammar_practice_btn"),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, PolishCrimson)
                    ) {
                        Icon(Icons.Default.Psychology, contentDescription = null, tint = PolishCrimson, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = AppStrings.tr(language, "practice_btn"),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishCrimson
                        )
                    }

                    // Quiz Button
                    Button(
                        onClick = { showQuizDialog = true },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("grammar_quiz_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = AppStrings.tr(language, "quiz_btn"),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        },
        containerColor = PolishBackground
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .testTag("grammar_lesson_content"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Simple Explanation Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCrimsonContainer),
                    border = BorderStroke(1.dp, PolishCrimson.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Info,
                                contentDescription = null,
                                tint = PolishCrimson,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = AppStrings.tr(language, "simple_explanation_label"),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishCrimson
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isTa) lesson.simpleExplanationTa else lesson.simpleExplanationEn,
                            fontSize = 14.sp,
                            color = PolishSlate900,
                            lineHeight = 22.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Detailed Explanation Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (isTa) "விரிவான இலக்கண விளக்கம்" else "Detailed Explanation",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isTa) lesson.detailedExplanationTa else lesson.detailedExplanationEn,
                            fontSize = 13.sp,
                            color = PolishSlate700,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            // Examples Section
            if (lesson.examples.isNotEmpty()) {
                item {
                    Text(
                        text = if (isTa) "எடுத்துக்காட்டுகள்" else "Examples & Breakdown",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900
                    )
                }

                items(lesson.examples.size) { index ->
                    val example = lesson.examples[index]
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, PolishCreamBorder)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            // Example header
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = example.tamil,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishCrimson
                                )
                                if (example.breakdown.isNotEmpty()) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = PolishCreamCard,
                                        modifier = Modifier.clickable {
                                            wordExplorerInitialWord = example.tamil
                                            showWordExplorer = true
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                Icons.Default.AutoAwesome,
                                                contentDescription = null,
                                                tint = PolishCrimson,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = if (isTa) "ஆராய்க" else "Analyze",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PolishCrimson
                                            )
                                        }
                                    }
                                }
                            }

                            if (!isTa && example.english.isNotBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = example.english,
                                    fontSize = 12.sp,
                                    color = PolishSlate500
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isTa) example.explanationTa else example.explanationEn,
                                fontSize = 12.sp,
                                color = PolishSlate700,
                                lineHeight = 17.sp
                            )

                            // Token tags if available
                            if (example.breakdown.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    example.breakdown.forEach { token ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = PolishCreamCard,
                                            border = BorderStroke(1.dp, PolishCreamBorder),
                                            modifier = Modifier.clickable {
                                                wordExplorerInitialWord = token.word
                                                showWordExplorer = true
                                            }
                                        ) {
                                            Text(
                                                text = "${token.word} (${if (isTa) token.roleTa else token.roleEn})",
                                                fontSize = 11.sp,
                                                color = PolishSlate700,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Important Rules Card
            if (lesson.rules.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, PolishCreamBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFE8F5E9)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = Color(0xFF2E7D32),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = AppStrings.tr(language, "important_rules_label"),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            val rules = if (isTa) lesson.rules else lesson.rules
                            rules.forEachIndexed { idx, rule ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "•",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF2E7D32),
                                        modifier = Modifier.padding(end = 8.dp)
                                    )
                                    Text(
                                        text = if (isTa) rule.descTa else rule.descEn,
                                        fontSize = 13.sp,
                                        color = PolishSlate700,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Common Mistakes Card
            if (lesson.commonMistakes.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1)),
                        border = BorderStroke(1.dp, Color(0xFFFFE082))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFFFECB3)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Warning,
                                        contentDescription = null,
                                        tint = Color(0xFFF57F17),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = AppStrings.tr(language, "common_mistakes_label"),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF5D4037)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            val mistakes = if (isTa) lesson.commonMistakes else lesson.commonMistakes
                            mistakes.forEach { mistake ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "⚠️",
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(end = 8.dp)
                                    )
                                    Text(
                                        text = if (isTa) mistake.explanationTa else mistake.explanationEn,
                                        fontSize = 12.sp,
                                        color = Color(0xFF4E342E),
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Ask Tamil Nanban CTA for this Lesson
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val prompt = if (isTa) {
                                "'${lesson.titleTa}' இலக்கணப் பாடம் பற்றிய கூடுதல் விளக்கங்கள் மற்றும் எடுத்துக்காட்டுகளைத் தரவும்."
                            } else {
                                "Explain '${lesson.titleEn}' in Tamil grammar with more examples."
                            }
                            onAskAi(prompt)
                        },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Psychology,
                            contentDescription = null,
                            tint = PolishCrimson,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${AppStrings.tr(language, "ask_tamil_nanban")} - ${if (isTa) lesson.titleTa else lesson.titleEn}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            Text(
                                text = if (isTa) "இப்பாடத்திற்கான ஐயங்களைக் கேட்க" else "Ask questions about this lesson",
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
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
