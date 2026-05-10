package com.example.kahalemart.screens.register

class RegisterPresenter(val view: RegisterContract.View) : RegisterContract.Presenter {
    
    val model = RegisterModel()
    
    override fun attemptRegister(name: String, password: String) {
        when {
            name.isEmpty() || password.isEmpty() -> {
                view.showRegistrationError("All fields are required")
            }
            password.length < 4 -> {
                view.showRegistrationError("Password must be at least 4 characters")
            }
            !model.register(name, password) -> {
                view.showRegistrationError("Username already exists")
            }
            else -> {
                view.showRegistrationSuccess()
            }
        }
    }
}
