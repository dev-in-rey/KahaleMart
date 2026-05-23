package com.example.kahalemart.app
import android.app.Application
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import com.example.kahalemart.data.repository.PreferencesRepository
import com.example.kahalemart.data.repository.SessionRepository
class KahaleMartApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Log.e("KahaleMartApp", "KahaleMartApp:onCreate() is called")
        PreferencesRepository.init(this)
        SessionRepository.restoreSessionFromPreferences()
        applyThemeFromPreferences()
    }
    fun applyThemeFromPreferences() {
        val isDarkMode = PreferencesRepository.isDarkModeEnabled()
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}
