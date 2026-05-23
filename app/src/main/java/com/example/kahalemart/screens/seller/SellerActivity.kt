package com.example.kahalemart.screens.seller
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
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
class SellerActivity : AppCompatActivity(), SellerContract.View, NavigableView {
    var presenter: SellerPresenter? = null
    var imageviewProductPreview: ImageView? = null
    var buttonClearImage: TextView? = null
    var edittextProductName: EditText? = null
    var edittextProductPrice: EditText? = null
    var autoCompleteProductUnit: AutoCompleteTextView? = null
    var buttonAddProduct: Button? = null
    var recyclerviewInventory: RecyclerView? = null
    var bottomNavigation: BottomNavigationView? = null
    var inventoryAdapter: SellerInventoryAdapter? = null
    val unitOptions = listOf("per pack", "per lb", "each", "dozen", "1 gallon", "1 liter", "per box", "per bag", "6-pack", "per loaf")
    val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            contentResolver.takePersistableUriPermission(
                uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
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
        autoCompleteProductUnit = findViewById(R.id.autoCompleteProductUnit)
        buttonAddProduct = findViewById(R.id.buttonAddProduct)
        recyclerviewInventory = findViewById(R.id.recyclerviewInventory)
        bottomNavigation = findViewById(R.id.bottomNavigation)
        recyclerviewInventory?.layoutManager = LinearLayoutManager(this)
        imageviewProductPreview?.setColorFilter(
            android.graphics.Color.parseColor("#AAAAAA"),
            android.graphics.PorterDuff.Mode.SRC_IN
        )
        val unitAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, unitOptions)
        autoCompleteProductUnit?.setAdapter(unitAdapter)
        autoCompleteProductUnit?.setOnClickListener {
            autoCompleteProductUnit?.showDropDown()
        }
    }
    fun setupListeners() {
        imageviewProductPreview?.setOnClickListener {
            presenter?.onImagePlaceholderClicked()
        }
        buttonClearImage?.setOnClickListener {
            presenter?.onClearImageClicked()
        }
        buttonAddProduct?.setOnClickListener {
            presenter?.onAddProductClicked(
                edittextProductName?.text.toString(),
                edittextProductPrice?.text.toString(),
                autoCompleteProductUnit?.text.toString(),
                presenter?.selectedImageUri ?: ""
            )
        }
    }
    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_seller) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }
    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }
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
        autoCompleteProductUnit?.text?.clear()
        edittextProductName?.requestFocus()
    }
    override fun openImagePicker() {
        imagePickerLauncher.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
        )
    }
    override fun showImagePreview(uri: String) {
        imageviewProductPreview?.setPadding(0, 0, 0, 0)
        imageviewProductPreview?.clearColorFilter()
        imageviewProductPreview?.load(Uri.parse(uri)) {
            crossfade(true)
        }
        buttonClearImage?.visibility = View.VISIBLE
    }
    override fun clearImagePreview() {
        imageviewProductPreview?.setImageResource(android.R.drawable.ic_menu_gallery)
        imageviewProductPreview?.setPadding(80, 80, 80, 80)
        imageviewProductPreview?.setColorFilter(
            android.graphics.Color.parseColor("#AAAAAA"),
            android.graphics.PorterDuff.Mode.SRC_IN
        )
        buttonClearImage?.visibility = View.GONE
    }
    override fun showMessage(message: String) {
        showToast(message)
    }
}
