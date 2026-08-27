package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.localization.AppLanguage
import com.example.data.localization.AppStrings
import com.example.data.model.UserAccount
import com.example.data.model.UserSettings
import com.example.data.repository.UserProfileState
import com.example.ui.components.LanguageSwitchToggle
import com.example.ui.theme.PalmLeafGreen
import com.example.ui.theme.PolishBackground
import com.example.ui.theme.PolishCreamBorder
import com.example.ui.theme.PolishCreamCard
import com.example.ui.theme.PolishCrimson
import com.example.ui.theme.PolishCrimsonContainer
import com.example.ui.theme.PolishMaroon
import com.example.ui.theme.PolishSand
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.PolishSurface
import com.example.ui.theme.TempleGold

@Composable
fun SettingsScreen(
    userProfile: UserProfileState,
    currentUser: UserAccount?,
    language: AppLanguage,
    onNavigateBack: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
    onUpdateSettings: (UserSettings) -> Unit,
    onUpdateUserName: (String) -> Unit,
    onChangePassword: (String, String) -> Boolean,
    onLogout: () -> Unit
) {
    val scrollState = rememberScrollState()

    var showLogoutDialog by remember { mutableStateOf(false) }
    var showEditNameDialog by remember { mutableStateOf(false) }
    var showChangePasswordDialog by remember { mutableStateOf(false) }

    var editNameText by remember(userProfile.userName) { mutableStateOf(userProfile.userName) }
    var oldPasswordText by remember { mutableStateOf("") }
    var newPasswordText by remember { mutableStateOf("") }
    var confirmPasswordText by remember { mutableStateOf("") }
    var passwordDialogError by remember { mutableStateOf<String?>(null) }
    var passwordDialogSuccess by remember { mutableStateOf(false) }

    val currentSettings = userProfile.userSettings

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PolishBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 32.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PolishSurface)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("settings_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = PolishMaroon
                        )
                    }

                    Text(
                        text = AppStrings.tr(language, "settings_title"),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishMaroon
                    )
                }

                LanguageSwitchToggle(
                    currentLanguage = language,
                    onLanguageChange = onLanguageSelected
                )
            }

            HorizontalDivider(color = PolishCreamBorder)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                // SECTION 1: Account
                SettingsSectionHeader(
                    icon = Icons.Default.Person,
                    title = AppStrings.tr(language, "settings_account")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // User Avatar & Info
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape)
                                    .background(PolishCrimsonContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = userProfile.userName.take(1),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishCrimson
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = userProfile.userName,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = userProfile.userEmail,
                                    fontSize = 13.sp,
                                    color = PolishSlate700
                                )
                                Text(
                                    text = "${if (language == AppLanguage.TA) userProfile.levelTitleTa else userProfile.levelTitleEn} • Level ${userProfile.level}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TempleGold
                                )
                            }
                        }

                        HorizontalDivider(color = PolishCreamBorder.copy(alpha = 0.6f))

                        // Edit Name Row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    editNameText = userProfile.userName
                                    showEditNameDialog = true
                                }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null, tint = PolishSlate700, modifier = Modifier.size(20.dp))
                                Text(
                                    text = AppStrings.tr(language, "settings_account_edit_name"),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = PolishSlate900
                                )
                            }
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = PolishSlate400)
                        }

                        // Change Password Row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    oldPasswordText = ""
                                    newPasswordText = ""
                                    confirmPasswordText = ""
                                    passwordDialogError = null
                                    passwordDialogSuccess = false
                                    showChangePasswordDialog = true
                                }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Default.Lock, contentDescription = null, tint = PolishSlate700, modifier = Modifier.size(20.dp))
                                Text(
                                    text = AppStrings.tr(language, "settings_account_change_pwd"),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = PolishSlate900
                                )
                            }
                            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = PolishSlate400)
                        }
                    }
                }

                // SECTION 2: Language
                SettingsSectionHeader(
                    icon = Icons.Default.Language,
                    title = AppStrings.tr(language, "settings_language")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = AppStrings.tr(language, "settings_language_desc"),
                            fontSize = 12.sp,
                            color = PolishSlate700,
                            lineHeight = 16.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FilterChip(
                                selected = language == AppLanguage.TA,
                                onClick = { onLanguageSelected(AppLanguage.TA) },
                                label = { Text("தமிழ் (Tamil)", fontWeight = FontWeight.SemiBold) },
                                modifier = Modifier.weight(1f),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PolishCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )

                            FilterChip(
                                selected = language == AppLanguage.EN,
                                onClick = { onLanguageSelected(AppLanguage.EN) },
                                label = { Text("English", fontWeight = FontWeight.SemiBold) },
                                modifier = Modifier.weight(1f),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = PolishCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }

                // SECTION 3: Audio & Voice
                SettingsSectionHeader(
                    icon = Icons.Default.Headphones,
                    title = AppStrings.tr(language, "settings_audio")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Playback Speed
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = AppStrings.tr(language, "settings_audio_speed"),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = "${currentSettings.audioSpeed}x",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishCrimson
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(0.75f, 1.0f, 1.25f, 1.5f).forEach { speed ->
                                    val isSelected = currentSettings.audioSpeed == speed
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = {
                                            onUpdateSettings(currentSettings.copy(audioSpeed = speed))
                                        },
                                        label = { Text("${speed}x", fontSize = 12.sp) },
                                        modifier = Modifier.weight(1f),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = PolishCrimson,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }

                        HorizontalDivider(color = PolishCreamBorder.copy(alpha = 0.6f))

                        // Volume Control
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = AppStrings.tr(language, "settings_audio_volume"),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishSlate900
                                )
                                Text(
                                    text = "${(currentSettings.audioVolume * 100).toInt()}%",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishCrimson
                                )
                            }
                            Slider(
                                value = currentSettings.audioVolume,
                                onValueChange = { newVol ->
                                    onUpdateSettings(currentSettings.copy(audioVolume = newVol))
                                },
                                valueRange = 0.1f..1.0f,
                                colors = SliderDefaults.colors(
                                    thumbColor = PolishCrimson,
                                    activeTrackColor = PolishCrimson,
                                    inactiveTrackColor = PolishCreamBorder
                                )
                            )
                        }
                    }
                }

                // SECTION 4: Learning Goals
                SettingsSectionHeader(
                    icon = Icons.Default.School,
                    title = AppStrings.tr(language, "settings_learning")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = AppStrings.tr(language, "settings_daily_goal"),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(10, 20, 30, 50).forEach { goal ->
                                val isSelected = currentSettings.dailyGoalXP == goal
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        onUpdateSettings(currentSettings.copy(dailyGoalXP = goal))
                                    },
                                    label = { Text("$goal XP", fontSize = 12.sp, fontWeight = FontWeight.Bold) },
                                    modifier = Modifier.weight(1f),
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = TempleGold,
                                        selectedLabelColor = PolishMaroon
                                    )
                                )
                            }
                        }
                    }
                }

                // SECTION 5: Notifications
                SettingsSectionHeader(
                    icon = Icons.Default.Notifications,
                    title = AppStrings.tr(language, "settings_notifications")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        NotificationToggleRow(
                            title = AppStrings.tr(language, "settings_notif_daily"),
                            checked = currentSettings.notifDailyLearning,
                            onCheckedChange = { onUpdateSettings(currentSettings.copy(notifDailyLearning = it)) }
                        )

                        HorizontalDivider(color = PolishCreamBorder.copy(alpha = 0.6f))

                        NotificationToggleRow(
                            title = AppStrings.tr(language, "settings_notif_streak"),
                            checked = currentSettings.notifStreakReminder,
                            onCheckedChange = { onUpdateSettings(currentSettings.copy(notifStreakReminder = it)) }
                        )

                        HorizontalDivider(color = PolishCreamBorder.copy(alpha = 0.6f))

                        NotificationToggleRow(
                            title = AppStrings.tr(language, "settings_notif_literature"),
                            checked = currentSettings.notifNewLiterature,
                            onCheckedChange = { onUpdateSettings(currentSettings.copy(notifNewLiterature = it)) }
                        )
                    }
                }

                // SECTION 6: Privacy
                SettingsSectionHeader(
                    icon = Icons.Default.PrivacyTip,
                    title = AppStrings.tr(language, "settings_privacy")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("🛡️", fontSize = 24.sp)
                        Text(
                            text = AppStrings.tr(language, "settings_privacy_desc"),
                            fontSize = 13.sp,
                            color = PolishSlate700,
                            lineHeight = 18.sp
                        )
                    }
                }

                // SECTION 7: About
                SettingsSectionHeader(
                    icon = Icons.Default.Info,
                    title = AppStrings.tr(language, "settings_about")
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Tamizhosai (தமிழோசை)",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = PolishMaroon
                            )
                            Text(
                                text = "v1.2.5 • Aurex'26",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PalmLeafGreen
                            )
                        }
                        Text(
                            text = AppStrings.tr(language, "settings_about_desc"),
                            fontSize = 13.sp,
                            color = PolishSlate700,
                            lineHeight = 17.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Log Out Button
                Button(
                    onClick = { showLogoutDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("settings_logout_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PolishCrimson.copy(alpha = 0.12f),
                        contentColor = PolishCrimson
                    )
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = AppStrings.tr(language, "btn_logout"),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    // Edit Name Dialog
    if (showEditNameDialog) {
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            title = { Text(AppStrings.tr(language, "settings_account_edit_name"), fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    OutlinedTextField(
                        value = editNameText,
                        onValueChange = { editNameText = it },
                        label = { Text(AppStrings.tr(language, "field_name")) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (editNameText.isNotBlank()) {
                            onUpdateUserName(editNameText.trim())
                            showEditNameDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson)
                ) {
                    Text(AppStrings.tr(language, "btn_save"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) {
                    Text(AppStrings.tr(language, "btn_cancel"))
                }
            }
        )
    }

    // Change Password Dialog
    if (showChangePasswordDialog) {
        AlertDialog(
            onDismissRequest = { showChangePasswordDialog = false },
            title = { Text(AppStrings.tr(language, "settings_account_change_pwd"), fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (passwordDialogError != null) {
                        Text(passwordDialogError!!, color = PolishCrimson, fontSize = 12.sp)
                    }
                    if (passwordDialogSuccess) {
                        Text("Password updated successfully!", color = PalmLeafGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    OutlinedTextField(
                        value = oldPasswordText,
                        onValueChange = {
                            oldPasswordText = it
                            passwordDialogError = null
                        },
                        label = { Text("Current Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPasswordText,
                        onValueChange = {
                            newPasswordText = it
                            passwordDialogError = null
                        },
                        label = { Text("New Password (min 6 chars)") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = confirmPasswordText,
                        onValueChange = {
                            confirmPasswordText = it
                            passwordDialogError = null
                        },
                        label = { Text("Confirm New Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        when {
                            oldPasswordText.isBlank() -> passwordDialogError = "Enter current password"
                            newPasswordText.length < 6 -> passwordDialogError = "New password must be at least 6 chars"
                            newPasswordText != confirmPasswordText -> passwordDialogError = "Passwords do not match"
                            else -> {
                                val ok = onChangePassword(oldPasswordText, newPasswordText)
                                if (ok) {
                                    passwordDialogSuccess = true
                                    showChangePasswordDialog = false
                                } else {
                                    passwordDialogError = "Incorrect current password"
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson)
                ) {
                    Text(AppStrings.tr(language, "btn_update"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showChangePasswordDialog = false }) {
                    Text(AppStrings.tr(language, "btn_cancel"))
                }
            }
        )
    }

    // Log Out Confirmation Dialog
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = {
                Text(
                    text = AppStrings.tr(language, "logout_confirm_title"),
                    fontWeight = FontWeight.Bold,
                    color = PolishMaroon
                )
            },
            text = {
                Text(
                    text = AppStrings.tr(language, "logout_confirm_desc"),
                    fontSize = 13.sp,
                    color = PolishSlate700
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PolishCrimson)
                ) {
                    Text(AppStrings.tr(language, "btn_logout"), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text(AppStrings.tr(language, "btn_cancel"), color = PolishSlate700)
                }
            }
        )
    }
}

@Composable
private fun SettingsSectionHeader(
    icon: ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = PolishMaroon,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = PolishMaroon
        )
    }
}

@Composable
private fun NotificationToggleRow(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontSize = 14.sp,
            color = PolishSlate900,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = PolishCrimson,
                uncheckedThumbColor = PolishSlate400,
                uncheckedTrackColor = PolishCreamBorder
            )
        )
    }
}
