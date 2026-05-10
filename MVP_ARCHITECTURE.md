# KahaleMart MVP Architecture

## Complete MVP Pattern with Model Layer

Our KahaleMart app now follows a complete MVP (Model-View-Presenter) architecture with a dedicated Model class for each screen acting as an interactor between the Presenter and Data layer.

---

## Architecture Layers

```
┌─────────────────────────────────────────────────────────┐
│                    View (Activity)                       │
│  - UI Components (findViewById)                          │
│  - User Interactions                                     │
│  - Implements Contract.View                              │
└────────────────┬────────────────────────────────────────┘
                 │
                 ↓
┌─────────────────────────────────────────────────────────┐
│                   Presenter                              │
│  - Business Logic                                        │
│  - Validation                                            │
│  - Calls Model for data                                  │
│  - Implements Contract.Presenter                         │
└────────────────┬────────────────────────────────────────┘
                 │
                 ↓
┌─────────────────────────────────────────────────────────┐
│                     Model                                │
│  - Interactor between Presenter and Data Layer          │
│  - Calls Repositories                                    │
│  - Data transformation                                   │
└────────────────┬────────────────────────────────────────┘
                 │
                 ↓
┌─────────────────────────────────────────────────────────┐
│                 Data Layer                               │
│  - Repositories (Kotlin objects)                         │
│  - Data Models                                           │
│  - In-memory storage                                     │
└─────────────────────────────────────────────────────────┘
```

---

## File Structure

```
app/src/main/java/com/example/kahalemart/
├── data/
│   ├── models/
│   │   └── Product.kt
│   └── repository/
│       ├── UserRepository.kt (object)
│       └── ProductRepository.kt (object)
├── screens/
│   ├── login/
│   │   ├── LoginActivity.kt          (View)
│   │   ├── LoginContract.kt          (Interface)
│   │   ├── LoginPresenter.kt         (Presenter)
│   │   └── LoginModel.kt             (Model) ← NEW
│   ├── register/
│   │   ├── RegisterActivity.kt       (View)
│   │   ├── RegisterContract.kt       (Interface)
│   │   ├── RegisterPresenter.kt      (Presenter)
│   │   └── RegisterModel.kt          (Model) ← NEW
│   └── dashboard/
│       ├── DashboardActivity.kt      (View)
│       ├── DashboardContract.kt      (Interface)
│       ├── DashboardPresenter.kt     (Presenter)
│       └── DashboardModel.kt         (Model) ← NEW
├── utils/
│   └── KotlinExtensions.kt
└── app/
    └── KahaleMartApp.kt
```

---

## 1. Login Screen

### LoginModel.kt
```kotlin
package com.example.kahalemart.screens.login

import com.example.kahalemart.data.repository.UserRepository

class LoginModel {
    fun login(username: String, pass: String): Boolean {
        return UserRepository.login(username, pass)
    }
}
```

### LoginPresenter.kt
```kotlin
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
```

### LoginActivity.kt
```kotlin
class LoginActivity : AppCompatActivity(), LoginContract.View {
    
    var presenter: LoginPresenter? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        presenter = LoginPresenter(this)
        
        // UI setup and event handlers
    }
    
    override fun showLoginSuccess() {
        // Navigate to Dashboard
    }
    
    override fun showLoginError(message: String) {
        showToast(message)
    }
}
```

---

## 2. Register Screen

### RegisterModel.kt
```kotlin
package com.example.kahalemart.screens.register

import com.example.kahalemart.data.repository.UserRepository

class RegisterModel {
    fun register(username: String, pass: String): Boolean {
        return UserRepository.register(username, pass)
    }
}
```

### RegisterPresenter.kt
```kotlin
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
```

### RegisterActivity.kt
```kotlin
class RegisterActivity : AppCompatActivity(), RegisterContract.View {
    
    var presenter: RegisterPresenter? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        
        presenter = RegisterPresenter(this)
        
        // UI setup and event handlers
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

---

## 3. Dashboard Screen

### DashboardModel.kt
```kotlin
package com.example.kahalemart.screens.dashboard

import com.example.kahalemart.data.models.Product

class DashboardModel {
    // Simple data generation for the dashboard
    fun getProducts(): List<Product> {
        return listOf(
            Product("Fresh Strawberries", "$4.99"),
            Product("Organic Tomatoes", "$3.49"),
            Product("Fresh Milk", "$2.99")
        )
    }
}
```

### DashboardPresenter.kt
```kotlin
package com.example.kahalemart.screens.dashboard

class DashboardPresenter(val view: DashboardContract.View) : DashboardContract.Presenter {
    
    val model = DashboardModel()
    
    override fun loadProducts() {
        val products = model.getProducts()
        view.displayProducts(products)
    }
}
```

### DashboardActivity.kt
```kotlin
class DashboardActivity : AppCompatActivity(), DashboardContract.View {
    
    var presenter: DashboardPresenter? = null
    var linearlayoutProductContainer: LinearLayout? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        
        linearlayoutProductContainer = findViewById(R.id.linearlayoutProductContainer)
        presenter = DashboardPresenter(this)
        presenter?.loadProducts()
    }
    
    override fun displayProducts(products: List<Product>) {
        for (product in products) {
            val textView = TextView(this).apply {
                text = "${product.name} - ${product.price}"
                textSize = 18f
                setPadding(0, 16, 0, 16)
            }
            linearlayoutProductContainer?.addView(textView)
        }
    }
}
```

---

## Data Flow Example: Login Process

```
1. User enters username/password and clicks Login button
   ↓
2. LoginActivity captures click event
   ↓
3. LoginActivity calls: presenter?.attemptLogin(username, password)
   ↓
4. LoginPresenter validates input
   ↓
5. LoginPresenter calls: model.login(username, password)
   ↓
6. LoginModel calls: UserRepository.login(username, password)
   ↓
7. UserRepository checks credentials in mutableMapOf
   ↓
8. Result flows back: Repository → Model → Presenter
   ↓
9. LoginPresenter calls: view.showLoginSuccess() or view.showLoginError()
   ↓
10. LoginActivity updates UI (navigate or show toast)
```

---

## Benefits of This Architecture

### Separation of Concerns
- **View**: Only handles UI and user interactions
- **Presenter**: Contains business logic and validation
- **Model**: Acts as data interactor/gateway
- **Repository**: Manages data storage

### Testability
- Each layer can be tested independently
- Mock the Model in Presenter tests
- Mock the Repository in Model tests

### Maintainability
- Clear responsibilities for each class
- Easy to locate and fix bugs
- Simple to add new features

### Simplicity
- No complex frameworks or dependencies
- Direct method calls (no callbacks/coroutines)
- Easy to understand for beginners

---

## Key Principles

1. **View knows Presenter** - Activity holds reference to Presenter
2. **Presenter knows View** - Through Contract.View interface
3. **Presenter knows Model** - Direct instantiation
4. **Model knows Repository** - Direct calls to singleton objects
5. **No circular dependencies** - One-way data flow

---

## Naming Conventions Applied

- **Classes**: PascalCase (LoginModel, RegisterPresenter)
- **Functions**: camelCase (attemptLogin, getProducts)
- **Variables**: camelCase (model, presenter)
- **Files**: PascalCase.kt (LoginModel.kt)
- **Packages**: lowercase (screens.login, data.repository)

---

## Summary

The KahaleMart app now implements a complete MVP architecture with:
- ✅ 3 Model classes (LoginModel, RegisterModel, DashboardModel)
- ✅ 3 Presenter classes (updated to use Models)
- ✅ 3 View classes (Activities implementing Contracts)
- ✅ 2 Repository objects (UserRepository, ProductRepository)
- ✅ Clear separation between layers
- ✅ Simple, maintainable, and testable code
