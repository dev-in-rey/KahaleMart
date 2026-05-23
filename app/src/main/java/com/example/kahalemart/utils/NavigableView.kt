package com.example.kahalemart.utils
interface NavigableView {
    fun navigateTo(destination: NavDestination)
    fun showMessage(message: String)
}
enum class NavDestination {
    HOME,
    SELLER,
    CART,
    ORDERS,
    PROFILE
}
