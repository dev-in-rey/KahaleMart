package com.example.kahalemart.screens.dashboard

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product

/**
 * Product Grid RecyclerView Adapter - 2-column product display
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/ProductGridAdapter.kt
 *
 * Uses Coil to load product images from URI.
 */
class ProductGridAdapter(
    var products: List<Product>,
    val onProductClick: (Product, Int) -> Unit,
    val onAddToCartClick: (Product, Int) -> Unit
) : RecyclerView.Adapter<ProductGridAdapter.ProductViewHolder>() {

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageviewProductImage: ImageView = view.findViewById(R.id.imageviewProductImage)
        val textviewProductName: TextView = view.findViewById(R.id.textviewProductName)
        val textviewProductUnit: TextView = view.findViewById(R.id.textviewProductUnit)
        val textviewProductPrice: TextView = view.findViewById(R.id.textviewProductPrice)
        val buttonAddToCart: TextView = view.findViewById(R.id.buttonAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_grid, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = products[position]

        holder.textviewProductName.text = product.name
        holder.textviewProductUnit.text = product.unit
        holder.textviewProductPrice.text = product.price

        // Load product image using Coil
        if (product.imageUri.isNotEmpty()) {
            holder.imageviewProductImage.load(Uri.parse(product.imageUri)) {
                crossfade(true)
                placeholder(R.drawable.bg_product_image_placeholder)
                error(R.drawable.bg_product_image_placeholder)
            }
        } else {
            holder.imageviewProductImage.setImageResource(0)
            holder.imageviewProductImage.setBackgroundResource(R.drawable.bg_product_image_placeholder)
        }

        holder.itemView.setOnClickListener {
            onProductClick(product, holder.adapterPosition)
        }

        holder.buttonAddToCart.setOnClickListener {
            onAddToCartClick(product, holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = products.size

    fun updateProducts(newProducts: List<Product>) {
        val diffResult = DiffUtil.calculateDiff(ProductDiffCallback(products, newProducts))
        products = newProducts
        diffResult.dispatchUpdatesTo(this)
    }

    class ProductDiffCallback(
        val oldList: List<Product>,
        val newList: List<Product>
    ) : DiffUtil.Callback() {
        override fun getOldListSize(): Int = oldList.size
        override fun getNewListSize(): Int = newList.size
        override fun areItemsTheSame(oldPos: Int, newPos: Int): Boolean =
            oldList[oldPos].name == newList[newPos].name
        override fun areContentsTheSame(oldPos: Int, newPos: Int): Boolean =
            oldList[oldPos] == newList[newPos]
    }
}
