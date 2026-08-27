package com.example.ui.components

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
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.LiteraryCategory
import com.example.data.model.LiteraryWork
import com.example.data.model.PoemItem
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
import com.example.ui.theme.SangamCrimson
import com.example.ui.theme.TempleGold

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PoemCard(
    poem: PoemItem,
    isPlaying: Boolean,
    isBookmarked: Boolean,
    onReadClick: (String) -> Unit,
    onListenClick: (PoemItem) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    val isTa = language == AppLanguage.TA

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("poem_card_${poem.id}")
            .clickable { onReadClick(poem.id) },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = PolishCreamCard,
                        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder),
                        modifier = Modifier.padding(end = 6.dp)
                    ) {
                        Text(
                            text = if (isTa) poem.workTitleTa else poem.workTitleEn,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishUmber,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Text(
                        text = poem.poemNumber,
                        fontSize = 11.sp,
                        color = PolishSlate400,
                        modifier = Modifier.padding(end = 6.dp)
                    )

                    // Content Status Badge
                    if (poem.contentStatus == "verified") {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFE8F5E9),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFA5D6A7))
                        ) {
                            Text(
                                text = "✓ ${AppStrings.tr(language, "status_verified")}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF2E7D32),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color(0xFFFFF3E0),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFCC80))
                        ) {
                            Text(
                                text = "⚠ ${AppStrings.tr(language, "status_placeholder")}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFE65100),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                IconButton(
                    onClick = { onBookmarkToggle(poem.id) },
                    modifier = Modifier.size(36.dp).testTag("bookmark_button_${poem.id}")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = if (isBookmarked) AppStrings.tr(language, "bookmarked") else AppStrings.tr(language, "bookmark"),
                        tint = if (isBookmarked) PolishCrimson else PolishSlate400
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isTa) poem.titleTa else "${poem.titleTa} (${poem.titleEn})",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = PolishSlate900,
                modifier = Modifier.testTag("poem_title_${poem.id}")
            )

            Text(
                text = "${AppStrings.tr(language, "poet_label")}: ${poem.poetTa} • ${poem.meterTa}",
                fontSize = 12.sp,
                color = PolishSlate500,
                modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
            )

            // Quoted verse preview box (classical verse stays in Tamil)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(PolishSlate100.copy(alpha = 0.7f))
                    .padding(14.dp)
            ) {
                Column {
                    poem.poemLinesTa.take(3).forEach { line ->
                        Text(
                            text = line,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishSlate900,
                            lineHeight = 22.sp
                        )
                    }
                    if (poem.poemLinesTa.size > 3) {
                        Text(
                            text = "...",
                            fontSize = 12.sp,
                            color = PolishCrimson,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (isTa) poem.simpleMeaningTa else poem.englishMeaning,
                fontSize = 13.sp,
                color = PolishSlate500,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ElevatedButton(
                    onClick = { onListenClick(poem) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("poem_listen_button_${poem.id}"),
                    colors = ButtonDefaults.elevatedButtonColors(
                        containerColor = if (isPlaying) PolishCrimson else PolishCreamCard,
                        contentColor = if (isPlaying) Color.White else PolishUmber
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.Headphones,
                        contentDescription = AppStrings.tr(language, "listen"),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isPlaying) AppStrings.tr(language, "pause") else AppStrings.tr(language, "listen"),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                OutlinedButton(
                    onClick = { onReadClick(poem.id) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("poem_read_button_${poem.id}"),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline)
                ) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = AppStrings.tr(language, "read"),
                        tint = PolishSlate700,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = AppStrings.tr(language, "read"),
                        fontWeight = FontWeight.Bold,
                        color = PolishSlate700,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryCard(
    category: LiteraryCategory,
    isSelected: Boolean,
    onClick: () -> Unit,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    val isTa = language == AppLanguage.TA

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("category_card_${category.id}")
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) PolishCrimsonContainer else Color.White
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isSelected) PolishCrimson else PolishOutline
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(Color(category.colorHex).copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AutoStories,
                    contentDescription = if (isTa) category.titleTa else category.titleEn,
                    tint = Color(category.colorHex),
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isTa) category.titleTa else category.titleEn,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate900
                )
                Text(
                    text = if (isTa) category.titleEn else category.titleTa,
                    fontSize = 12.sp,
                    color = PolishSlate400
                )
                Text(
                    text = if (isTa) category.descriptionTa else category.descriptionEn,
                    fontSize = 12.sp,
                    color = PolishSlate500,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = PolishSlate100,
                modifier = Modifier.padding(start = 4.dp)
            ) {
                Text(
                    text = "${category.worksCount} ${AppStrings.tr(language, "works_count")}",
                    fontSize = 11.sp,
                    color = PolishSlate700,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
fun LiteraryWorkCard(
    work: LiteraryWork,
    onClick: () -> Unit,
    language: AppLanguage = AppLanguage.EN,
    modifier: Modifier = Modifier
) {
    val isTa = language == AppLanguage.TA

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("work_card_${work.id}")
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, PolishOutline),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isTa) work.titleTa else "${work.titleTa} (${work.titleEn})",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )
                Text(
                    text = "${work.totalVerses} ${AppStrings.tr(language, "verses_count")}",
                    fontSize = 12.sp,
                    color = PolishBronze,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "${if (isTa) work.titleEn else work.titleTa} • ${if (isTa) work.eraTa else work.eraEn}",
                fontSize = 12.sp,
                color = PolishSlate400
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isTa) work.descriptionTa else work.descriptionEn,
                fontSize = 13.sp,
                color = PolishSlate700,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "${AppStrings.tr(language, "poet_label")}: ${work.authorTa}",
                fontSize = 12.sp,
                color = PolishSlate500,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

