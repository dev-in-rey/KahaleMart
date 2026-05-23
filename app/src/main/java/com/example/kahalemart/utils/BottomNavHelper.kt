package com.example.kahalemart.utils

import android.app.Activity
import android.content.Intent
import com.example.kahalemart.R
import com.example.kahalemart.screens.cart.CartActivity
import com.example.kahalemart.screens.dashboard.DashboardActivity
import com.example.kahalemart.screens.orders.OrderActivity
import com.example.kahalemart.screens.profile.ProfileActivity
import com.example.kahalemart.screens.seller.SellerActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationBarView

/**
 * BottomNavHelper - Centralized bottom navigation manager
 * Location: app/src/main/java/com/example/kahalemart/utils/BottomNavHelper.kt
 */
object BottomNavHelper {

    fun setupWithSync(
        bottomNav: BottomNavigationView?,
        currentTabId: Int,
        onTabSelected: (NavDestination) -> Unit
    ) {
        if (bottomNav == null) return

        val listener = NavigationBarView.OnItemSelectedListener { item ->
            if (item.itemId != currentTabId) {
                val destination = mapItemIdToDestination(item.itemId)
                if (destination != null) {
                    onTabSelected(destination)
                }
            }
            true
        }

        bottomNav.tag = listener
        bottomNav.setOnItemSelectedListener(listener)
        syncActiveTab(bottomNav, currentTabId)
    }

    fun syncActiveTab(bottomNav: BottomNavigationView?, currentTabId: Int) {
        if (bottomNav == null) return

        val listener = bottomNav.tag as? NavigationBarView.OnItemSelectedListener
        bottomNav.setOnItemSelectedListener(null)
        bottomNav.selectedItemId = currentTabId
        if (listener != null) {
            bottomNav.setOnItemSelectedListener(listener)
        }
    }

    fun navigateTo(activity: Activity, destination: NavDestination) {
        val targetClass = when (destination) {
            NavDestination.HOME -> DashboardActivity::class.java
            NavDestination.SELLER -> SellerActivity::class.java
            NavDestination.CART -> CartActivity::class.java
            NavDestination.ORDERS -> OrderActivity::class.java
            NavDestination.PROFILE -> ProfileActivity::class.java
        }

        val intent = Intent(activity, targetClass)
        intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        activity.startActivity(intent)
        activity.overridePendingTransition(0, 0)
    }

    fun mapItemIdToDestination(itemId: Int): NavDestination? {
        return when (itemId) {
            R.id.nav_home -> NavDestination.HOME
            R.id.nav_seller -> NavDestination.SELLER
            R.id.nav_cart -> NavDestination.CART
            R.id.nav_orders -> NavDestination.ORDERS
            R.id.nav_profile -> NavDestination.PROFILE
            else -> null
        }
    }
}
