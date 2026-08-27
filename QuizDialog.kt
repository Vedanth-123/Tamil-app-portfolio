package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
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
import com.example.ui.viewmodel.ActiveQuizState

@Composable
fun QuizDialog(
    quizState: ActiveQuizState,
    onOptionSelected: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onDismiss: () -> Unit,
    onRestart: (() -> Unit)? = null,
    language: AppLanguage = AppLanguage.EN
) {
    val isTa = language == AppLanguage.TA
    val questionsList = if (quizState.questions.isNotEmpty()) quizState.questions else quizState.poem.quizQuestions
    val totalCount = questionsList.size
    val currentQ = questionsList.getOrNull(quizState.currentQuestionIndex)

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
                .testTag("quiz_dialog"),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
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
                                imageVector = Icons.Default.School,
                                contentDescription = "Quiz",
                                tint = PolishCrimson,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (isTa) quizState.titleTa else quizState.titleEn,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            Text(
                                text = AppStrings.tr(language, "quiz_title"),
                                fontSize = 11.sp,
                                color = PolishSlate500
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("quiz_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = PolishSlate400
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (quizState.isQuizFinished) {
                    // Result Screen
                    val score = quizState.correctAnswersCount
                    val percentage = if (totalCount > 0) (score * 100) / totalCount else 0
                    val earnedXp = score * 20 + 15

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(76.dp)
                                .clip(CircleShape)
                                .background(
                                    if (percentage >= 70) PolishBronze.copy(alpha = 0.15f)
                                    else PolishCrimsonContainer
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (percentage >= 70) Icons.Default.EmojiEvents else Icons.Default.Stars,
                                contentDescription = "Score",
                                tint = if (percentage >= 70) PolishBronze else PolishCrimson,
                                modifier = Modifier.size(44.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = if (percentage >= 70) {
                                AppStrings.tr(language, "quiz_congrats")
                            } else {
                                if (isTa) "நன்றாக முயற்சி செய்தீர்கள்!" else "Good Effort!"
                            },
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishMaroon,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "$score / $totalCount ${AppStrings.tr(language, "quiz_score_msg")} ($percentage%)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishSlate700,
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = PolishCreamCard,
                            border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                            modifier = Modifier.padding(top = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Stars,
                                    contentDescription = "XP",
                                    tint = PolishBronze,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "+$earnedXp XP ${AppStrings.tr(language, "xp_added")}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishUmber
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (onRestart != null) {
                                OutlinedButton(
                                    onClick = onRestart,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("quiz_restart_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Retry",
                                        tint = PolishSlate700,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isTa) "மீண்டும்" else "Retry",
                                        fontWeight = FontWeight.SemiBold,
                                        color = PolishSlate700,
                                        fontSize = 13.sp
                                    )
                                }
                            }

                            Button(
                                onClick = onDismiss,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("quiz_complete_button"),
                                colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text(
                                    text = AppStrings.tr(language, "quiz_complete"),
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }
                } else if (currentQ != null) {
                    // Progress Indicator
                    val progress = (quizState.currentQuestionIndex + 1).toFloat() / totalCount.toFloat()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${AppStrings.tr(language, "question_prefix")} ${quizState.currentQuestionIndex + 1} / $totalCount",
                            fontSize = 12.sp,
                            color = PolishCrimson,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isTa) quizState.titleTa else quizState.titleEn,
                            fontSize = 11.sp,
                            color = PolishSlate400
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = PolishCrimson,
                        trackColor = PolishSlate100
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    val questionText = if (isTa || currentQ.questionEn.isBlank()) currentQ.questionTa else currentQ.questionEn

                    Text(
                        text = questionText,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate900,
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Options
                    val options = if (!isTa && currentQ.optionsEn.isNotEmpty()) currentQ.optionsEn else currentQ.optionsTa

                    options.forEachIndexed { index, optionText ->
                        val isSelected = quizState.selectedOptionIndex == index
                        val isCorrect = index == currentQ.correctIndex
                        val isSubmitted = quizState.isAnswerSubmitted

                        val bgColor = when {
                            isSubmitted && isCorrect -> Color(0xFF2D6A4F).copy(alpha = 0.12f)
                            isSubmitted && isSelected && !isCorrect -> Color(0xFFDC2626).copy(alpha = 0.1f)
                            isSelected -> PolishCrimsonContainer
                            else -> PolishSlate100
                        }

                        val borderColor = when {
                            isSubmitted && isCorrect -> Color(0xFF2D6A4F)
                            isSubmitted && isSelected && !isCorrect -> Color(0xFFDC2626)
                            isSelected -> PolishCrimson
                            else -> PolishOutline
                        }

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .border(1.5.dp, borderColor, RoundedCornerShape(12.dp))
                                .clickable(enabled = !isSubmitted) { onOptionSelected(index) }
                                .testTag("quiz_option_$index"),
                            color = bgColor
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected || (isSubmitted && isCorrect)) PolishCrimson
                                             else PolishSlate400
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${index + 1}",
                                        fontSize = 11.sp,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = optionText,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected || (isSubmitted && isCorrect)) FontWeight.Bold else FontWeight.Normal,
                                    color = PolishSlate900,
                                    modifier = Modifier.weight(1f)
                                )

                                if (isSubmitted) {
                                    if (isCorrect) {
                                        Icon(
                                            imageVector = Icons.Default.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = Color(0xFF2D6A4F),
                                            modifier = Modifier.size(20.dp)
                                        )
                                    } else if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Default.Error,
                                            contentDescription = "Wrong",
                                            tint = Color(0xFFDC2626),
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Explanation when submitted
                    if (quizState.isAnswerSubmitted) {
                        val explanationText = if (!isTa && currentQ.explanationEn.isNotBlank()) {
                            currentQ.explanationEn
                        } else {
                            currentQ.explanationTa
                        }

                        if (explanationText.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = PolishCreamCard,
                                border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 10.dp)
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "${AppStrings.tr(language, "explanation_label")}:",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishUmber
                                    )
                                    Text(
                                        text = explanationText,
                                        fontSize = 12.sp,
                                        color = PolishSlate700,
                                        modifier = Modifier.padding(top = 2.dp),
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Action buttons
                    if (!quizState.isAnswerSubmitted) {
                        Button(
                            onClick = onSubmitAnswer,
                            enabled = quizState.selectedOptionIndex != null,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PolishCrimson,
                                disabledContainerColor = PolishCrimson.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quiz_submit_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = AppStrings.tr(language, "quiz_submit"),
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    } else {
                        Button(
                            onClick = onNextQuestion,
                            colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quiz_next_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            val isLast = quizState.currentQuestionIndex >= totalCount - 1
                            Text(
                                text = if (isLast) AppStrings.tr(language, "quiz_finish") else AppStrings.tr(language, "quiz_next"),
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

