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
class SettingsActivity : AppCompatActivity(), SettingsContract.View, NavigableView {
    var presenter: SettingsPresenter? = null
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
        presenter?.loadPreferences()
        setupListeners()
    }
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_profile)
    }
    fun setupViews() {
        linearlayoutBack = findViewById(R.id.linearlayoutBack)
        switchNotifications = findViewById(R.id.switchNotifications)
        switchDarkMode = findViewById(R.id.switchDarkMode)
        linearlayoutLanguage = findViewById(R.id.linearlayoutLanguage)
        buttonLogout = findViewById(R.id.buttonLogout)
        bottomNavigation = findViewById(R.id.bottomNavigation)
    }
    fun setupListeners() {
        linearlayoutBack?.setOnClickListener {
            presenter?.onBackClicked()
        }
        switchNotifications?.setOnCheckedChangeListener { _, isChecked ->
            presenter?.onNotificationsToggled(isChecked)
        }
        switchDarkMode?.setOnCheckedChangeListener { _, isChecked ->
            presenter?.onDarkModeToggled(isChecked)
        }
        linearlayoutLanguage?.setOnClickListener {
            presenter?.onLanguageClicked()
        }
        buttonLogout?.setOnClickListener {
            presenter?.onLogoutClicked()
        }
    }
    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_profile) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }
    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }
    override fun showMessage(message: String) {
        showToast(message)
    }
    override fun applyDarkMode(enabled: Boolean) {
        if (enabled) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
    override fun restoreSwitchStates(darkModeEnabled: Boolean, notificationsEnabled: Boolean) {
        switchDarkMode?.isChecked = darkModeEnabled
        switchNotifications?.isChecked = notificationsEnabled
    }
    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
    override fun closeScreen() {
        finish()
    }
}
