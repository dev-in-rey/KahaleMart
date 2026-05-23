package com.example.kahalemart.data.repository

import android.content.Context
import android.content.SharedPreferences

/**
 * Preferences Repository - Abstracts SharedPreferences access
 * Location: app/src/main/java/com/example/kahalemart/data/repository/PreferencesRepository.kt
 *
 * Provides a clean interface for reading/writing user preferences.
 * The Context dependency is injected once during initialization (from Application class),
 * keeping Presenters free of Android framework dependencies.
 *
 * Must be initialized in KahaleMartApp.onCreate() before any Activity uses it.
 */
object PreferencesRepository {

    private const val PREFS_NAME = "kahalemart_prefs"
    private const val KEY_DARK_MODE = "dark_mode_enabled"
    private const val KEY_NOTIFICATIONS = "notifications_enabled"

    private var prefs: SharedPreferences? = null

    /**
     * Initialize with application context.
     * Must be called once in Application.onCreate().
     *
     * @param context Application context (not Activity context)
     */
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Get the saved dark mode preference.
     * Defaults to false (light mode) if never set.
     */
    fun isDarkModeEnabled(): Boolean {
        return prefs?.getBoolean(KEY_DARK_MODE, false) ?: false
    }

    /**
     * Save the dark mode preference.
     *
     * @param enabled true for dark mode, false for light mode
     */
    fun setDarkModeEnabled(enabled: Boolean) {
        prefs?.edit()?.putBoolean(KEY_DARK_MODE, enabled)?.apply()
    }

    /**
     * Get the saved notifications preference.
     * Defaults to true (notifications on) if never set.
     */
    fun isNotificationsEnabled(): Boolean {
        return prefs?.getBoolean(KEY_NOTIFICATIONS, true) ?: true
    }

    /**
     * Save the notifications preference.
     *
     * @param enabled true to enable notifications, false to disable
     */
    fun setNotificationsEnabled(enabled: Boolean) {
        prefs?.edit()?.putBoolean(KEY_NOTIFICATIONS, enabled)?.apply()
    }
}
