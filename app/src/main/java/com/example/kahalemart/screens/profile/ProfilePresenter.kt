package com.example.kahalemart.screens.profile

import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper

/**
 * Profile Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/profile/ProfilePresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Uses NavigationPresenterHelper for centralized navigation logic.
 * No Android framework dependencies.
 */
class ProfilePresenter(val view: ProfileContract.View) : ProfileContract.Presenter {

    val model = ProfileModel()

    override fun loadProfile() {
        val name = model.getUserName()
        val email = model.getUserEmail()
        val phone = model.getUserPhone()
        view.showUserInfo(name, email, phone)

        val ordersCount = model.getOrdersCount().toString()
        val favoritesCount = model.getFavoritesCount().toString()
        val totalSpent = "₱" + String.format("%.0f", model.getTotalSpent())
        view.showStats(ordersCount, favoritesCount, totalSpent)
    }

    override fun onEditProfileClicked() {
        view.showMessage("Edit Profile coming soon")
    }

    override fun onOrderHistoryClicked() {
        view.navigateToOrderHistory()
    }

    override fun onSettingsClicked() {
        view.navigateToSettings()
    }

    /**
     * Logout: clear session + cart, then navigate to Login with cleared backstack.
     */
    override fun onLogoutClicked() {
        model.logout()
        view.showMessage("Logged out successfully")
        view.navigateToLogin()
    }

    /**
     * Handle bottom navigation selection.
     * Delegates to NavigationPresenterHelper for DRY logic.
     */
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.PROFILE
        )
    }
}
