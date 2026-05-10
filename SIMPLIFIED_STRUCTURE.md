# KahaleMart - Ultra-Simplified Android App

## Architecture Overview
This is a bare-bones MVP (Model-View-Presenter) implementation with:
- **No ViewBinding/DataBinding** - Uses classic `findViewById`
- **No RecyclerView** - Dynamic TextView generation in LinearLayout
- **No Dependency Injection** - Direct object instantiation
- **No Coroutines/RxJava** - Simple synchronous functions
- **Pure LinearLayouts** - No ConstraintLayout or complex layouts

---

## Project Structure

```
app/src/main/java/com/example/kahalemart/
├── data/
│   ├── models/
│   │   └── Product.kt                    # Simple data class (name, price)
│   └── repository/
│       └── DataRepository.kt             # Hardcoded product list
├── screens/
│   ├── login/
│   │   ├── LoginActivity.kt              # Login UI with findViewById
│   │   ├── LoginContract.kt              # MVP interfaces
│   │   └── LoginPresenter.kt             # Login business logic
│   ├── register/
│   │   ├── RegisterActivity.kt           # Registration UI
│   │   ├── RegisterContract.kt           # MVP interfaces
│   │   └── RegisterPresenter.kt          # Registration logic
│   └── dashboard/
│       ├── DashboardActivity.kt          # Product list UI
│       ├── DashboardContract.kt          # MVP interfaces
│       └── DashboardPresenter.kt         # Dashboard logic
└── utils/
    └── KotlinExtensions.kt               # Toast helper function

app/src/main/res/layout/
├── activity_login.xml                    # LinearLayout with email/password
├── activity_register.xml                 # LinearLayout with name/email
└── activity_dashboard.xml                # LinearLayout with product container
```

---

## Complete Code Files

### 1. Data Layer

#### Product.kt
```kotlin
package com.example.kahalemart.data.models

data class Product(
    val name: String,
    val price: String
)
```

#### DataRepository.kt
```kotlin
package com.example.kahalemart.data.repository

import com.example.kahalemart.data.models.Product

class DataRepository {
    
    fun getFreshProducts(): List<Product> {
        return listOf(
            Product("Fresh Strawberries", "$4.99"),
            Product("Organic Tomatoes", "$3.49"),
            Product("Fresh Milk", "$2.99"),
            Product("Bananas", "$1.99"),
            Product("Carrots", "$1.49")
        )
    }
}
```

---

### 2. Utils

#### KotlinExtensions.kt
```kotlin
package com.example.kahalemart.utils

import android.content.Context
import android.widget.Toast

fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
```

---

### 3. Login Screen

#### LoginContract.kt
```kotlin
package com.example.kahalemart.screens.login

interface LoginContract {
    
    interface View {
        fun showLoginSuccess()
        fun showLoginError(message: String)
    }
    
    interface Presenter {
        fun attemptLogin(email: String, password: String)
    }
}
```

#### LoginPresenter.kt
```kotlin
package com.example.kahalemart.screens.login

class LoginPresenter(private val view: LoginContract.View) : LoginContract.Presenter {
    
    override fun attemptLogin(email: String, password: String) {
        when {
            email.isEmpty() || password.isEmpty() -> {
                view.showLoginError("Fields cannot be empty")
            }
            email == "test@test.com" && password == "1234" -> {
                view.showLoginSuccess()
            }
            else -> {
                view.showLoginError("Invalid credentials")
            }
        }
    }
}
```

#### LoginActivity.kt
```kotlin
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
    
    private lateinit var presenter: LoginPresenter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        presenter = LoginPresenter(this)
        
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvCreateAccount = findViewById<TextView>(R.id.tvCreateAccount)
        
        btnLogin.setOnClickListener {
            presenter.attemptLogin(
                etEmail.text.toString(),
                etPassword.text.toString()
            )
        }
        
        tvCreateAccount.setOnClickListener {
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
```

#### activity_login.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="24dp"
    android:gravity="center"
    android:background="#FFF9E6">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="KahaleMart"
        android:textSize="28sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:layout_marginBottom="32dp"/>

    <EditText
        android:id="@+id/etEmail"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Email"
        android:inputType="textEmailAddress"
        android:layout_marginBottom="16dp"/>

    <EditText
        android:id="@+id/etPassword"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Password"
        android:inputType="textPassword"
        android:layout_marginBottom="24dp"/>

    <Button
        android:id="@+id/btnLogin"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Login"
        android:backgroundTint="#2E7D32"/>

    <TextView
        android:id="@+id/tvCreateAccount"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Don't have an account? Create Account"
        android:layout_marginTop="16dp"
        android:textColor="#2E7D32"/>

</LinearLayout>
```

---

### 4. Register Screen

#### RegisterContract.kt
```kotlin
package com.example.kahalemart.screens.register

interface RegisterContract {
    
    interface View {
        fun showRegistrationSuccess()
        fun showRegistrationError(message: String)
    }
    
    interface Presenter {
        fun attemptRegister(name: String, email: String)
    }
}
```

#### RegisterPresenter.kt
```kotlin
package com.example.kahalemart.screens.register

class RegisterPresenter(private val view: RegisterContract.View) : RegisterContract.Presenter {
    
    override fun attemptRegister(name: String, email: String) {
        when {
            name.isEmpty() || email.isEmpty() -> {
                view.showRegistrationError("All fields are required")
            }
            !email.contains("@") -> {
                view.showRegistrationError("Invalid email format")
            }
            else -> {
                view.showRegistrationSuccess()
            }
        }
    }
}
```

#### RegisterActivity.kt
```kotlin
package com.example.kahalemart.screens.register

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.utils.showToast

class RegisterActivity : AppCompatActivity(), RegisterContract.View {
    
    private lateinit var presenter: RegisterPresenter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        
        presenter = RegisterPresenter(this)
        
        val etRegName = findViewById<EditText>(R.id.etRegName)
        val etRegEmail = findViewById<EditText>(R.id.etRegEmail)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        
        btnRegister.setOnClickListener {
            presenter.attemptRegister(
                etRegName.text.toString(),
                etRegEmail.text.toString()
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
```

#### activity_register.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="24dp"
    android:gravity="center"
    android:background="#FFF9E6">

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Create Your Account"
        android:textSize="24sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:gravity="center"
        android:layout_marginBottom="24dp"/>

    <EditText
        android:id="@+id/etRegName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Full Name"
        android:layout_marginBottom="16dp"/>

    <EditText
        android:id="@+id/etRegEmail"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Email"
        android:inputType="textEmailAddress"
        android:layout_marginBottom="24dp"/>

    <Button
        android:id="@+id/btnRegister"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Register"
        android:backgroundTint="#2E7D32"/>

</LinearLayout>
```

---

### 5. Dashboard Screen

#### DashboardContract.kt
```kotlin
package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product

interface DashboardContract {
    
    interface View {
        fun displayProducts(products: List<Product>)
    }
    
    interface Presenter {
        fun loadProducts()
    }
}
```

#### DashboardPresenter.kt
```kotlin
package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.repository.DataRepository

class DashboardPresenter(private val view: DashboardContract.View) : DashboardContract.Presenter {
    
    private val repository = DataRepository()
    
    override fun loadProducts() {
        val products = repository.getFreshProducts()
        view.displayProducts(products)
    }
}
```

#### DashboardActivity.kt
```kotlin
package com.example.kahalemart.screens.dashboard

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product

class DashboardActivity : AppCompatActivity(), DashboardContract.View {
    
    private lateinit var presenter: DashboardPresenter
    private lateinit var productContainer: LinearLayout
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        
        productContainer = findViewById(R.id.productContainer)
        presenter = DashboardPresenter(this)
        presenter.loadProducts()
    }
    
    override fun displayProducts(products: List<Product>) {
        for (product in products) {
            val textView = TextView(this).apply {
                text = "${product.name} - ${product.price}"
                textSize = 18f
                setPadding(0, 16, 0, 16)
            }
            productContainer.addView(textView)
        }
    }
}
```

#### activity_dashboard.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:padding="16dp"
    android:background="#FFFFFF">

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="KahaleMart Dashboard"
        android:textSize="24sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:layout_marginBottom="16dp"/>

    <EditText
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Search groceries..."
        android:background="@android:drawable/editbox_background"
        android:layout_marginBottom="16dp"/>

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Categories"
        android:textSize="20sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:layout_marginBottom="8dp"/>

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Fruits | Vegetables | Meat | Dairy | Snacks"
        android:layout_marginBottom="24dp"/>

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Fresh Products"
        android:textSize="20sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:layout_marginBottom="8dp"/>

    <LinearLayout
        android:id="@+id/productContainer"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"/>

</LinearLayout>
```

---

## Key Features

### Test Credentials
- **Email:** test@test.com
- **Password:** 1234

### MVP Pattern Benefits
- **Separation of Concerns:** UI logic separated from business logic
- **Testability:** Presenters can be unit tested independently
- **Simplicity:** No complex frameworks or dependencies

### What Was Removed
- ❌ ViewBinding/DataBinding
- ❌ RecyclerView and Adapters
- ❌ Dependency Injection (Dagger/Hilt)
- ❌ Coroutines/Flow/RxJava
- ❌ ConstraintLayout
- ❌ Complex repository interfaces
- ❌ Application class
- ❌ Navigation components

### What Remains
- ✅ Clean MVP architecture
- ✅ Simple findViewById
- ✅ Basic LinearLayouts
- ✅ Direct object instantiation
- ✅ Synchronous data access
- ✅ Dynamic view generation
