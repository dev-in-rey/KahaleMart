package com.example.kahalemart.data.repository

object UserRepository {

    val users = mutableMapOf<String, String>()

    init {
        users["admin@kahalemart.com"] = "admin123"
    }

    fun register(email: String, password: String): Boolean {
        if (users.containsKey(email)) return false
        users[email] = password
        return true
    }

    fun login(email: String, password: String): Boolean {
        return users[email] == password
    }
}
