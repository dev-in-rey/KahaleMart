package com.example.kahalemart.screens.seller

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Seller Activity - View Layer
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerActivity.kt
 *
 * Uses ActivityResultLauncher (PickVisualMedia) for image selection.
 * The image URI is passed to the Presenter as a String — no Context leakage.
 */
class SellerActivity : AppCompatActivity(), SellerContract.View, NavigableView {

    var presenter: SellerPresenter? = null

    // UI Components
    var imageviewProductPreview: ImageView? = null
    var buttonClearImage: TextView? = null
    var edittextProductName: EditText? = null
    var edittextProductPrice: EditText? = null
    var edittextProductQuantity: EditText? = null
    var buttonAddProduct: Button? = null
    var recyclerviewInventory: RecyclerView? = null
    var bottomNavigation: BottomNavigationView? = null

    // Adapter
    var inventoryAdapter: SellerInventoryAdapter? = null

    // Modern image picker using ActivityResultLauncher
    val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            // Take persistable read permission so the URI survives across Activities
            contentResolver.takePersistableUriPermission(
                uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            // Pass the URI as a String to the Presenter
            presenter?.onImageSelected(uri.toString())
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seller)

        presenter = SellerPresenter(this)

        setupViews()
        setupListeners()
        setupBottomNavigation()

        presenter?.loadInventory()
    }

    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_seller)
        presenter?.loadInventory()
    }

    fun setupViews() {
        imageviewProductPreview = findViewById(R.id.imageviewProductPreview)
        buttonClearImage = findViewById(R.id.buttonClearImage)
        edittextProductName = findViewById(R.id.edittextProductName)
        edittextProductPrice = findViewById(R.id.edittextProductPrice)
        edittextProductQuantity = findViewById(R.id.edittextProductQuantity)
        buttonAddProduct = findViewById(R.id.buttonAddProduct)
        recyclerviewInventory = findViewById(R.id.recyclerviewInventory)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        recyclerviewInventory?.layoutManager = LinearLayoutManager(this)
    }

    fun setupListeners() {
        // Tap image placeholder to open gallery
        imageviewProductPreview?.setOnClickListener {
            presenter?.onImagePlaceholderClicked()
        }

        // Clear selected image
        buttonClearImage?.setOnClickListener {
            presenter?.onClearImageClicked()
        }

        // Add product button
        buttonAddProduct?.setOnClickListener {
            presenter?.onAddProductClicked(
                edittextProductName?.text.toString(),
                edittextProductPrice?.text.toString(),
                edittextProductQuantity?.text.toString(),
                presenter?.selectedImageUri ?: ""
            )
        }
    }

    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_seller) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }

    // NavigableView
    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }

    // SellerContract.View
    override fun showInventory(products: List<Product>) {
        if (inventoryAdapter == null) {
            inventoryAdapter = SellerInventoryAdapter(products)
            recyclerviewInventory?.adapter = inventoryAdapter
        } else {
            inventoryAdapter?.updateProducts(products)
        }
    }

    override fun clearInputFields() {
        edittextProductName?.text?.clear()
        edittextProductPrice?.text?.clear()
        edittextProductQuantity?.text?.clear()
        edittextProductName?.requestFocus()
    }

    /**
     * Launch the modern photo picker (PickVisualMedia).
     * No permissions needed for Android 13+.
     */
    override fun openImagePicker() {
        imagePickerLauncher.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
    }

    /**
     * Show the selected image in the preview ImageView using Coil.
     * Also show the "Remove Image" button.
     */
    override fun showImagePreview(uri: String) {
        imageviewProductPreview?.setPadding(0, 0, 0, 0)
        imageviewProductPreview?.load(Uri.parse(uri)) {
            crossfade(true)
        }
        buttonClearImage?.visibility = View.VISIBLE
    }

    /**
     * Reset the image preview to the default placeholder state.
     */
    override fun clearImagePreview() {
        imageviewProductPreview?.setImageResource(android.R.drawable.ic_menu_gallery)
        imageviewProductPreview?.setPadding(80, 80, 80, 80)
        buttonClearImage?.visibility = View.GONE
    }

    override fun showMessage(message: String) {
        showToast(message)
    }
}
