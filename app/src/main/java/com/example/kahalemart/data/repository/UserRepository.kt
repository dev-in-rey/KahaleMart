package com.example.kahalemart.data.repository

/**
 * User Repository - Data Layer (Singleton)
 * Location: app/src/main/java/com/example/kahalemart/data/repository/UserRepository.kt
 *
 * Simple in-memory user store using Kotlin object (singleton pattern).
 * Provides authentication and registration functionality.
 *
 * Default credentials for testing:
 * - Email: admin@kahalemart.com
 * - Password: admin123
 */
object UserRepository {

    // In-memory user storage (email -> password)
    val users = mutableMapOf<String, String>()

    init {
        // Add default user for testing
        users["admin@kahalemart.com"] = "admin123"
    }

    /**
     * Register a new user
     *
     * @param email The user's email
     * @param password The user's password
     * @return true if registration successful, false if email already exists
     */
    fun register(email: String, password: String): Boolean {
        if (users.containsKey(email)) return false
        users[email] = password
        return true
    }

    /**
     * Authenticate a user
     *
     * @param email The user's email
     * @param password The user's password
     * @return true if credentials match, false otherwise
     */
    fun login(email: String, password: String): Boolean {
        return users[email] == password
    }
}
