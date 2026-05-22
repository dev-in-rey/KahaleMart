package com.example.kahalemart.screens.login

class LoginPresenter(val view: LoginContract.View) : LoginContract.Presenter {

    val model = LoginModel()

    override fun attemptLogin(email: String, password: String) {
        when {
            email.trim().isEmpty() -> {
                view.showLoginError("Email cannot be empty")
            }
            password.trim().isEmpty() -> {
                view.showLoginError("Password cannot be empty")
            }
            model.login(email.trim(), password) -> {
                view.showLoginSuccess()
            }
            else -> {
                view.showLoginError("Invalid email or password")
            }
        }
    }
}
