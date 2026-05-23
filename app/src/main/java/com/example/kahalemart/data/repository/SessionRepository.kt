package com.example.kahalemart.data.repository

/**
 * Session Repository - Singleton session manager
 * Location: app/src/main/java/com/example/kahalemart/data/repository/SessionRepository.kt
 *
 * Manages the current user session globally.
 * Stores the logged-in user's details for use across the app.
 */
object SessionRepository {

    // Current logged-in user details
    var currentUserName: String = "John Doe"
    var currentUserEmail: String = "john.doe@email.com"
    var currentUserPhone: String = "+1 (555) 123-4567"

    /**
     * Set the logged-in user session after successful login.
     *
     * @param email The user's email used to log in
     */
    fun setLoggedInUser(email: String) {
        currentUserEmail = email
        // Derive a display name from the email (before the @)
        currentUserName = email.substringBefore("@")
            .replace(".", " ")
            .split(" ")
            .joinToString(" ") { it.replaceFirstChar { c -> c.uppercase() } }
    }

    /**
     * Clear the session on logout.
     */
    fun clearSession() {
        currentUserName = ""
        currentUserEmail = ""
        currentUserPhone = ""
    }

    /**
     * Check if a user is currently logged in.
     */
    fun isLoggedIn(): Boolean = currentUserEmail.isNotEmpty()
}
