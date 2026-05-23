package com.example.kahalemart.screens.settings

import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Settings Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/settings/SettingsPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Handles:
 * - Loading saved preferences and restoring switch states
 * - Dark mode toggle (persists + instructs View to apply theme)
 * - Notifications toggle (persists)
 * - Language placeholder
 * - Logout (clears session, navigates to login)
 *
 * No Android framework dependencies (Context, SharedPreferences, AppCompatDelegate).
 * All Android-specific operations are delegated to the View or abstracted via Repository.
 */
class SettingsPresenter(val view: SettingsContract.View) : SettingsContract.Presenter {

    val model = SettingsModel()

    /**
     * Load saved preferences from the repository and restore switch states.
     * Called from Activity's onCreate after views are initialized.
     *
     * This ensures the switches accurately reflect the persisted state
     * when the user opens the Settings screen.
     */
    override fun loadPreferences() {
        val darkModeEnabled = model.isDarkModeEnabled()
        val notificationsEnabled = model.isNotificationsEnabled()
        view.restoreSwitchStates(darkModeEnabled, notificationsEnabled)
    }

    /**
     * Handle notifications switch toggle.
     * Persists the preference via the Model/Repository.
     */
    override fun onNotificationsToggled(enabled: Boolean) {
        model.setNotifications(enabled)
        val status = if (enabled) "enabled" else "disabled"
        view.showMessage("Notifications $status")
    }

    /**
     * Handle dark mode switch toggle.
     *
     * Flow:
     * 1. Persist the new preference via Model → PreferencesRepository
     * 2. Instruct the View to apply the theme via AppCompatDelegate
     *    (the View handles the Android framework call)
     *
     * AppCompatDelegate.setDefaultNightMode() will recreate the Activity,
     * but since the preference is already saved, loadPreferences() will
     * restore the correct switch state when the Activity recreates.
     */
    override fun onDarkModeToggled(enabled: Boolean) {
        model.setDarkMode(enabled)
        view.applyDarkMode(enabled)
    }

    /**
     * Handle language row click.
     */
    override fun onLanguageClicked() {
        view.showMessage("Language selection coming soon")
    }

    /**
     * Handle logout button click.
     * Clears session data and navigates to Login with cleared backstack.
     */
    override fun onLogoutClicked() {
        model.logout()
        view.showMessage("Logged out successfully")
        view.navigateToLogin()
    }

    /**
     * Handle back button click.
     */
    override fun onBackClicked() {
        view.closeScreen()
    }

    /**
     * Handle bottom navigation selection.
     */
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.PROFILE
        )
    }
}
