package com.example.kahalemart.screens.profile

import com.example.kahalemart.utils.NavDestination

/**
 * Contract Interface for Profile Screen
 * Location: app/src/main/java/com/example/kahalemart/screens/profile/ProfileContract.kt
 *
 * Navigation via bottom nav is handled by NavigableView (navigateTo).
 * Profile-specific navigation (order history, settings, logout) has dedicated methods.
 */
interface ProfileContract {

    interface View {
        fun showUserInfo(name: String, email: String, phone: String)
        fun showStats(ordersCount: String, favoritesCount: String, totalSpent: String)
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
        fun navigateToOrderHistory()
        fun navigateToSettings()
        fun navigateToLogin()
    }

    interface Presenter {
        fun loadProfile()
        fun onEditProfileClicked()
        fun onOrderHistoryClicked()
        fun onSettingsClicked()
        fun onLogoutClicked()
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
