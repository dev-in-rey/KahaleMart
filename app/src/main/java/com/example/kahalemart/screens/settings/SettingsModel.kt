package com.example.kahalemart.screens.settings
import com.example.kahalemart.data.repository.CartRepository
import com.example.kahalemart.data.repository.PreferencesRepository
import com.example.kahalemart.data.repository.SessionRepository
class SettingsModel {
    fun isDarkModeEnabled(): Boolean = PreferencesRepository.isDarkModeEnabled()
    fun setDarkMode(enabled: Boolean) {
        PreferencesRepository.setDarkModeEnabled(enabled)
    }
    fun isNotificationsEnabled(): Boolean = PreferencesRepository.isNotificationsEnabled()
    fun setNotifications(enabled: Boolean) {
        PreferencesRepository.setNotificationsEnabled(enabled)
    }
    fun logout() {
        SessionRepository.clearSession()
        CartRepository.clearCart()
    }
}
