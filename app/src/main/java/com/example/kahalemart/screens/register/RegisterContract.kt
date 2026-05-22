package com.example.kahalemart.screens.register

interface RegisterContract {

    interface View {
        fun showRegistrationSuccess()

        fun showRegistrationError(message: String)
    }

    interface Presenter {
        fun attemptRegister(
            fullName: String,
            email: String,
            phone: String,
            password: String,
            confirmPassword: String
        )
    }
}
