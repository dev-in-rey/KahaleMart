package com.example.kahalemart.screens.dashboard

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.showToast

/**
 * Dashboard Activity - View Layer with Dialog, Click, and Long-Click functionality
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/DashboardActivity.kt
 * 
 * This class is part of the VIEW layer in MVP architecture.
 * 
 * VIEW LAYER RESPONSIBILITIES:
 * - Display UI elements (ListView, Buttons, Dialogs)
 * - Capture user interactions (clicks, long clicks)
 * - Forward user actions to Presenter
 * - Update UI based on Presenter's instructions
 * - Show dialogs when instructed by Presenter
 * 
 * NO BUSINESS LOGIC HERE!
 * All business logic is handled by the Presenter.
 */
class DashboardActivity : AppCompatActivity(), 
    DashboardContract.View,
    ProductListAdapter.OnProductItemClickListener {
    
    // Presenter instance - handles business logic
    var presenter: DashboardPresenter? = null
    
    // UI Components
    var listviewProducts: ListView? = null
    var buttonAddProduct: Button? = null
    var productAdapter: ProductListAdapter? = null
    
    /**
     * Called when the Activity is created
     * VIEW LAYER: Initialize UI components and Presenter
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        
        // Initialize views
        listviewProducts = findViewById(R.id.listviewProducts)
        buttonAddProduct = findViewById(R.id.buttonAddProduct)
        
        // Initialize Presenter (passing this Activity as the View)
        presenter = DashboardPresenter(this)
        
        // Set up Add Product button click listener
        buttonAddProduct?.setOnClickListener {
            // Forward click event to Presenter
            presenter?.onAddProductClicked()
        }
        
        // Load products from Presenter
        presenter?.loadProducts()
    }
    
    /**
     * VIEW LAYER METHOD
     * Display products in the ListView (initial load)
     * Called by Presenter when data is ready
     * 
     * @param products List of products to display
     */
    override fun displayProducts(products: List<Product>) {
        // Create adapter with products and set click listener
        productAdapter = ProductListAdapter(this, products, this)
        
        // Set adapter to ListView
        listviewProducts?.adapter = productAdapter
    }
    
    /**
     * VIEW LAYER METHOD
     * Update the ListView with new data (after add/remove)
     * Called by Presenter when the list changes
     * 
     * @param products Updated list of products
     */
    override fun updateProductList(products: List<Product>) {
        // Update adapter with new data
        productAdapter?.updateProducts(products)
    }
    
    /**
     * VIEW LAYER METHOD
     * Show a toast message when a product is clicked (normal click)
     * Uses REUSABLE EXTENSION from KotlinExtensions.kt
     * Called by Presenter
     * 
     * @param productName The message to display
     */
    override fun showProductClickMessage(productName: String) {
        // Using reusable Toast extension function
        showToast(productName)
    }
    
    /**
     * VIEW LAYER METHOD
     * Show a toast message when a product is long-clicked
     * Uses REUSABLE EXTENSION from KotlinExtensions.kt
     * Called by Presenter
     * 
     * @param productName The message to display
     */
    override fun showProductLongClickMessage(productName: String) {
        // Using reusable Toast extension function
        showToast(productName)
    }
    
    /**
     * VIEW LAYER METHOD
     * Show a toast message when a product is added
     * Uses REUSABLE EXTENSION from KotlinExtensions.kt
     * Called by Presenter
     * 
     * @param productName The message to display
     */
    override fun showProductAddedMessage(productName: String) {
        // Using reusable Toast extension function
        showToast(productName)
    }
    
    /**
     * VIEW LAYER METHOD
     * Show a toast message when a product is removed
     * Uses REUSABLE EXTENSION from KotlinExtensions.kt
     * Called by Presenter
     * 
     * @param productName The message to display
     */
    override fun showProductRemovedMessage(productName: String) {
        // Using reusable Toast extension function
        showToast(productName)
    }
    
    /**
     * VIEW LAYER METHOD
     * Show confirmation dialog before removing a product
     * Called by Presenter when user clicks remove button
     * 
     * DIALOG STRUCTURE:
     * - Title: "Remove Item"
     * - Message: "Are you sure you want to remove this item?"
     * - Positive Button: "Yes" → confirms removal
     * - Negative Button: "No" → cancels removal
     * 
     * @param product The product to potentially remove
     * @param position The position of the product in the list
     */
    override fun showRemoveConfirmationDialog(product: Product, position: Int) {
        // Create AlertDialog using Builder pattern
        AlertDialog.Builder(this)
            .setTitle("Remove Item")
            .setMessage("Are you sure you want to remove this item?")
            .setPositiveButton("REMOVE") { dialog, _ ->
                // User confirmed removal
                // Forward confirmation to Presenter for business logic
                presenter?.onRemoveProductConfirmed(product, position)
                dialog.dismiss()
            }
            .setNegativeButton("CANCEL") { dialog, _ ->
                // User cancelled removal
                // Just close the dialog, no action needed
                dialog.dismiss()
            }
            .setCancelable(true) // Allow dismissing by clicking outside
            .show()
    }
    
    /**
     * ADAPTER CALLBACK METHOD
     * Called when a product item in the ListView is clicked (NORMAL CLICK)
     * Forwards the click event to the Presenter
     * 
     * @param product The product that was clicked
     * @param position The position in the list
     */
    override fun onProductItemClick(product: Product, position: Int) {
        // Forward the click event to Presenter (business logic layer)
        presenter?.onProductItemClicked(product, position)
    }
    
    /**
     * ADAPTER CALLBACK METHOD
     * Called when a product item in the ListView is long-clicked (LONG CLICK)
     * Forwards the long-click event to the Presenter
     * 
     * @param product The product that was long-clicked
     * @param position The position in the list
     * @return true to consume the event
     */
    override fun onProductItemLongClick(product: Product, position: Int): Boolean {
        // Forward the long-click event to Presenter (business logic layer)
        presenter?.onProductItemLongClicked(product, position)
        return true // Consume the event
    }
    
    /**
     * ADAPTER CALLBACK METHOD
     * Called when the remove button in a list item is clicked
     * Forwards the remove action to the Presenter
     * Presenter will decide to show confirmation dialog
     * 
     * @param product The product to remove
     * @param position The position in the list
     */
    override fun onProductRemoveClick(product: Product, position: Int) {
        // Forward the remove action to Presenter (business logic layer)
        // Presenter will show confirmation dialog
        presenter?.onRemoveProductClicked(product, position)
    }
    
    /**
     * VIEW LAYER METHOD
     * Show custom dialog with input fields for adding a product
     * Called by Presenter when user clicks "Add New Product" button
     * 
     * DIALOG STRUCTURE:
     * - Custom layout: dialog_add_product.xml
     * - Input fields: Product Name and Product Price
     * - Positive Button: "ADD" → validates and adds product
     * - Negative Button: "CANCEL" → closes dialog
     * 
     * This method:
     * 1. Inflates the custom dialog layout
     * 2. Gets references to EditText fields
     * 3. Creates AlertDialog with custom view
     * 4. Extracts user input when "ADD" is clicked
     * 5. Forwards input to Presenter for validation and processing
     */
    override fun showAddProductDialog() {
        // Inflate the custom dialog layout
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_product, null)
        
        // Get references to EditText fields from the custom layout
        val edittextProductName = dialogView.findViewById<android.widget.EditText>(R.id.edittextProductName)
        val edittextProductPrice = dialogView.findViewById<android.widget.EditText>(R.id.edittextProductPrice)
        
        // Create AlertDialog with custom view
        AlertDialog.Builder(this).setView(dialogView)
            .setPositiveButton("ADD") { dialog, _ ->
                // User clicked "ADD" button
                // Extract text from EditText fields
                val productName = edittextProductName?.text.toString()
                val productPrice = edittextProductPrice?.text.toString()
                
                // Forward input to Presenter for validation and processing
                presenter?.onAddProductConfirmed(productName, productPrice)
                
                dialog.dismiss()
            }
            .setNegativeButton("CANCEL") { dialog, _ ->
                // User clicked "CANCEL" button
                // Just close the dialog, no action needed
                dialog.dismiss()
            }
            .setCancelable(true).show()
    }
    
    /**
     * VIEW LAYER METHOD
     * Show error message for invalid input
     * Uses REUSABLE EXTENSION from KotlinExtensions.kt
     * Called by Presenter when validation fails
     * 
     * @param message The error message to display
     */
    override fun showErrorMessage(message: String) {
        // Using reusable Toast extension function
        showToast(message)
    }
}
