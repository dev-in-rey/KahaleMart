package com.example.kahalemart.screens.register

interface RegisterContract {
    
    interface View {
        fun showRegistrationSuccess()
        fun showRegistrationError(message: String)
    }
    
    interface Presenter {
        fun attemptRegister(name: String, password: String)
    }
}
