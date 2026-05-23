package com.example.kahalemart.screens.settings
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper
class SettingsPresenter(val view: SettingsContract.View) : SettingsContract.Presenter {
    val model = SettingsModel()
    override fun loadPreferences() {
        val darkModeEnabled = model.isDarkModeEnabled()
        val notificationsEnabled = model.isNotificationsEnabled()
        view.restoreSwitchStates(darkModeEnabled, notificationsEnabled)
    }
    override fun onNotificationsToggled(enabled: Boolean) {
        model.setNotifications(enabled)
        val status = if (enabled) "enabled" else "disabled"
        view.showMessage("Notifications $status")
    }
    override fun onDarkModeToggled(enabled: Boolean) {
        model.setDarkMode(enabled)
        view.applyDarkMode(enabled)
    }
    override fun onLanguageClicked() {
        view.showMessage("Language selection coming soon")
    }
    override fun onLogoutClicked() {
        model.logout()
        view.showMessage("Logged out successfully")
        view.navigateToLogin()
    }
    override fun onBackClicked() {
        view.closeScreen()
    }
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.PROFILE
        )
    }
}
