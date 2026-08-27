package com.example.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.data.localization.AppLanguage
import com.example.data.model.AuthResult
import com.example.data.model.UserAccount
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest

/**
 * Authentication and User Management Service for Tamizhosai.
 * Handles secure local credential storage with SHA-256 hashing, active session management,
 * and user profile registration/login/password reset.
 */
class AuthRepository(private val context: Context) {

    private val authPrefs: SharedPreferences =
        context.getSharedPreferences("tamizhosai_auth_prefs", Context.MODE_PRIVATE)

    private val _currentUser = MutableStateFlow<UserAccount?>(null)
    val currentUser: StateFlow<UserAccount?> = _currentUser.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    init {
        seedDefaultAccountsIfEmpty()
        loadPersistedSession()
    }

    private fun updateCurrentUser(user: UserAccount?) {
        _currentUser.value = user
        _isLoggedIn.value = user != null
    }

    private fun hashPassword(password: String): String {
        val salt = "tamizhosai_classical_salt_2026"
        val bytes = (password + salt).toByteArray()
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.fold("") { str, it -> str + "%02x".format(it) }
    }

    private fun seedDefaultAccountsIfEmpty() {
        val rawUsers = authPrefs.getString("registered_users", null)
        if (rawUsers.isNullOrBlank()) {
            val arunAccount = UserAccount(
                id = "user_arun_101",
                name = "அருண் (Arun)",
                email = "arun@tamizhosai.org",
                passwordHash = hashPassword("arun123"),
                preferredLanguage = "ta",
                createdAt = System.currentTimeMillis() - (7 * 86400000L) // 7 days ago
            )
            saveUserToStorage(arunAccount)
        }
    }

    private fun loadPersistedSession() {
        val activeUserId = authPrefs.getString("active_user_id", null)
        if (!activeUserId.isNullOrBlank()) {
            val users = getAllUsersFromStorage()
            val activeUser = users.find { it.id == activeUserId }
            if (activeUser != null) {
                updateCurrentUser(activeUser)
            } else {
                // Default to Arun if first launch
                val defaultUser = users.firstOrNull()
                if (defaultUser != null) {
                    updateCurrentUser(defaultUser)
                    authPrefs.edit().putString("active_user_id", defaultUser.id).apply()
                }
            }
        } else {
            // First time launch: sign in with Arun as default demo user or allow welcome screen
            val users = getAllUsersFromStorage()
            val arun = users.find { it.email.equals("arun@tamizhosai.org", ignoreCase = true) } ?: users.firstOrNull()
            if (arun != null) {
                updateCurrentUser(arun)
                authPrefs.edit().putString("active_user_id", arun.id).apply()
            }
        }
    }

    private fun getAllUsersFromStorage(): List<UserAccount> {
        val raw = authPrefs.getString("registered_users", "[]") ?: "[]"
        val list = mutableListOf<UserAccount>()
        try {
            val arr = JSONArray(raw)
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    UserAccount(
                        id = obj.getString("id"),
                        name = obj.getString("name"),
                        email = obj.getString("email"),
                        passwordHash = obj.getString("passwordHash"),
                        preferredLanguage = obj.optString("preferredLanguage", "ta"),
                        createdAt = obj.optLong("createdAt", System.currentTimeMillis())
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveUserToStorage(user: UserAccount) {
        val currentUsers = getAllUsersFromStorage().filter { it.id != user.id && !it.email.equals(user.email, ignoreCase = true) }.toMutableList()
        currentUsers.add(user)
        saveAllUsersToStorage(currentUsers)
    }

    private fun saveAllUsersToStorage(users: List<UserAccount>) {
        val arr = JSONArray()
        for (u in users) {
            val obj = JSONObject()
            obj.put("id", u.id)
            obj.put("name", u.name)
            obj.put("email", u.email)
            obj.put("passwordHash", u.passwordHash)
            obj.put("preferredLanguage", u.preferredLanguage)
            obj.put("createdAt", u.createdAt)
            arr.put(obj)
        }
        authPrefs.edit().putString("registered_users", arr.toString()).apply()
    }

    fun register(
        name: String,
        email: String,
        password: String,
        confirmPassword: String = password,
        preferredLanguage: String = "ta"
    ): AuthResult {
        val trimmedName = name.trim()
        val trimmedEmail = email.trim().lowercase()

        if (trimmedName.isBlank()) {
            return AuthResult.Error(
                messageKey = "val_enter_name",
                messageEn = "Please enter your name.",
                messageTa = "பெயரை உள்ளிடவும்."
            )
        }

        if (trimmedEmail.isBlank()) {
            return AuthResult.Error(
                messageKey = "val_enter_email",
                messageEn = "Please enter your email.",
                messageTa = "மின்னஞ்சலை உள்ளிடவும்."
            )
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            return AuthResult.Error(
                messageKey = "val_valid_email",
                messageEn = "Please enter a valid email address.",
                messageTa = "சரியான மின்னஞ்சலை உள்ளிடவும்."
            )
        }

        if (password.isBlank()) {
            return AuthResult.Error(
                messageKey = "val_enter_password",
                messageEn = "Please enter your password.",
                messageTa = "கடவுச்சொல்லை உள்ளிடவும்."
            )
        }

        if (password.length < 6) {
            return AuthResult.Error(
                messageKey = "val_short_password",
                messageEn = "Password must be at least 6 characters.",
                messageTa = "கடவுச்சொல் குறைந்தது 6 எழுத்துகள் இருக்க வேண்டும்."
            )
        }

        if (password != confirmPassword) {
            return AuthResult.Error(
                messageKey = "val_passwords_mismatch",
                messageEn = "Passwords do not match.",
                messageTa = "கடவுச்சொற்கள் பொருந்தவில்லை."
            )
        }

        val allUsers = getAllUsersFromStorage()
        if (allUsers.any { it.email.equals(trimmedEmail, ignoreCase = true) }) {
            return AuthResult.Error(
                messageKey = "val_account_exists",
                messageEn = "An account with this email already exists.",
                messageTa = "இந்த மின்னஞ்சலில் ஏற்கனவே கணக்கு உள்ளது."
            )
        }

        val newId = "user_" + System.currentTimeMillis() + "_" + (100..999).random()
        val newAccount = UserAccount(
            id = newId,
            name = trimmedName,
            email = trimmedEmail,
            passwordHash = hashPassword(password),
            preferredLanguage = preferredLanguage,
            createdAt = System.currentTimeMillis()
        )

        saveUserToStorage(newAccount)
        updateCurrentUser(newAccount)
        authPrefs.edit().putString("active_user_id", newAccount.id).apply()

        return AuthResult.Success(
            user = newAccount,
            messageEn = "Welcome to Tamizhosai! Your account has been created.",
            messageTa = "தமிழோசைக்கு நல்வரவு! உங்கள் கணக்கு வெற்றிகரமாக உருவாக்கப்பட்டது."
        )
    }

    fun login(email: String, password: String): AuthResult {
        val trimmedEmail = email.trim().lowercase()

        if (trimmedEmail.isBlank()) {
            return AuthResult.Error(
                messageKey = "val_enter_email",
                messageEn = "Please enter your email.",
                messageTa = "மின்னஞ்சலை உள்ளிடவும்."
            )
        }

        if (password.isBlank()) {
            return AuthResult.Error(
                messageKey = "val_enter_password",
                messageEn = "Please enter your password.",
                messageTa = "கடவுச்சொல்லை உள்ளிடவும்."
            )
        }

        val allUsers = getAllUsersFromStorage()
        val user = allUsers.find { it.email.equals(trimmedEmail, ignoreCase = true) }

        if (user == null || user.passwordHash != hashPassword(password)) {
            return AuthResult.Error(
                messageKey = "val_invalid_credentials",
                messageEn = "Email or password is incorrect.",
                messageTa = "மின்னஞ்சல் அல்லது கடவுச்சொல் தவறாக உள்ளது."
            )
        }

        updateCurrentUser(user)
        authPrefs.edit().putString("active_user_id", user.id).apply()

        return AuthResult.Success(
            user = user,
            messageEn = "Welcome back, ${user.name}!",
            messageTa = "வணக்கம், ${user.name}!"
        )
    }

    fun logout() {
        updateCurrentUser(null)
        authPrefs.edit().remove("active_user_id").apply()
    }

    fun requestPasswordReset(email: String): AuthResult {
        val trimmedEmail = email.trim().lowercase()
        if (trimmedEmail.isBlank()) {
            return AuthResult.Error(
                messageKey = "val_enter_email",
                messageEn = "Please enter your registered email.",
                messageTa = "பதிவுசெய்த மின்னஞ்சலை உள்ளிடவும்."
            )
        }

        val allUsers = getAllUsersFromStorage()
        val user = allUsers.find { it.email.equals(trimmedEmail, ignoreCase = true) }
        if (user == null) {
            return AuthResult.Error(
                messageKey = "val_account_not_found",
                messageEn = "No account found with this email.",
                messageTa = "இந்த மின்னஞ்சலில் கணக்கு எதுவும் இல்லை."
            )
        }

        return AuthResult.Success(
            user = user,
            messageEn = "Password reset instructions ready.",
            messageTa = "கடவுச்சொல்லை மீட்டமைக்கலாம்."
        )
    }

    fun resetPassword(email: String, newPassword: String, confirmPassword: String = newPassword): AuthResult {
        val trimmedEmail = email.trim().lowercase()
        if (newPassword.length < 6) {
            return AuthResult.Error(
                messageKey = "val_short_password",
                messageEn = "Password must be at least 6 characters.",
                messageTa = "கடவுச்சொல் குறைந்தது 6 எழுத்துகள் இருக்க வேண்டும்."
            )
        }

        if (newPassword != confirmPassword) {
            return AuthResult.Error(
                messageKey = "val_passwords_mismatch",
                messageEn = "Passwords do not match.",
                messageTa = "கடவுச்சொற்கள் பொருந்தவில்லை."
            )
        }

        val allUsers = getAllUsersFromStorage()
        val user = allUsers.find { it.email.equals(trimmedEmail, ignoreCase = true) }
        if (user == null) {
            return AuthResult.Error(
                messageKey = "val_account_not_found",
                messageEn = "No account found with this email.",
                messageTa = "இந்த மின்னஞ்சலில் கணக்கு எதுவும் இல்லை."
            )
        }

        val updatedUser = user.copy(passwordHash = hashPassword(newPassword))
        saveUserToStorage(updatedUser)

        if (_currentUser.value?.id == updatedUser.id) {
            updateCurrentUser(updatedUser)
        }

        return AuthResult.Success(
            user = updatedUser,
            messageEn = "Password has been reset successfully! You can now log in.",
            messageTa = "கடவுச்சொல் வெற்றிகரமாக மாற்றப்பட்டது! இப்போது உள்நுழையலாம்."
        )
    }

    fun updateProfile(user: UserAccount): Boolean {
        saveUserToStorage(user)
        updateCurrentUser(user)
        return true
    }

    fun updateProfile(name: String): Boolean = updateProfileName(name)

    fun updateProfileName(newName: String): Boolean {
        val user = _currentUser.value ?: return false
        val trimmed = newName.trim()
        if (trimmed.isBlank()) return false

        val updated = user.copy(name = trimmed)
        saveUserToStorage(updated)
        updateCurrentUser(updated)
        return true
    }

    fun updatePreferredLanguage(langCode: String): Boolean {
        val user = _currentUser.value ?: return false
        val updated = user.copy(preferredLanguage = langCode)
        saveUserToStorage(updated)
        updateCurrentUser(updated)
        return true
    }

    fun changePassword(oldPassword: String, newPassword: String, confirmPassword: String = newPassword): AuthResult {
        val user = _currentUser.value ?: return AuthResult.Error("not_logged_in", "User not logged in.", "பயனர் உள்நுழையவில்லை.")

        if (user.passwordHash != hashPassword(oldPassword)) {
            return AuthResult.Error(
                messageKey = "val_invalid_credentials",
                messageEn = "Current password is incorrect.",
                messageTa = "தற்போதைய கடவுச்சொல் தவறாக உள்ளது."
            )
        }

        if (newPassword.length < 6) {
            return AuthResult.Error(
                messageKey = "val_short_password",
                messageEn = "New password must be at least 6 characters.",
                messageTa = "புதிய கடவுச்சொல் குறைந்தது 6 எழுத்துகள் இருக்க வேண்டும்."
            )
        }

        if (newPassword != confirmPassword) {
            return AuthResult.Error(
                messageKey = "val_passwords_mismatch",
                messageEn = "Passwords do not match.",
                messageTa = "கடவுச்சொற்கள் பொருந்தவில்லை."
            )
        }

        val updated = user.copy(passwordHash = hashPassword(newPassword))
        saveUserToStorage(updated)
        updateCurrentUser(updated)

        return AuthResult.Success(
            user = updated,
            messageEn = "Password changed successfully!",
            messageTa = "கடவுச்சொல் வெற்றிகரமாக மாற்றப்பட்டது!"
        )
    }
}
