package com.example.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.ui.components.LanguageSwitchToggle
import com.example.ui.components.TamizhosaiLogo
import com.example.ui.components.TamizhosaiLogoVariant
import com.example.ui.theme.PalmLeafGreen
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishSand
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.TempleGold

@Composable
fun WelcomeScreen(
    language: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit,
    onNavigateToLogin: () -> Unit,
    onNavigateToSignup: () -> Unit
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        PolishSand.copy(alpha = 0.6f),
                        PolishBackground
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Language Switcher Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LanguageSwitchToggle(
                    currentLanguage = language,
                    onLanguageChange = onLanguageSelected
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // App Brand Emblem & Logo
            TamizhosaiLogo(
                variant = TamizhosaiLogoVariant.BANNER_CENTERED,
                language = language,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Welcome Text Banner
            Text(
                text = AppStrings.tr(language, "welcome_title"),
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PolishMaroon,
                textAlign = TextAlign.Center,
                modifier = Modifier.testTag("welcome_heading")
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = AppStrings.tr(language, "welcome_subtitle"),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = PolishSlate700,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Feature Highlights Grid / Cards
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                FeatureHighlightRow(
                    icon = Icons.Default.AutoStories,
                    iconBg = PolishCrimson.copy(alpha = 0.12f),
                    iconTint = PolishCrimson,
                    title = if (language == AppLanguage.TA) "சங்க இலக்கியப் பாடல்கள்" else "Sangam Literature Library",
                    description = if (language == AppLanguage.TA) "குறுந்தொகை, புறநானூறு, திருக்குறள் உள்ளிட்ட 40+ நூல்கள்" else "Rich collection of 40+ Sangam, Post-Sangam & Epics"
                )

                FeatureHighlightRow(
                    icon = Icons.Default.Headphones,
                    iconBg = TempleGold.copy(alpha = 0.2f),
                    iconTint = PolishMaroon,
                    title = if (language == AppLanguage.TA) "செம்மொழி ஒலிபெயர்ப்பு" else "Classical Audio Recitation",
                    description = if (language == AppLanguage.TA) "துல்லியமான உச்சரிப்புடன் பாடிப் பயிலலாம்" else "High-fidelity recitations with line-by-line sync"
                )

                FeatureHighlightRow(
                    icon = Icons.Default.School,
                    iconBg = PalmLeafGreen.copy(alpha = 0.15f),
                    iconTint = PalmLeafGreen,
                    title = if (language == AppLanguage.TA) "தொல்காப்பிய இலக்கணம்" else "Grammar Foundations",
                    description = if (language == AppLanguage.TA) "எழுத்து, சொல், பொருள், யாப்பு, அணி விதிகள்" else "Step-by-step masterclasses with practice quiz"
                )

                FeatureHighlightRow(
                    icon = Icons.Default.Psychology,
                    iconBg = PolishCrimson.copy(alpha = 0.1f),
                    iconTint = PolishCrimson,
                    title = if (language == AppLanguage.TA) "தமிழ் நண்பன் ஆசான்" else "Tamil Nanban AI Tutor",
                    description = if (language == AppLanguage.TA) "ஐயங்களைத் தீர்க்கும் செவ்வியல் இலக்கிய ஆசான்" else "Context-aware Classical Tamil Scholar to guide you"
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Primary CTAs
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onNavigateToLogin,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("welcome_login_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PolishCrimson,
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                ) {
                    Text(
                        text = AppStrings.tr(language, "btn_login"),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedButton(
                    onClick = onNavigateToSignup,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("welcome_signup_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = PolishMaroon
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = Brush.horizontalGradient(
                            colors = listOf(PolishCrimson, TempleGold)
                        )
                    )
                ) {
                    Text(
                        text = AppStrings.tr(language, "btn_create_account"),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun FeatureHighlightRow(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
        border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishSlate900
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = PolishSlate700,
                    lineHeight = 16.sp
                )
            }
        }
    }
}
