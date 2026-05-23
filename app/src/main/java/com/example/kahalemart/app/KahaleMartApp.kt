package com.example.kahalemart.app

import android.app.Application
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import com.example.kahalemart.data.repository.PreferencesRepository

/**
 * KahaleMart Application Class
 * Location: app/src/main/java/com/example/kahalemart/app/KahaleMartApp.kt
 *
 * Initializes app-wide components on startup:
 * - PreferencesRepository (SharedPreferences access)
 * - Dark Mode theme (reads saved preference and applies before any Activity renders)
 *
 * The theme is applied in onCreate() which runs before any Activity's onCreate(),
 * ensuring the correct theme is active from the very first frame.
 */
class KahaleMartApp : Application() {

    override fun onCreate() {
        super.onCreate()
        Log.e("KahaleMartApp", "KahaleMartApp:onCreate() is called")

        // Initialize PreferencesRepository with application context
        PreferencesRepository.init(this)

        // Apply saved dark mode preference immediately on app start
        // This runs before any Activity renders, preventing theme flicker
        applyThemeFromPreferences()
    }

    /**
     * Read the saved dark mode preference and apply the corresponding theme.
     * Called once on app startup.
     */
    fun applyThemeFromPreferences() {
        val isDarkMode = PreferencesRepository.isDarkModeEnabled()
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}
