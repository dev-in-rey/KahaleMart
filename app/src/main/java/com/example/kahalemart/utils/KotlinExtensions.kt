package com.example.kahalemart.utils

import android.content.Context
import android.widget.Toast

/**
 * Kotlin Extension Functions for Common UI Operations
 * Location: app/src/main/java/com/example/kahalemart/utils/KotlinExtensions.kt
 * 
 * These extension functions provide reusable helper methods throughout the app.
 * They follow the DRY (Don't Repeat Yourself) principle.
 */

/**
 * Show a short Toast message
 * REUSABLE EXTENSION: Can be called from any Context (Activity, Service, etc.)
 * 
 * Usage: showToast("Hello World")
 * 
 * @param message The message to display
 */
fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

/**
 * Show a long Toast message
 * REUSABLE EXTENSION: For messages that need more time to read
 * 
 * Usage: showLongToast("This is a longer message")
 * 
 * @param message The message to display
 */
fun Context.showLongToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}

/**
 * Show a Toast message with custom duration
 * REUSABLE EXTENSION: For complete control over Toast duration
 * 
 * Usage: showToastWithDuration("Custom message", Toast.LENGTH_LONG)
 * 
 * @param message The message to display
 * @param duration Toast.LENGTH_SHORT or Toast.LENGTH_LONG
 */
fun Context.showToastWithDuration(message: String, duration: Int) {
    Toast.makeText(this, message, duration).show()
}
