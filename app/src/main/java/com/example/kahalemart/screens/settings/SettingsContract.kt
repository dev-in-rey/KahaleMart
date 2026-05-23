package com.example.kahalemart.screens.settings

import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Settings Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/settings/SettingsContract.kt
 */
interface SettingsContract {

    interface View {
        // Show a toast message
        fun showMessage(message: String)

        // Navigate to Login and clear backstack (logout)
        fun navigateToLogin()

        // Close this Activity (back button)
        fun closeScreen()

        // Navigate via bottom nav
        fun navigateTo(destination: NavDestination)

        // Apply dark mode theme using AppCompatDelegate
        fun applyDarkMode(enabled: Boolean)

        // Restore the switch states from saved preferences (without triggering listeners)
        fun restoreSwitchStates(darkModeEnabled: Boolean, notificationsEnabled: Boolean)
    }

    interface Presenter {
        // Load saved preferences and restore switch states
        fun loadPreferences()

        // Handle notifications switch toggle
        fun onNotificationsToggled(enabled: Boolean)

        // Handle dark mode switch toggle
        fun onDarkModeToggled(enabled: Boolean)

        // Handle language row click
        fun onLanguageClicked()

        // Handle logout button click
        fun onLogoutClicked()

        // Handle back button click
        fun onBackClicked()

        // Handle bottom navigation item selection
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
