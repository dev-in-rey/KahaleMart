package com.example.kahalemart.data.repository

object UserRepository {
    private val users = mutableMapOf<String, String>()
    
    init {
        // Add default user for testing
        users["admin"] = "admin123"
    }
    
    fun register(username: String, password: String): Boolean {
        if (users.containsKey(username)) return false
        users[username] = password
        return true
    }
    
    fun login(username: String, password: String): Boolean {
        return users[username] == password
    }
}
