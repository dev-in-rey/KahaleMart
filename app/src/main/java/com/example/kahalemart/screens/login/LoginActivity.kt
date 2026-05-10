package com.example.kahalemart.screens.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.screens.dashboard.DashboardActivity
import com.example.kahalemart.screens.register.RegisterActivity
import com.example.kahalemart.utils.showToast

class LoginActivity : AppCompatActivity(), LoginContract.View {
    
    var presenter: LoginPresenter? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        presenter = LoginPresenter(this)
        
        val edittextUsername = findViewById<EditText>(R.id.edittextUsername)
        val edittextPassword = findViewById<EditText>(R.id.edittextPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val textviewCreateAccount = findViewById<TextView>(R.id.textviewCreateAccount)
        
        buttonLogin.setOnClickListener {
            presenter?.attemptLogin(
                edittextUsername.text.toString(),
                edittextPassword.text.toString()
            )
        }
        
        textviewCreateAccount.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
    
    override fun showLoginSuccess() {
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }
    
    override fun showLoginError(message: String) {
        showToast(message)
    }
}
