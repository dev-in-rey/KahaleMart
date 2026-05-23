package com.example.kahalemart.screens.profile
import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.screens.settings.SettingsActivity
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView
class ProfileActivity : AppCompatActivity(), ProfileContract.View, NavigableView {
    var presenter: ProfilePresenter? = null
    var textviewUserName: TextView? = null
    var textviewUserEmail: TextView? = null
    var textviewUserPhone: TextView? = null
    var textviewStatOrders: TextView? = null
    var textviewStatFavorites: TextView? = null
    var textviewStatSpent: TextView? = null
    var buttonEditProfile: TextView? = null
    var linearlayoutSettings: LinearLayout? = null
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
    fun setupViews() {
        textviewUserName = findViewById(R.id.textviewUserName)
        textviewUserEmail = findViewById(R.id.textviewUserEmail)
        textviewUserPhone = findViewById(R.id.textviewUserPhone)
        textviewStatOrders = findViewById(R.id.textviewStatOrders)
        textviewStatFavorites = findViewById(R.id.textviewStatFavorites)
        textviewStatSpent = findViewById(R.id.textviewStatSpent)
        buttonEditProfile = findViewById(R.id.buttonEditProfile)
        linearlayoutSettings = findViewById(R.id.linearlayoutSettings)
        bottomNavigation = findViewById(R.id.bottomNavigation)
    }
    fun setupListeners() {
        buttonEditProfile?.setOnClickListener {
            presenter?.onEditProfileClicked()
        }
        linearlayoutSettings?.setOnClickListener {
            presenter?.onSettingsClicked()
        }
    }
    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_profile) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_profile)
        presenter?.loadProfile()
    }
    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }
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
    override fun navigateToSettings() {
        startActivity(Intent(this, SettingsActivity::class.java))
    }
}
