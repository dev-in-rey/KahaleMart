package com.example.kahalemart.screens.profile
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.NavigationPresenterHelper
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
    override fun onSettingsClicked() {
        view.navigateToSettings()
    }
    override fun onNavigationItemSelected(destination: NavDestination) {
        NavigationPresenterHelper.handleNavigation(
            view = view as NavigableView,
            destination = destination,
            currentScreen = NavDestination.PROFILE
        )
    }
}
