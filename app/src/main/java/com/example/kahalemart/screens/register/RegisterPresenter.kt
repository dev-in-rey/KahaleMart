package com.example.kahalemart.screens.register
class RegisterPresenter(val view: RegisterContract.View) : RegisterContract.Presenter {
    val model = RegisterModel()
    override fun attemptRegister(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ) {
        if (fullName.trim().isEmpty()) {
            view.showRegistrationError("Full name cannot be empty")
            return
        }
        if (email.trim().isEmpty()) {
            view.showRegistrationError("Email cannot be empty")
            return
        }
        if (!email.trim().contains("@")) {
            view.showRegistrationError("Please enter a valid email address")
            return
        }
        if (phone.trim().isEmpty()) {
            view.showRegistrationError("Phone number cannot be empty")
            return
        }
        if (password.isEmpty()) {
            view.showRegistrationError("Password cannot be empty")
            return
        }
        if (password.length < 4) {
            view.showRegistrationError("Password must be at least 4 characters")
            return
        }
        if (confirmPassword.isEmpty()) {
            view.showRegistrationError("Please confirm your password")
            return
        }
        if (password != confirmPassword) {
            view.showRegistrationError("Passwords do not match")
            return
        }
        if (!model.register(
                email = email.trim(),
                password = password,
                fullName = fullName.trim(),
                phone = phone.trim()
            )
        ) {
            view.showRegistrationError("Email already exists")
            return
        }
        view.showRegistrationSuccess()
    }
}
