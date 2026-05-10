# KahaleMartApp Usage Guide

## Overview
`KahaleMartApp` is a custom Application class that holds simple global state for the KahaleMart app, including logged-in user information and shopping cart data.

---

## 1. KahaleMartApp.kt Code

Located at: `app/src/main/java/com/example/kahalemart/app/KahaleMartApp.kt`

```kotlin
package com.example.kahalemart.app

import android.app.Application
import android.util.Log
import com.example.kahalemart.data.models.Product

class KahaleMartApp : Application() {
    
    // Simple state variables
    private var loggedInUsername = ""
    private var shoppingCart = mutableListOf<Product>()
    
    override fun onCreate() {
        super.onCreate()
        Log.e("KahaleMartApp", "KahaleMartApp:onCreate() is called")
    }
    
    // User state methods
    fun getLoggedInUsername() = this.loggedInUsername
    
    fun setLoggedInUsername(username: String) {
        this.loggedInUsername = username
    }
    
    fun isUserLoggedIn() = this.loggedInUsername.isNotEmpty()
    
    fun logout() {
        this.loggedInUsername = ""
        this.shoppingCart.clear()
    }
    
    // Shopping cart methods
    fun getShoppingCart() = this.shoppingCart
    
    fun addToCart(product: Product) {
        this.shoppingCart.add(product)
        Log.e("KahaleMartApp", "Added to cart: ${product.name}")
    }
    
    fun removeFromCart(product: Product) {
        this.shoppingCart.remove(product)
        Log.e("KahaleMartApp", "Removed from cart: ${product.name}")
    }
    
    fun clearCart() {
        this.shoppingCart.clear()
        Log.e("KahaleMartApp", "Cart cleared")
    }
    
    fun getCartItemCount() = this.shoppingCart.size
    
    fun getCartTotal(): Double {
        var total = 0.0
        for (product in shoppingCart) {
            // Remove $ sign and convert to double
            val priceString = product.price.replace("$", "")
            total += priceString.toDoubleOrNull() ?: 0.0
        }
        return total
    }
}
```

---

## 2. AndroidManifest.xml Registration

Add the `android:name` attribute to the `<application>` tag:

```xml
<application
    android:name=".app.KahaleMartApp"
    android:allowBackup="true"
    android:dataExtractionRules="@xml/data_extraction_rules"
    android:fullBackupContent="@xml/backup_rules"
    android:icon="@mipmap/ic_launcher"
    android:label="@string/app_name"
    android:roundIcon="@mipmap/ic_launcher_round"
    android:supportsRtl="true"
    android:theme="@style/Theme.KahaleMart"
    tools:targetApi="31">
    
    <!-- Activities here -->
    
</application>
```

---

## 3. Usage Examples

### A. In LoginActivity - Save logged-in user

```kotlin
class LoginActivity : AppCompatActivity(), LoginContract.View {
    
    var presenter: LoginPresenter? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        presenter = LoginPresenter(this)
        
        val edittextUsername = findViewById<EditText>(R.id.edittextUsername)
        val edittextPassword = findViewById<EditText>(R.id.edittextPassword)
        val buttonLogin = findViewById<Button>(R.id.buttonLogin)
        
        buttonLogin.setOnClickListener {
            presenter?.attemptLogin(
                edittextUsername.text.toString(),
                edittextPassword.text.toString()
            )
        }
    }
    
    override fun showLoginSuccess() {
        // Save username to global app state
        val app = application as KahaleMartApp
        val edittextUsername = findViewById<EditText>(R.id.edittextUsername)
        app.setLoggedInUsername(edittextUsername.text.toString())
        
        startActivity(Intent(this, DashboardActivity::class.java))
        finish()
    }
    
    override fun showLoginError(message: String) {
        showToast(message)
    }
}
```

---

### B. In DashboardActivity - Add products to cart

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
        
        // Display logged-in user
        val app = application as KahaleMartApp
        showToast("Welcome, ${app.getLoggedInUsername()}!")
    }
    
    override fun displayProducts(products: List<Product>) {
        val app = application as KahaleMartApp
        
        for (product in products) {
            // Create a horizontal layout for each product
            val productLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(0, 16, 0, 16)
            }
            
            // Product name and price
            val textView = TextView(this).apply {
                text = "${product.name} - ${product.price}"
                textSize = 18f
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }
            
            // Add to cart button
            val buttonAddToCart = Button(this).apply {
                text = "Add to Cart"
                setOnClickListener {
                    app.addToCart(product)
                    showToast("${product.name} added to cart (${app.getCartItemCount()} items)")
                }
            }
            
            productLayout.addView(textView)
            productLayout.addView(buttonAddToCart)
            linearlayoutProductContainer?.addView(productLayout)
        }
        
        // Show cart summary
        showToast("Cart Total: $${String.format("%.2f", app.getCartTotal())}")
    }
}
```

---

### C. In DashboardPresenter - Access cart data

```kotlin
class DashboardPresenter(private val view: DashboardContract.View) : DashboardContract.Presenter {
    
    private val repository = DataRepository()
    
    override fun loadProducts() {
        val products = repository.getFreshProducts()
        view.displayProducts(products)
    }
    
    fun addProductToCart(product: Product, context: Context) {
        val app = context.applicationContext as KahaleMartApp
        app.addToCart(product)
    }
    
    fun getCartItemCount(context: Context): Int {
        val app = context.applicationContext as KahaleMartApp
        return app.getCartItemCount()
    }
    
    fun clearCart(context: Context) {
        val app = context.applicationContext as KahaleMartApp
        app.clearCart()
    }
}
```

---

### D. Logout functionality

```kotlin
// In any Activity
fun performLogout() {
    val app = application as KahaleMartApp
    app.logout()
    
    // Navigate back to login
    startActivity(Intent(this, LoginActivity::class.java))
    finish()
}
```

---

## 4. Available Methods

### User State Methods:
- `getLoggedInUsername()` - Returns the logged-in username
- `setLoggedInUsername(username: String)` - Sets the logged-in username
- `isUserLoggedIn()` - Returns true if a user is logged in
- `logout()` - Clears username and shopping cart

### Shopping Cart Methods:
- `getShoppingCart()` - Returns the list of products in cart
- `addToCart(product: Product)` - Adds a product to cart
- `removeFromCart(product: Product)` - Removes a product from cart
- `clearCart()` - Removes all items from cart
- `getCartItemCount()` - Returns the number of items in cart
- `getCartTotal()` - Returns the total price of all items in cart

---

## 5. Key Benefits

1. **Global State**: Access cart and user data from any Activity/Presenter
2. **Simple Pattern**: No complex dependency injection needed
3. **Lifecycle**: Lives for the entire app lifecycle
4. **Easy Access**: Just cast `application` or `applicationContext` to `KahaleMartApp`
5. **Logging**: Built-in logging for debugging cart operations

---

## 6. Important Notes

- The Application class is created once when the app starts
- State persists across Activities until the app process is killed
- For permanent storage, you would need to save to SharedPreferences or a database
- Always cast safely: `val app = application as? KahaleMartApp`
