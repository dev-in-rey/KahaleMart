package com.example.kahalemart.screens.settings

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat
import com.example.kahalemart.R
import com.example.kahalemart.screens.login.LoginActivity
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Settings Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/settings/SettingsActivity.kt
 *
 * VIEW LAYER in MVP architecture.
 * Implements NavigableView for centralized bottom navigation.
 *
 * Dark Mode handling:
 * - On toggle, the Presenter saves the preference and calls applyDarkMode()
 * - applyDarkMode() calls AppCompatDelegate.setDefaultNightMode()
 * - This recreates the Activity, but loadPreferences() restores the switch state
 * - The switch listeners are attached AFTER restoring state to prevent re-triggering
 */
class SettingsActivity : AppCompatActivity(), SettingsContract.View, NavigableView {

    var presenter: SettingsPresenter? = null

    // UI Components
    var linearlayoutBack: LinearLayout? = null
    var switchNotifications: SwitchCompat? = null
    var switchDarkMode: SwitchCompat? = null
    var linearlayoutLanguage: LinearLayout? = null
    var buttonLogout: TextView? = null
    var bottomNavigation: BottomNavigationView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        presenter = SettingsPresenter(this)

        setupViews()
        setupBottomNavigation()

        // Load saved preferences and restore switch states BEFORE attaching listeners
        // This prevents the listeners from firing during state restoration
        presenter?.loadPreferences()

        // Attach listeners AFTER state is restored
        setupListeners()
    }

    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_profile)
    }

    // -------------------------------------------------------------------------
    // Setup helpers
    // -------------------------------------------------------------------------

    fun setupViews() {
        linearlayoutBack = findViewById(R.id.linearlayoutBack)
        switchNotifications = findViewById(R.id.switchNotifications)
        switchDarkMode = findViewById(R.id.switchDarkMode)
        linearlayoutLanguage = findViewById(R.id.linearlayoutLanguage)
        buttonLogout = findViewById(R.id.buttonLogout)
        bottomNavigation = findViewById(R.id.bottomNavigation)
    }

    fun setupListeners() {
        // Back button
        linearlayoutBack?.setOnClickListener {
            presenter?.onBackClicked()
        }

        // Notifications switch
        switchNotifications?.setOnCheckedChangeListener { _, isChecked ->
            presenter?.onNotificationsToggled(isChecked)
        }

        // Dark Mode switch
        switchDarkMode?.setOnCheckedChangeListener { _, isChecked ->
            presenter?.onDarkModeToggled(isChecked)
        }

        // Language row
        linearlayoutLanguage?.setOnClickListener {
            presenter?.onLanguageClicked()
        }

        // Logout button
        buttonLogout?.setOnClickListener {
            presenter?.onLogoutClicked()
        }
    }

    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_profile) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    // -------------------------------------------------------------------------
    // NavigableView implementation
    // -------------------------------------------------------------------------

    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // -------------------------------------------------------------------------
    // SettingsContract.View implementation
    // -------------------------------------------------------------------------

    override fun showMessage(message: String) {
        showToast(message)
    }

    /**
     * Apply dark mode theme using AppCompatDelegate.
     * This will recreate the Activity, but the saved preference ensures
     * the correct state is restored on recreation.
     *
     * @param enabled true for dark mode, false for light mode
     */
    override fun applyDarkMode(enabled: Boolean) {
        if (enabled) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }

    /**
     * Restore switch states from saved preferences WITHOUT triggering listeners.
     * Called before listeners are attached, so no side effects occur.
     *
     * @param darkModeEnabled Saved dark mode state
     * @param notificationsEnabled Saved notifications state
     */
    override fun restoreSwitchStates(darkModeEnabled: Boolean, notificationsEnabled: Boolean) {
        switchDarkMode?.isChecked = darkModeEnabled
        switchNotifications?.isChecked = notificationsEnabled
    }

    /**
     * Navigate to Login and clear the entire backstack.
     */
    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    /**
     * Close this Activity (back button behavior).
     */
    override fun closeScreen() {
        finish()
    }
}
