package com.example.kahalemart.screens.login

import com.example.kahalemart.data.repository.SessionRepository

/**
 * Login Presenter - Business Logic Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/login/LoginPresenter.kt
 *
 * PRESENTER LAYER in MVP architecture.
 * Validates input, authenticates via Model, and sets the user session.
 */
class LoginPresenter(val view: LoginContract.View) : LoginContract.Presenter {

    val model = LoginModel()

    /**
     * Validate input and attempt login through Model.
     * On success, sets the user session in SessionRepository.
     *
     * @param email The email entered by the user
     * @param password The password entered by the user
     */
    override fun attemptLogin(email: String, password: String) {
        when {
            email.trim().isEmpty() -> {
                view.showLoginError("Email cannot be empty")
            }
            password.trim().isEmpty() -> {
                view.showLoginError("Password cannot be empty")
            }
            model.login(email.trim(), password) -> {
                // Set the user session on successful login
                SessionRepository.setLoggedInUser(email.trim())
                view.showLoginSuccess()
            }
            else -> {
                view.showLoginError("Invalid email or password")
            }
        }
    }
}
