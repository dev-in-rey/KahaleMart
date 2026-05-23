package com.example.kahalemart.utils

/**
 * NavigableView - Common navigation interface for all top-level screens
 * Location: app/src/main/java/com/example/kahalemart/utils/NavigableView.kt
 *
 * Any Activity that participates in bottom navigation should implement this.
 */
interface NavigableView {
    fun navigateTo(destination: NavDestination)
    fun showMessage(message: String)
}

/**
 * Enum representing all top-level navigation destinations.
 * Used by Presenters to communicate navigation intent without
 * referencing Android framework classes (no R.id, no Intent).
 */
enum class NavDestination {
    HOME,
    SELLER,
    CART,
    ORDERS,
    PROFILE
}
