package com.example.kahalemart.screens.register

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.utils.showToast

class RegisterActivity : AppCompatActivity(), RegisterContract.View {
    
    var presenter: RegisterPresenter? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        
        presenter = RegisterPresenter(this)
        
        val edittextName = findViewById<EditText>(R.id.edittextName)
        val edittextPassword = findViewById<EditText>(R.id.edittextPassword)
        val buttonRegister = findViewById<Button>(R.id.buttonRegister)
        
        buttonRegister.setOnClickListener {
            presenter?.attemptRegister(
                edittextName.text.toString(),
                edittextPassword.text.toString()
            )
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
