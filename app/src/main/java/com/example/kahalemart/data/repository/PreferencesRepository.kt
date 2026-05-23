package com.example.kahalemart.data.repository
import android.content.Context
import android.content.SharedPreferences
object PreferencesRepository {
    private const val PREFS_NAME = "kahalemart_prefs"
    private const val KEY_DARK_MODE = "dark_mode_enabled"
    private const val KEY_NOTIFICATIONS = "notifications_enabled"
    private const val KEY_USER_EMAIL = "user_email"
    private const val KEY_USER_FULL_NAME = "user_full_name"
    private const val KEY_USER_PHONE = "user_phone"
    private var prefs: SharedPreferences? = null
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    fun isDarkModeEnabled(): Boolean = prefs?.getBoolean(KEY_DARK_MODE, false) ?: false
    fun setDarkModeEnabled(enabled: Boolean) {
        prefs?.edit()?.putBoolean(KEY_DARK_MODE, enabled)?.apply()
    }
    fun isNotificationsEnabled(): Boolean = prefs?.getBoolean(KEY_NOTIFICATIONS, true) ?: true
    fun setNotificationsEnabled(enabled: Boolean) {
        prefs?.edit()?.putBoolean(KEY_NOTIFICATIONS, enabled)?.apply()
    }
    fun saveUserSession(email: String, fullName: String, phone: String) {
        prefs?.edit()
            ?.putString(KEY_USER_EMAIL, email)
            ?.putString(KEY_USER_FULL_NAME, fullName)
            ?.putString(KEY_USER_PHONE, phone)
            ?.apply()
    }
    fun getSavedEmail(): String = prefs?.getString(KEY_USER_EMAIL, "") ?: ""
    fun getSavedFullName(): String = prefs?.getString(KEY_USER_FULL_NAME, "") ?: ""
    fun getSavedPhone(): String = prefs?.getString(KEY_USER_PHONE, "") ?: ""
    fun clearUserSession() {
        prefs?.edit()
            ?.remove(KEY_USER_EMAIL)
            ?.remove(KEY_USER_FULL_NAME)
            ?.remove(KEY_USER_PHONE)
            ?.apply()
    }
    fun hasUserSession(): Boolean = getSavedEmail().isNotEmpty()
}
