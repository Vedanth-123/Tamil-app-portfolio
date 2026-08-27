package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.PolishBronze
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishUmber

enum class TamizhosaiLogoVariant {
    FULL,       // Icon + தமிழோசை + Tamizhosai
    COMPACT,    // Icon + தமிழோசை
    ICON_ONLY   // Icon Only
}

@Composable
fun TamizhosaiLogo(
    modifier: Modifier = Modifier,
    variant: TamizhosaiLogoVariant = TamizhosaiLogoVariant.FULL,
    iconSize: Dp = 40.dp,
    textColor: Color = PolishMaroon,
    subtitleColor: Color = PolishSlate400,
    showTagline: Boolean = false,
    taglineText: String = "Listen. Understand. Learn Tamil.",
    onClick: (() -> Unit)? = null
) {
    val clickModifier = if (onClick != null) {
        Modifier.clickable(onClick = onClick)
    } else {
        Modifier
    }

    Row(
        modifier = modifier
            .then(clickModifier)
            .testTag("tamizhosai_logo"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Logo Icon Emblem
        TamizhosaiLogoIcon(size = iconSize)

        when (variant) {
            TamizhosaiLogoVariant.FULL -> {
                Column(verticalArrangement = Arrangement.Center) {
                    val titleSize = (iconSize.value * 0.52f).coerceIn(16f, 26f).sp
                    val subTitleSize = (iconSize.value * 0.30f).coerceIn(10f, 13f).sp
                    val lineHt = (iconSize.value * 0.56f).coerceIn(18f, 28f).sp

                    Text(
                        text = "தமிழோசை",
                        fontSize = titleSize,
                        fontWeight = FontWeight.Bold,
                        color = textColor,
                        letterSpacing = (-0.3).sp,
                        lineHeight = lineHt
                    )
                    Text(
                        text = "Tamizhosai",
                        fontSize = subTitleSize,
                        fontWeight = FontWeight.SemiBold,
                        color = PolishUmber,
                        letterSpacing = 0.5.sp
                    )
                    if (showTagline) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = taglineText,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Medium,
                            color = subtitleColor,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }
            TamizhosaiLogoVariant.COMPACT -> {
                val compactSize = (iconSize.value * 0.55f).coerceIn(16f, 24f).sp
                Text(
                    text = "தமிழோசை",
                    fontSize = compactSize,
                    fontWeight = FontWeight.Bold,
                    color = textColor,
                    letterSpacing = (-0.3).sp
                )
            }
            TamizhosaiLogoVariant.ICON_ONLY -> {
                // No text
            }
        }
    }
}

@Composable
fun TamizhosaiLogoIcon(
    modifier: Modifier = Modifier,
    size: Dp = 40.dp
) {
    val cornerRadius = (size * 0.28f).coerceAtLeast(8.dp)

    Box(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = 2.dp,
                shape = RoundedCornerShape(cornerRadius),
                ambientColor = PolishCrimson.copy(alpha = 0.15f),
                spotColor = PolishMaroon.copy(alpha = 0.25f)
            )
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFFFDF8),
                        Color(0xFFFFF5EE)
                    )
                )
            )
            .border(
                width = 1.2.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        PolishCreamBorder,
                        PolishCrimsonContainer
                    )
                ),
                shape = RoundedCornerShape(cornerRadius)
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.tamizhosai_logo_mark),
            contentDescription = "Tamizhosai Logo",
            modifier = Modifier
                .size(size * 0.88f)
                .clip(RoundedCornerShape(cornerRadius * 0.8f)),
            contentScale = ContentScale.Fit
        )
    }
}
