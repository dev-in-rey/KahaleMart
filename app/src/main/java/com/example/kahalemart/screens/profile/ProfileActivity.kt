package com.example.kahalemart.screens.profile

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.screens.login.LoginActivity
import com.example.kahalemart.screens.orders.OrderActivity
import com.example.kahalemart.screens.settings.SettingsActivity
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Profile Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/profile/ProfileActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Implements NavigableView for centralized bottom navigation handling.
 */
class ProfileActivity : AppCompatActivity(), ProfileContract.View, NavigableView {

    var presenter: ProfilePresenter? = null

    // UI Components
    var textviewUserName: TextView? = null
    var textviewUserEmail: TextView? = null
    var textviewUserPhone: TextView? = null
    var textviewStatOrders: TextView? = null
    var textviewStatFavorites: TextView? = null
    var textviewStatSpent: TextView? = null
    var buttonEditProfile: TextView? = null
    var linearlayoutOrderHistory: LinearLayout? = null
    var linearlayoutSettings: LinearLayout? = null
    var linearlayoutLogout: LinearLayout? = null
    var bottomNavigation: BottomNavigationView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        presenter = ProfilePresenter(this)

        setupViews()
        setupListeners()
        setupBottomNavigation()

        presenter?.loadProfile()
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        textviewUserName = findViewById(R.id.textviewUserName)
        textviewUserEmail = findViewById(R.id.textviewUserEmail)
        textviewUserPhone = findViewById(R.id.textviewUserPhone)
        textviewStatOrders = findViewById(R.id.textviewStatOrders)
        textviewStatFavorites = findViewById(R.id.textviewStatFavorites)
        textviewStatSpent = findViewById(R.id.textviewStatSpent)
        buttonEditProfile = findViewById(R.id.buttonEditProfile)
        linearlayoutOrderHistory = findViewById(R.id.linearlayoutOrderHistory)
        linearlayoutSettings = findViewById(R.id.linearlayoutSettings)
        linearlayoutLogout = findViewById(R.id.linearlayoutLogout)
        bottomNavigation = findViewById(R.id.bottomNavigation)
    }

    fun setupListeners() {
        buttonEditProfile?.setOnClickListener {
            presenter?.onEditProfileClicked()
        }

        linearlayoutOrderHistory?.setOnClickListener {
            presenter?.onOrderHistoryClicked()
        }

        linearlayoutSettings?.setOnClickListener {
            presenter?.onSettingsClicked()
        }

        linearlayoutLogout?.setOnClickListener {
            presenter?.onLogoutClicked()
        }
    }

    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_profile) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    /**
     * Re-sync the active tab and reload profile data when this Activity
     * comes back to the foreground. Stats (orders count, spent) may have changed.
     */
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_profile)
        presenter?.loadProfile()
    }

    // -------------------------------------------------------------------------
    // NavigableView implementation (centralized navigation)
    // -------------------------------------------------------------------------

    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // -------------------------------------------------------------------------
    // ProfileContract.View implementation
    // -------------------------------------------------------------------------

    override fun showUserInfo(name: String, email: String, phone: String) {
        textviewUserName?.text = name
        textviewUserEmail?.text = email
        textviewUserPhone?.text = phone
    }

    override fun showStats(ordersCount: String, favoritesCount: String, totalSpent: String) {
        textviewStatOrders?.text = ordersCount
        textviewStatFavorites?.text = favoritesCount
        textviewStatSpent?.text = totalSpent
    }

    override fun showMessage(message: String) {
        showToast(message)
    }

    override fun navigateToOrderHistory() {
        startActivity(Intent(this, OrderActivity::class.java))
    }

    override fun navigateToSettings() {
        startActivity(Intent(this, SettingsActivity::class.java))
    }

    /**
     * Navigate to Login and clear the entire backstack.
     * Uses FLAG_ACTIVITY_NEW_TASK + FLAG_ACTIVITY_CLEAR_TASK so the user
     * cannot press back to return to any authenticated screen.
     */
    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
