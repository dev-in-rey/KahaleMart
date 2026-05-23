package com.example.kahalemart.utils

/**
 * NavigationPresenterHelper - Centralized Presenter-side navigation logic
 * Location: app/src/main/java/com/example/kahalemart/utils/NavigationPresenterHelper.kt
 *
 * No Android framework dependencies.
 */
object NavigationPresenterHelper {

    /**
     * Handle a navigation request from the bottom nav.
     * If the destination is the current screen, does nothing.
     * Otherwise, delegates navigation to the View.
     *
     * @param view The NavigableView (Activity) to delegate to
     * @param destination The requested NavDestination
     * @param currentScreen The NavDestination representing the current screen
     */
    fun handleNavigation(
        view: NavigableView,
        destination: NavDestination,
        currentScreen: NavDestination
    ) {
        if (destination == currentScreen) return
        view.navigateTo(destination)
    }
}
