package com.example.kahalemart.screens.settings
import com.example.kahalemart.utils.NavDestination
interface SettingsContract {
    interface View {
        fun showMessage(message: String)
        fun navigateToLogin()
        fun closeScreen()
        fun navigateTo(destination: NavDestination)
        fun restoreSwitchStates(notificationsEnabled: Boolean)
    }
    interface Presenter {
        fun loadPreferences()
        fun onNotificationsToggled(enabled: Boolean)
        fun onLanguageClicked()
        fun onLogoutClicked()
        fun onBackClicked()
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
