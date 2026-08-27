package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishSlate200
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate600
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishSurface

@Composable
fun LanguageSwitchToggle(
    currentLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .testTag("language_toggle_container")
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFFF1F5F9))
            .border(1.dp, PolishSlate200, RoundedCornerShape(20.dp))
            .padding(3.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tamil Option
            val isTa = currentLanguage == AppLanguage.TA
            val taBgColor by animateColorAsState(
                targetValue = if (isTa) PolishCrimson else Color.Transparent,
                label = "ta_bg"
            )
            val taTextColor by animateColorAsState(
                targetValue = if (isTa) Color.White else PolishSlate600,
                label = "ta_text"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(taBgColor)
                    .clickable { onLanguageSelected(AppLanguage.TA) }
                    .padding(horizontal = 10.dp, vertical = 5.dp)
                    .testTag("lang_toggle_tamil"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "தமிழ்",
                    fontSize = 12.sp,
                    fontWeight = if (isTa) FontWeight.Bold else FontWeight.Medium,
                    color = taTextColor
                )
            }

            // English Option
            val isEn = currentLanguage == AppLanguage.EN
            val enBgColor by animateColorAsState(
                targetValue = if (isEn) PolishCrimson else Color.Transparent,
                label = "en_bg"
            )
            val enTextColor by animateColorAsState(
                targetValue = if (isEn) Color.White else PolishSlate600,
                label = "en_text"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(enBgColor)
                    .clickable { onLanguageSelected(AppLanguage.EN) }
                    .padding(horizontal = 10.dp, vertical = 5.dp)
                    .testTag("lang_toggle_english"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "English",
                    fontSize = 12.sp,
                    fontWeight = if (isEn) FontWeight.Bold else FontWeight.Medium,
                    color = enTextColor
                )
            }
        }
    }
}
