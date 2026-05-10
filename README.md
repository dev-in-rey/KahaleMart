# KahaleMart - Grocery Shopping App

A simple Android grocery shopping application built with Kotlin following the MVP (Model-View-Presenter) architecture pattern.

## Architecture

### MVP Pattern
- **Model**: Data layer with repositories for authentication and products
- **View**: Activities that handle UI rendering and user interactions
- **Presenter**: Business logic layer that mediates between View and Model

### Vertical Slicing
Each feature is organized as a complete vertical slice containing:
- Contract (View & Presenter interfaces)
- Presenter implementation
- Activity/Fragment
- XML layouts

## Project Structure

```
com.example.kahalemart/
├── app/
│   └── KahaleMartApp.kt (Application class)
├── data/
│   ├── models/
│   │   ├── User.kt
│   │   ├── Category.kt
│   │   └── Product.kt
│   └── repository/
│       ├── AuthRepository.kt
│       └── ProductRepository.kt
├── screens/
│   ├── login/
│   │   ├── LoginContract.kt
│   │   ├── LoginPresenter.kt
│   │   └── LoginActivity.kt
│   ├── register/
│   │   ├── RegisterContract.kt
│   │   ├── RegisterPresenter.kt
│   │   └── RegisterActivity.kt
│   └── dashboard/
│       ├── DashboardContract.kt
│       ├── DashboardPresenter.kt
│       ├── DashboardActivity.kt
│       ├── CategoryAdapter.kt
│       └── ProductAdapter.kt
└── utils/
    └── KotlinExtensions.kt
```

## Features

### 1. Login Screen
- Email and password authentication
- Form validation
- Navigation to registration
- Demo credentials: `demo@kahalemart.com` / `demo123`

### 2. Register Screen
- User registration with full name, email, phone, and password
- Password confirmation
- Form validation
- Navigation to login

### 3. Dashboard Screen
- Search functionality
- Horizontal category list (Fruits, Vegetables, Meat, Dairy, Snacks)
- Weekend deals banner
- Product grid with add-to-cart functionality
- Bottom navigation bar

## Technologies Used
- Kotlin
- Android SDK
- ViewBinding
- RecyclerView
- ConstraintLayout
- Material Design Components

## Design Principles
- Clean MVP architecture
- No Android framework dependencies in Presenters
- Simple repository pattern for data access
- Extension functions for common UI operations
- Vertical feature slicing for maintainability

## Building the Project
1. Open the project in Android Studio
2. Sync Gradle files
3. Run the app on an emulator or physical device

## Color Scheme
- Primary: Green (#4CAF50)
- Background: Light Yellow (#FFF9E6)
- Accent: Orange (#FF9800)
- Text: Dark Gray (#333333)
