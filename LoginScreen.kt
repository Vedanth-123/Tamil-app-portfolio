package com.example.ui.screens.auth

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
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
import com.example.ui.theme.PolishSlate400
import com.example.ui.theme.PolishSlate500
import com.example.ui.theme.PolishSlate700
import com.example.ui.theme.PolishSlate900
import com.example.ui.theme.TempleGold

@Composable
fun LoginScreen(
    language: AppLanguage,
    errorMessage: String?,
    successMessage: String?,
    onLanguageSelected: (AppLanguage) -> Unit,
    onNavigateBack: () -> Unit,
    onNavigateToSignup: () -> Unit,
    onNavigateToForgotPassword: () -> Unit,
    onLoginSubmit: (String, String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var localError by remember { mutableStateOf<String?>(null) }

    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()

    val displayError = errorMessage ?: localError

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(PolishSand.copy(alpha = 0.5f), PolishBackground)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Nav Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onNavigateBack,
                    modifier = Modifier.testTag("login_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = PolishMaroon
                    )
                }

                LanguageSwitchToggle(
                    currentLanguage = language,
                    onLanguageChange = onLanguageSelected
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            TamizhosaiLogo(
                variant = TamizhosaiLogoVariant.BANNER_CENTERED,
                language = language,
                modifier = Modifier.padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = AppStrings.tr(language, "btn_login"),
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PolishMaroon,
                modifier = Modifier.testTag("login_heading")
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = if (language == AppLanguage.TA) "உங்கள் கணக்கில் உள்நுழைந்து கற்றலைத் தொடருங்கள்" else "Log in to continue your literature learning journey",
                fontSize = 13.sp,
                color = PolishSlate700,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Success Message Banner
            if (successMessage != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = PalmLeafGreen.copy(alpha = 0.12f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PalmLeafGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("✅", fontSize = 16.sp)
                        Text(
                            text = successMessage,
                            fontSize = 13.sp,
                            color = PalmLeafGreen,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Error Message Banner
            if (displayError != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = PolishCrimson.copy(alpha = 0.12f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, PolishCrimson)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("⚠️", fontSize = 16.sp)
                        Text(
                            text = displayError,
                            fontSize = 13.sp,
                            color = PolishCrimson,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Input Fields Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PolishCreamCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Email Field
                    Column {
                        Text(
                            text = AppStrings.tr(language, "field_email"),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = email,
                            onValueChange = {
                                email = it
                                localError = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("login_email_input"),
                            placeholder = { Text("arun@tamizhosai.org", color = PolishSlate400) },
                            singleLine = true,
                            leadingIcon = {
                                Icon(Icons.Default.Email, contentDescription = null, tint = PolishSlate500)
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email,
                                imeAction = ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = { focusManager.moveFocus(FocusDirection.Down) }
                            ),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PolishCrimson,
                                unfocusedBorderColor = PolishCreamBorder,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    // Password Field
                    Column {
                        Text(
                            text = AppStrings.tr(language, "field_password"),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishSlate900
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = {
                                password = it
                                localError = null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("login_password_input"),
                            placeholder = { Text("••••••••", color = PolishSlate400) },
                            singleLine = true,
                            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            leadingIcon = {
                                Icon(Icons.Default.Lock, contentDescription = null, tint = PolishSlate500)
                            },
                            trailingIcon = {
                                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                                    Icon(
                                        imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                        contentDescription = if (isPasswordVisible) "Hide password" else "Show password",
                                        tint = PolishSlate500
                                    )
                                }
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    focusManager.clearFocus()
                                    if (email.isBlank()) {
                                        localError = AppStrings.tr(language, "val_enter_email")
                                    } else if (password.isBlank()) {
                                        localError = AppStrings.tr(language, "val_enter_password")
                                    } else {
                                        onLoginSubmit(email, password)
                                    }
                                }
                            ),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PolishCrimson,
                                unfocusedBorderColor = PolishCreamBorder,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    // Forgot Password link
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = AppStrings.tr(language, "forgot_password"),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishCrimson,
                            modifier = Modifier
                                .clickable { onNavigateToForgotPassword() }
                                .testTag("login_forgot_password_link")
                        )
                    }

                    // Submit Login Button
                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            if (email.isBlank()) {
                                localError = AppStrings.tr(language, "val_enter_email")
                            } else if (password.isBlank()) {
                                localError = AppStrings.tr(language, "val_enter_password")
                            } else {
                                onLoginSubmit(email, password)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("login_submit_button"),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PolishCrimson,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = AppStrings.tr(language, "btn_login"),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Demo Account Quick Fill Helper
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        email = "arun@tamizhosai.org"
                        password = "arun"
                        localError = null
                    },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = PolishSand.copy(alpha = 0.5f)),
                border = androidx.compose.foundation.BorderStroke(1.dp, PolishCreamBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = PolishMaroon,
                        modifier = Modifier.size(18.dp)
                    )
                    Column {
                        Text(
                            text = if (language == AppLanguage.TA) "விரைவு மாதிரி கணக்கு (Quick Demo Account)" else "Quick Demo Account",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishMaroon
                        )
                        Text(
                            text = "arun@tamizhosai.org / arun (Click to autofill)",
                            fontSize = 11.sp,
                            color = PolishSlate700
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Navigate to Sign Up
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = AppStrings.tr(language, "dont_have_account"),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PolishMaroon,
                    modifier = Modifier
                        .clickable { onNavigateToSignup() }
                        .testTag("login_signup_link")
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
