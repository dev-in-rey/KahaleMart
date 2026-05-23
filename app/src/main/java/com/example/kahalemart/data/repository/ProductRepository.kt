package com.example.kahalemart.data.repository
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product
object ProductRepository {
    private const val PKG = "com.example.kahalemart"
    private val products = mutableListOf<Product>()
    init {
        products.addAll(listOf(
            Product(
                name = "Fresh Strawberries",
                price = "₱149.99",
                unit = "per pack",
                imageUri = res(R.drawable.strawberry)
            ),
            Product(
                name = "Fresh Avocados",
                price = "₱39.99",
                unit = "each",
                imageUri = res(R.drawable.avocado)
            ),
            Product(
                name = "Organic Tomatoes",
                price = "₱49.99",
                unit = "per lb",
                imageUri = res(R.drawable.tomato)
            ),
            Product(
                name = "Farm Fresh Eggs",
                price = "₱119.99",
                unit = "dozen",
                imageUri = res(R.drawable.egg)
            ),
            Product(
                name = "Artisan Bread",
                price = "₱199.99",
                unit = "per loaf",
                imageUri = res(R.drawable.bread)
            ),
            Product(
                name = "Aged Cheese",
                price = "₱249.99",
                unit = "per lb",
                imageUri = res(R.drawable.cheese)
            ),
            Product(
                name = "Fresh Milk",
                price = "₱109.99",
                unit = "1 box",
                imageUri = res(R.drawable.milk)
            ),
            Product(
                name = "Orange Juice",
                price = "₱99.99",
                unit = "1 liter",
                imageUri = res(R.drawable.orange)
            ),
            Product(
                name = "Granola Bar",
                price = "₱299.99",
                unit = "6-pack",
                imageUri = res(R.drawable.granola)
            ),
            Product(
                name = "Mixed Nuts",
                price = "₱199.99",
                unit = "per bag",
                imageUri = res(R.drawable.nuts)
            )
        ))
    }
    fun getProducts(): List<Product> = products.toList()
    fun addProduct(product: Product) {
        products.add(0, product)
    }
    fun getProductCount(): Int = products.size
    private fun res(drawableResId: Int): String =
        "android.resource://$PKG/$drawableResId"
}
