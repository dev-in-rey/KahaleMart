package com.example.kahalemart.data.repository
object SessionRepository {
    var currentUserName: String = ""
    var currentUserEmail: String = ""
    var currentUserPhone: String = ""
    fun setLoggedInUser(email: String) {
        val profile = UserRepository.getProfile(email)
        currentUserEmail = email
        currentUserName = profile?.fullName?.takeIf { it.isNotEmpty() }
            ?: deriveNameFromEmail(email)
        currentUserPhone = profile?.phone ?: ""
        PreferencesRepository.saveUserSession(
            email = currentUserEmail,
            fullName = currentUserName,
            phone = currentUserPhone
        )
    }
    fun restoreSessionFromPreferences() {
        if (PreferencesRepository.hasUserSession()) {
            currentUserEmail = PreferencesRepository.getSavedEmail()
            currentUserName = PreferencesRepository.getSavedFullName()
            currentUserPhone = PreferencesRepository.getSavedPhone()
        }
    }
    fun clearSession() {
        currentUserName = ""
        currentUserEmail = ""
        currentUserPhone = ""
        PreferencesRepository.clearUserSession()
    }
    fun isLoggedIn(): Boolean = currentUserEmail.isNotEmpty()
    private fun deriveNameFromEmail(email: String): String {
        return email.substringBefore("@")
            .replace(".", " ")
            .split(" ")
            .joinToString(" ") { it.replaceFirstChar { c -> c.uppercase() } }
    }
}
