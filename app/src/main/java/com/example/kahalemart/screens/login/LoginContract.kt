package com.example.kahalemart.screens.login

interface LoginContract {
    
    interface View {
        fun showLoginSuccess()
        fun showLoginError(message: String)
    }
    
    interface Presenter {
        fun attemptLogin(username: String, password: String)
    }
}
