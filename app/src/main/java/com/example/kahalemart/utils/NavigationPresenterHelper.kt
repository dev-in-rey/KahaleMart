package com.example.kahalemart.utils
object NavigationPresenterHelper {
    fun handleNavigation(
        view: NavigableView,
        destination: NavDestination,
        currentScreen: NavDestination
    ) {
        if (destination == currentScreen) return
        view.navigateTo(destination)
    }
}
