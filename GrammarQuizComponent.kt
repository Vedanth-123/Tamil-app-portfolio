package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.GrammarQuizQuestion
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate100
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900

@Composable
fun GrammarQuizDialog(
    lessonTitleTa: String,
    lessonTitleEn: String,
    questions: List<GrammarQuizQuestion>,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onQuizCompleted: (score: Int, total: Int) -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var isSubmitted by remember { mutableStateOf(false) }
    var correctCount by remember { mutableStateOf(0) }
    var isQuizFinished by remember { mutableStateOf(false) }
    val isTa = language == AppLanguage.TA

    if (questions.isEmpty()) return

    val currentQuestion = questions[currentIndex.coerceIn(0, questions.size - 1)]

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .testTag("grammar_quiz_dialog"),
            shape = RoundedCornerShape(24.dp),
            color = PolishBackground,
            tonalElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                if (!isQuizFinished) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(PolishCrimsonContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Quiz,
                                    contentDescription = null,
                                    tint = PolishCrimson,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = AppStrings.tr(language, "quiz_btn"),
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = "${if (isTa) lessonTitleTa else lessonTitleEn} • ${currentIndex + 1} / ${questions.size}",
                                    fontSize = 11.sp,
                                    color = PolishSlate500
                                )
                            }
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = PolishSlate400)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Progress bar
                    LinearProgressIndicator(
                        progress = { ((currentIndex + 1).toFloat() / questions.size) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = PolishCrimson,
                        trackColor = PolishSlate100
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Question Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, PolishCreamBorder)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = if (isTa) currentQuestion.questionTa else currentQuestion.questionEn,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900,
                                lineHeight = 22.sp
                            )
                            if (!isTa && currentQuestion.questionTa.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = currentQuestion.questionTa,
                                    fontSize = 13.sp,
                                    color = PolishSlate500
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Options
                    val options = if (isTa) currentQuestion.optionsTa else currentQuestion.optionsEn
                    options.forEachIndexed { index, optionText ->
                        val isSelected = selectedOptionIndex == index
                        val isCorrect = index == currentQuestion.correctIndex

                        val cardBg = when {
                            !isSubmitted && isSelected -> PolishCrimsonContainer
                            isSubmitted && isCorrect -> Color(0xFFE8F5E9)
                            isSubmitted && isSelected && !isCorrect -> Color(0xFFFFEBEE)
                            else -> Color.White
                        }

                        val borderColor = when {
                            !isSubmitted && isSelected -> PolishCrimson
                            isSubmitted && isCorrect -> Color(0xFF2E7D32)
                            isSubmitted && isSelected && !isCorrect -> Color(0xFFC62828)
                            else -> PolishOutline
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable(enabled = !isSubmitted) {
                                    selectedOptionIndex = index
                                },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBg),
                            border = BorderStroke(1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${('A' + index)}.  $optionText",
                                    fontSize = 14.sp,
                                    fontWeight = if (isSelected || (isSubmitted && isCorrect)) FontWeight.Bold else FontWeight.Normal,
                                    color = when {
                                        isSubmitted && isCorrect -> Color(0xFF2E7D32)
                                        isSubmitted && isSelected && !isCorrect -> Color(0xFFC62828)
                                        else -> PolishSlate900
                                    }
                                )

                                if (isSubmitted) {
                                    if (isCorrect) {
                                        Icon(Icons.Default.Check, contentDescription = "Correct", tint = Color(0xFF2E7D32))
                                    } else if (isSelected) {
                                        Icon(Icons.Default.Close, contentDescription = "Incorrect", tint = Color(0xFFC62828))
                                    }
                                }
                            }
                        }
                    }

                    // Explanation feedback
                    AnimatedVisibility(visible = isSubmitted) {
                        val wasCorrect = selectedOptionIndex == currentQuestion.correctIndex
                        Column(modifier = Modifier.padding(top = 10.dp)) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (wasCorrect) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                                border = BorderStroke(1.dp, if (wasCorrect) Color(0xFF81C784) else Color(0xFFEF9A9A)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(
                                        text = if (wasCorrect) AppStrings.tr(language, "correct_badge") else AppStrings.tr(language, "try_again_badge"),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (wasCorrect) Color(0xFF2E7D32) else Color(0xFFC62828)
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = if (isTa) currentQuestion.explanationTa else currentQuestion.explanationEn,
                                        fontSize = 11.sp,
                                        color = PolishSlate700
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (!isSubmitted) {
                        Button(
                            onClick = {
                                if (selectedOptionIndex != null) {
                                    isSubmitted = true
                                    if (selectedOptionIndex == currentQuestion.correctIndex) {
                                        correctCount++
                                    }
                                }
                            },
                            enabled = selectedOptionIndex != null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("submit_quiz_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = if (isTa) "பதிலைச் சமர்ப்பிக்க" else "Submit Answer", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(
                            onClick = {
                                if (currentIndex < questions.size - 1) {
                                    currentIndex++
                                    selectedOptionIndex = null
                                    isSubmitted = false
                                } else {
                                    isQuizFinished = true
                                    onQuizCompleted(correctCount, questions.size)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("next_quiz_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = if (currentIndex < questions.size - 1) {
                                    if (isTa) "அடுத்த வினா" else "Next Question"
                                } else {
                                    if (isTa) "முடிவுகளைக் காண்க" else "View Results"
                                },
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                } else {
                    // Quiz Finished Summary
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFFFF8E1)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = PolishGold,
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = if (isTa) "வினாடி வினா நிறைவு!" else "Quiz Completed!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "${AppStrings.tr(language, "score_label")}: $correctCount / ${questions.size}",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = PolishCrimson
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        val percentage = (correctCount * 100) / questions.size
                        Text(
                            text = if (percentage >= 80) {
                                if (isTa) "அருமை! இலக்கணத்தை மிகச் சிறப்பாகப் புரிந்து கொண்டுள்ளீர்கள்." else "Excellent! You have mastered this grammar concept."
                            } else {
                                if (isTa) "நன்று! மேலும் பயிற்சி செய்து தேர்ச்சி பெறலாம்." else "Good job! Practice more to master all rules."
                            },
                            fontSize = 13.sp,
                            color = PolishSlate500,
                            textAlign = TextAlign.Center,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = onDismiss,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = if (isTa) "நிறைவு செய்க" else "Close", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
