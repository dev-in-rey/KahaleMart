package com.example.kahalemart.screens.profile
import com.example.kahalemart.utils.NavDestination
interface ProfileContract {
    interface View {
        fun showUserInfo(name: String, email: String, phone: String)
        fun showStats(ordersCount: String, favoritesCount: String, totalSpent: String)
        fun showMessage(message: String)
        fun navigateTo(destination: NavDestination)
        fun navigateToSettings()
    }
    interface Presenter {
        fun loadProfile()
        fun onEditProfileClicked()
        fun onSettingsClicked()
        fun onNavigationItemSelected(destination: NavDestination)
    }
}
