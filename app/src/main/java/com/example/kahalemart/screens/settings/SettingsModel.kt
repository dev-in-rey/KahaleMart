package com.example.kahalemart.screens.settings

import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.data.repository.PreferencesRepository
import com.example.kahalemart.data.repository.SessionRepository

/**
 * Settings Model - Data Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/settings/SettingsModel.kt
 *
 * MODEL LAYER in MVP architecture.
 * Interacts with PreferencesRepository for persistent preference storage
 * and SessionRepository/CartRepository for logout operations.
 *
 * The Presenter never touches SharedPreferences directly — all access
 * is abstracted through this Model and the PreferencesRepository.
 */
class SettingsModel {

    /**
     * Get the saved dark mode preference.
     */
    fun isDarkModeEnabled(): Boolean = PreferencesRepository.isDarkModeEnabled()

    /**
     * Save the dark mode preference persistently.
     */
    fun setDarkMode(enabled: Boolean) {
        PreferencesRepository.setDarkModeEnabled(enabled)
    }

    /**
     * Get the saved notifications preference.
     */
    fun isNotificationsEnabled(): Boolean = PreferencesRepository.isNotificationsEnabled()

    /**
     * Save the notifications preference persistently.
     */
    fun setNotifications(enabled: Boolean) {
        PreferencesRepository.setNotificationsEnabled(enabled)
    }

    /**
     * Perform logout: clear session and cart data.
     */
    fun logout() {
        SessionRepository.clearSession()
        CartRepository.clearCart()
    }
}
