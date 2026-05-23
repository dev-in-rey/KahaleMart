package com.example.kahalemart.data.repository
object UserRepository {
    data class UserProfile(
        val email: String,
        val password: String,
        val fullName: String,
        val phone: String
    )
    private val users = mutableMapOf<String, UserProfile>()
    init {
        users["admin@kahalemart.com"] = UserProfile(
            email = "admin@kahalemart.com",
            password = "admin123",
            fullName = "Admin User",
            phone = "+63 912 345 6789"
        )
    }
    fun register(
        email: String,
        password: String,
        fullName: String,
        phone: String
    ): Boolean {
        if (users.containsKey(email)) return false
        users[email] = UserProfile(
            email = email,
            password = password,
            fullName = fullName,
            phone = phone
        )
        return true
    }
    fun login(email: String, password: String): Boolean {
        return users[email]?.password == password
    }
    fun getProfile(email: String): UserProfile? {
        return users[email]
    }
}
