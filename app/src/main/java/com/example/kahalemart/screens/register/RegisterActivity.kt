package com.example.kahalemart.screens.register

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.screens.login.LoginActivity
import com.example.kahalemart.utils.showToast

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    var presenter: RegisterPresenter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        presenter = RegisterPresenter(this)

        val edittextFullName = findViewById<EditText>(R.id.edittextFullName)
        val edittextEmail = findViewById<EditText>(R.id.edittextEmail)
        val edittextPhone = findViewById<EditText>(R.id.edittextPhone)
        val edittextPassword = findViewById<EditText>(R.id.edittextPassword)
        val edittextConfirmPassword = findViewById<EditText>(R.id.edittextConfirmPassword)
        val buttonRegister = findViewById<Button>(R.id.buttonRegister)
        val textviewLogin = findViewById<TextView>(R.id.textviewLogin)

       buttonRegister.setOnClickListener {
            presenter?.attemptRegister(
                edittextFullName.text.toString(),
                edittextEmail.text.toString(),
                edittextPhone.text.toString(),
                edittextPassword.text.toString(),
                edittextConfirmPassword.text.toString()
            )
        }

        textviewLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    override fun showRegistrationSuccess() {
        showToast("Registration successful!")
        finish()
    }

    override fun showRegistrationError(message: String) {
        showToast(message)
    }
}
