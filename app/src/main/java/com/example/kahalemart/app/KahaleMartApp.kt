package com.example.kahalemart.app
import android.app.Application
import android.util.Log
import com.example.kahalemart.data.repository.PreferencesRepository
import com.example.kahalemart.data.repository.SessionRepository
class KahaleMartApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Log.e("KahaleMartApp", "KahaleMartApp:onCreate() is called")
        PreferencesRepository.init(this)
        SessionRepository.restoreSessionFromPreferences()
    }
}
