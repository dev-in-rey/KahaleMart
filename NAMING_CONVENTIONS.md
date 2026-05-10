# KahaleMart - Naming Conventions Applied

## Naming Convention Rules

### 1. Classes: PascalCase
- `LoginActivity`
- `RegisterActivity`
- `DashboardActivity`
- `LoginPresenter`
- `RegisterPresenter`
- `DashboardPresenter`
- `LoginContract`
- `RegisterContract`
- `DashboardContract`
- `DataRepository`
- `Product`

### 2. Android Resources: snake_case
- `activity_login.xml`
- `activity_register.xml`
- `activity_dashboard.xml`

### 3. Functions and Variables: camelCase
- `attemptLogin`
- `attemptRegister`
- `loadProducts`
- `displayProducts`
- `showLoginSuccess`
- `showLoginError`
- `showRegistrationSuccess`
- `showRegistrationError`
- `getFreshProducts`
- `showToast`

### 4. Android Layout Element IDs

#### Button Elements: `buttonName`
- `android:id="@+id/buttonLogin"`
- `android:id="@+id/buttonRegister"`

#### EditText Elements: `edittextName`
- `android:id="@+id/edittextEmail"`
- `android:id="@+id/edittextPassword"`
- `android:id="@+id/edittextName"`
- `android:id="@+id/edittextSearch"`

#### TextView Elements: `textviewName`
- `android:id="@+id/textviewCreateAccount"`
- `android:id="@+id/textviewCategories"`
- `android:id="@+id/textviewCategoryList"`
- `android:id="@+id/textviewFreshProducts"`

#### LinearLayout Elements: `linearlayoutName`
- `android:id="@+id/linearlayoutProductContainer"`

---

## Updated File Structure

### activity_login.xml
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
        android:id="@+id/edittextEmail"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Email"
        android:inputType="textEmailAddress"
        android:layout_marginBottom="16dp"/>

    <EditText
        android:id="@+id/edittextPassword"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Password"
        android:inputType="textPassword"
        android:layout_marginBottom="24dp"/>

    <Button
        android:id="@+id/buttonLogin"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Login"
        android:backgroundTint="#2E7D32"/>

    <TextView
        android:id="@+id/textviewCreateAccount"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Don't have an account? Create Account"
        android:layout_marginTop="16dp"
        android:textColor="#2E7D32"/>

</LinearLayout>
```

### LoginActivity.kt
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
        
        val edittextEmail = findViewById<EditText>(R.id.edittextEmail)
        val edittextPassword = findViewById<EditText>(R.id.edittextPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        val textviewCreateAccount = findViewById<TextView>(R.id.textviewCreateAccount)
        
        buttonLogin.setOnClickListener {
            presenter.attemptLogin(
                edittextEmail.text.toString(),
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
```

### activity_register.xml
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
        android:id="@+id/edittextName"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Full Name"
        android:layout_marginBottom="16dp"/>

    <EditText
        android:id="@+id/edittextPassword"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Password"
        android:inputType="textPassword"
        android:layout_marginBottom="24dp"/>

    <Button
        android:id="@+id/buttonRegister"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Register"
        android:backgroundTint="#2E7D32"/>

</LinearLayout>
```

### RegisterActivity.kt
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
        
        val edittextName = findViewById<EditText>(R.id.edittextName)
        val edittextPassword = findViewById<EditText>(R.id.edittextPassword)
        val buttonRegister = findViewById<Button>(R.id.buttonRegister)
        
        buttonRegister.setOnClickListener {
            presenter.attemptRegister(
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
```

### activity_dashboard.xml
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
        android:id="@+id/edittextSearch"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Search groceries..."
        android:background="@android:drawable/editbox_background"
        android:layout_marginBottom="16dp"/>

    <TextView
        android:id="@+id/textviewCategories"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Categories"
        android:textSize="20sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:layout_marginBottom="8dp"/>

    <TextView
        android:id="@+id/textviewCategoryList"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Fruits | Vegetables | Meat | Dairy | Snacks"
        android:layout_marginBottom="24dp"/>

    <TextView
        android:id="@+id/textviewFreshProducts"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Fresh Products"
        android:textSize="20sp"
        android:textStyle="bold"
        android:textColor="#2E7D32"
        android:layout_marginBottom="8dp"/>

    <LinearLayout
        android:id="@+id/linearlayoutProductContainer"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical"/>

</LinearLayout>
```

### DashboardActivity.kt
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
    private lateinit var linearlayoutProductContainer: LinearLayout
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        
        linearlayoutProductContainer = findViewById(R.id.linearlayoutProductContainer)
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
            linearlayoutProductContainer.addView(textView)
        }
    }
}
```

---

## Summary of Changes

### XML Layout IDs Updated:
- `etEmail` → `edittextEmail`
- `etPassword` → `edittextPassword`
- `btnLogin` → `buttonLogin`
- `tvCreateAccount` → `textviewCreateAccount`
- `etRegName` → `edittextName`
- `etRegPassword` → `edittextPassword`
- `btnRegister` → `buttonRegister`
- `productContainer` → `linearlayoutProductContainer`
- Added IDs to dashboard TextViews: `edittextSearch`, `textviewCategories`, `textviewCategoryList`, `textviewFreshProducts`

### Variable Names Updated in Activities:
All `findViewById` calls now use proper camelCase variable names matching the element type:
- `edittextEmail`, `edittextPassword`, `edittextName`
- `buttonLogin`, `buttonRegister`
- `textviewCreateAccount`
- `linearlayoutProductContainer`

### All Files Follow Conventions:
✅ Classes: PascalCase
✅ Resources: snake_case
✅ Functions/Variables: camelCase
✅ Layout IDs: elementTypeNameFormat
