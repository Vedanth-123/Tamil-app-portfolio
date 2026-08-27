package com.example.ui.components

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.GrammarWordAnalysis
import com.example.data.repository.TamilGrammarRepository
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishGold
import com.example.ui.theme.PolishOutline
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishUmber

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordGrammarExplorerDialog(
    initialWord: String = "",
    poemWords: List<String> = emptyList(),
    grammarRepo: TamilGrammarRepository,
    language: AppLanguage,
    onDismiss: () -> Unit,
    onAskAi: (String) -> Unit,
    onNavigateToLesson: ((String) -> Unit)? = null
) {
    var searchInput by remember { mutableStateOf(initialWord) }
    var currentAnalysis by remember {
        mutableStateOf(
            if (initialWord.isNotBlank()) grammarRepo.analyzeWord(initialWord)
            else null
        )
    }
    val focusManager = LocalFocusManager.current
    val isTa = language == AppLanguage.TA

    val sampleWords = if (poemWords.isNotEmpty()) {
        (poemWords + listOf("சென்றான்", "கற்க", "யாதும்", "மரம்", "படித்தான்", "செம்புலம்", "எழிலி", "கசடற", "உண்டி")).distinct().take(10)
    } else {
        listOf("சென்றான்", "கற்க", "யாதும்", "மரம்", "படித்தான்", "அவன்", "செம்புலம்", "எழிலி", "கசடற", "உண்டி")
    }

    fun performSearch() {
        focusManager.clearFocus()
        if (searchInput.isNotBlank()) {
            currentAnalysis = grammarRepo.analyzeWord(searchInput)
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .testTag("word_grammar_explorer_dialog"),
            shape = RoundedCornerShape(24.dp),
            color = PolishBackground,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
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
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = PolishCrimson,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = AppStrings.tr(language, "grammar_explorer_title"),
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishSlate900
                            )
                            Text(
                                text = if (isTa) "நம்பகமான இலக்கண பகுப்பாய்வு" else "Reliable Grammar Breakdown",
                                fontSize = 11.sp,
                                color = PolishSlate500
                            )
                        }
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = PolishSlate400)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Input Field
                OutlinedTextField(
                    value = searchInput,
                    onValueChange = { searchInput = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("word_grammar_input"),
                    placeholder = {
                        Text(
                            AppStrings.tr(language, "grammar_explorer_placeholder"),
                            fontSize = 13.sp,
                            color = PolishSlate400
                        )
                    },
                    trailingIcon = {
                        IconButton(onClick = { performSearch() }) {
                            Icon(Icons.Default.Search, contentDescription = "Search", tint = PolishCrimson)
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PolishCrimson,
                        unfocusedBorderColor = PolishOutline,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { performSearch() })
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Suggested chips
                Text(
                    text = if (poemWords.isNotEmpty()) {
                        if (isTa) "இப்பாடலில் உள்ள சொற்கள் / தெரிவுகள்:" else "Words from this verse & suggestions:"
                    } else {
                        if (isTa) "பரிந்துரைக்கப்படும் சொற்கள்:" else "Suggested Words:"
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PolishSlate700
                )
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    sampleWords.forEach { word ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (searchInput == word) PolishCrimsonContainer else PolishCreamCard,
                            border = BorderStroke(1.dp, if (searchInput == word) PolishCrimson else PolishCreamBorder),
                            modifier = Modifier.clickable {
                                searchInput = word
                                currentAnalysis = grammarRepo.analyzeWord(word)
                            }
                        ) {
                            Text(
                                text = word,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (searchInput == word) PolishCrimson else PolishSlate900,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Analysis Result Box
                currentAnalysis?.let { analysis ->
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("grammar_word_analysis_card"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, PolishCreamBorder),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            if (analysis.isAvailable) {
                                // Word & Category
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = analysis.word,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishCrimson
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = PolishCrimsonContainer
                                    ) {
                                        Text(
                                            text = if (isTa) analysis.categoryTa else analysis.categoryEn,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = PolishCrimson,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                if (analysis.rootWord.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "${if (isTa) "வேர்ச்சொல் / பகுதி:" else "Root / Base:"} ${analysis.rootWord}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = PolishGold
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(1.dp)
                                        .background(PolishOutline)
                                )
                                Spacer(modifier = Modifier.height(10.dp))

                                // Meaning
                                Text(
                                    text = if (isTa) "பொருள்:" else "Meaning:",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate500
                                )
                                Text(
                                    text = if (isTa) analysis.meaningTa else analysis.meaningEn,
                                    fontSize = 14.sp,
                                    color = PolishSlate900,
                                    lineHeight = 20.sp
                                )

                                if (analysis.grammaticalBreakdown.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = if (isTa) "இலக்கணப் பகுப்பாய்வு:" else "Grammatical Breakdown:",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishSlate500
                                    )
                                    Text(
                                        text = analysis.grammaticalBreakdown,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = PolishSlate700,
                                        lineHeight = 18.sp
                                    )
                                }

                                if (analysis.exampleSentenceTa.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = if (isTa) "பயன்பாட்டு உதாரணம்:" else "Usage Example:",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishSlate500
                                    )
                                    Text(
                                        text = analysis.exampleSentenceTa,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = PolishSlate900
                                    )
                                    if (!isTa && analysis.exampleSentenceEn.isNotBlank()) {
                                        Text(
                                            text = analysis.exampleSentenceEn,
                                            fontSize = 12.sp,
                                            color = PolishSlate500
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Action Buttons for this Analyzed Word
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            onDismiss()
                                            onAskAi(
                                                if (isTa) {
                                                    "'${analysis.word}' என்ற சொல்லின் இலக்கண அமைப்பு மற்றும் பயன்பாட்டை விளக்குங்கள்."
                                                } else {
                                                    "Explain the grammatical structure and literary usage of the Tamil word '${analysis.word}'."
                                                }
                                            )
                                        },
                                        modifier = Modifier.weight(1f),
                                        colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson),
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Icon(Icons.Default.Psychology, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = AppStrings.tr(language, "ask_tamil_nanban"),
                                            fontSize = 11.sp,
                                            maxLines = 1
                                        )
                                    }

                                    if (onNavigateToLesson != null) {
                                        OutlinedButton(
                                            onClick = {
                                                onDismiss()
                                                onNavigateToLesson("solliyal_intro")
                                            },
                                            modifier = Modifier.weight(1f),
                                            shape = RoundedCornerShape(10.dp),
                                            border = BorderStroke(1.dp, PolishCrimson)
                                        ) {
                                            Icon(Icons.Default.School, contentDescription = null, tint = PolishCrimson, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = if (isTa) "இலக்கணம் கற்க" else "Learn Grammar",
                                                color = PolishCrimson,
                                                fontSize = 11.sp,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            } else {
                                // Fallback when uncertain or unavailable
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
                                            onDismiss()
                                            onAskAi(if (isTa) "'${analysis.word}' சொல்லின் இலக்கண வகையை எளிய முறையில் விளக்குங்கள்." else "Explain the grammar of the Tamil word '${analysis.word}'.")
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
    }
}

