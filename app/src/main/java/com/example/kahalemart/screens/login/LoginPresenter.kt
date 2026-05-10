package com.example.kahalemart.screens.login

class LoginPresenter(val view: LoginContract.View) : LoginContract.Presenter {
    
    val model = LoginModel()
    
    override fun attemptLogin(username: String, password: String) {
        when {
            username.isEmpty() || password.isEmpty() -> {
                view.showLoginError("Fields cannot be empty")
            }
            model.login(username, password) -> {
                view.showLoginSuccess()
            }
            else -> {
                view.showLoginError("Invalid credentials")
            }
        }
    }
}
