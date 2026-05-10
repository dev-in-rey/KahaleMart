# KahaleMart Login Credentials

## Default Test Account

A default account is pre-registered for immediate testing:

**Username:** `admin`  
**Password:** `admin123`

---

## How to Login

1. Launch the KahaleMart app
2. On the Login screen, enter:
   - **Username:** `admin`
   - **Password:** `admin123`
3. Click "Login"
4. You will be redirected to the Dashboard screen showing fresh products

---

## Registration

You can also create additional accounts:
1. Click "Don't have an account? Create Account" on the Login screen
2. Enter your Full Name (username) and Password (minimum 4 characters)
3. Click "Register"
4. You'll be returned to the Login screen
5. Login with your new credentials

---

## Features

### UserRepository (In-Memory Storage)
- Pre-loaded with default user: `admin/admin123`
- Stores registered users in a `mutableMapOf<String, String>`
- `register(username, password)` - Returns `false` if username already exists
- `login(username, password)` - Returns `true` if credentials match

### Registration Validation
- ✅ All fields required
- ✅ Password must be at least 4 characters
- ✅ Username must be unique
- ✅ Real-time error messages

### Login Validation
- ✅ All fields required
- ✅ Credentials must match registered users
- ✅ Real-time error messages

---

## Important Notes

⚠️ **In-Memory Storage**: User data is stored in memory using a Kotlin `object`. When the app is closed or the process is killed, all newly registered users are lost (but the default `admin` user will be available again on restart).

For persistent storage, you would need to implement SharedPreferences or a database (Room).

---

## Screen Flow

```
LoginActivity (Entry Point)
    ↓ (Login with admin/admin123)
DashboardActivity (Shows product list)

LoginActivity
    ↓ (Click "Create Account")
RegisterActivity
    ↓ (Register new username/password)
Back to LoginActivity
    ↓ (Login with new credentials)
DashboardActivity
```
