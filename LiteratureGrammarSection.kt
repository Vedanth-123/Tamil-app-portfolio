package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.repository.TamilGrammarRepository
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiteratureGrammarSection(
    poemId: String,
    poemTitleTa: String,
    poemTitleEn: String,
    grammarRepo: TamilGrammarRepository,
    language: AppLanguage,
    onNavigateToLesson: (String) -> Unit,
    onWordClick: (String) -> Unit,
    onAskAi: (String) -> Unit
) {
    val isTa = language == AppLanguage.TA
    val analysis = remember(poemId) { grammarRepo.getGrammarForPoem(poemId) }
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .testTag("literature_grammar_section"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, PolishCreamBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { isExpanded = !isExpanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(PolishCrimsonContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = PolishCrimson,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = AppStrings.tr(language, "learn_grammar_from_this"),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Text(
                            text = if (isTa) "இலக்கிய வரிகளின் இலக்கண நுணுக்கங்கள்" else "Grammatical concepts used in this verse",
                            fontSize = 11.sp,
                            color = PolishSlate500
                        )
                    }
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = PolishSlate500
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    if (analysis != null && analysis.isAvailable) {
                        // Overview
                        Text(
                            text = if (isTa) analysis.specialNotesTa else analysis.specialNotesEn,
                            fontSize = 13.sp,
                            color = PolishSlate700,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Token Breakdown Chips
                        Text(
                            text = AppStrings.tr(language, "grammar_token_breakdown") + ":",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            analysis.words.forEach { token ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = PolishCreamCard,
                                    border = BorderStroke(1.dp, PolishCreamBorder),
                                    modifier = Modifier.clickable { onWordClick(token.word) }
                                ) {
                                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)) {
                                        Text(
                                            text = token.word,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PolishCrimson
                                        )
                                        Text(
                                            text = if (isTa) token.categoryTa else token.categoryEn,
                                            fontSize = 10.sp,
                                            color = PolishSlate500
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        // Fallback message when unavailable
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = AppStrings.tr(language, "grammar_analysis_not_available"),
                                fontSize = 13.sp,
                                color = PolishSlate500,
                                lineHeight = 18.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = {
                                    val query = if (isTa) {
                                        "'$poemTitleTa' பாடலின் இலக்கண நயங்கள் மற்றும் சொல் இலக்கணத்தை விளக்குங்கள்."
                                    } else {
                                        "Explain the grammatical concepts in the verse '$poemTitleEn'."
                                    }
                                    onAskAi(query)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.Psychology, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = AppStrings.tr(language, "ask_tamil_nanban"),
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
