package com.example.kahalemart.screens.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product

/**
 * Product Grid RecyclerView Adapter - 2-column product display
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/ProductGridAdapter.kt
 *
 * VIEW LAYER component.
 * Responsibilities:
 * - Render product cards (image placeholder, name, unit, price, add-to-cart button)
 * - Delegate click events to the Activity via lambdas
 * - Use DiffUtil for efficient, animated list updates when the filter changes
 */
class ProductGridAdapter(
    var products: List<Product>,
    val onProductClick: (Product, Int) -> Unit,
    val onAddToCartClick: (Product, Int) -> Unit
) : RecyclerView.Adapter<ProductGridAdapter.ProductViewHolder>() {

    /**
     * ViewHolder caches view references for efficient recycling.
     */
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

        // Product card click
        holder.itemView.setOnClickListener {
            onProductClick(product, holder.adapterPosition)
        }

        // Add-to-cart button click
        holder.buttonAddToCart.setOnClickListener {
            onAddToCartClick(product, holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = products.size

    /**
     * Replace the current list with a new one using DiffUtil so only
     * changed items are redrawn — avoids the full-flash of notifyDataSetChanged().
     *
     * @param newProducts The updated product list (filtered or full)
     */
    fun updateProducts(newProducts: List<Product>) {
        val diffResult = DiffUtil.calculateDiff(ProductDiffCallback(products, newProducts))
        products = newProducts
        diffResult.dispatchUpdatesTo(this)
    }

    // -------------------------------------------------------------------------
    // DiffUtil callback
    // -------------------------------------------------------------------------

    /**
     * Tells DiffUtil how to compare old and new Product items.
     * - areItemsTheSame: identity check (same product by name)
     * - areContentsTheSame: full equality check (all fields)
     */
    class ProductDiffCallback(
        val oldList: List<Product>,
        val newList: List<Product>
    ) : DiffUtil.Callback() {

        override fun getOldListSize(): Int = oldList.size

        override fun getNewListSize(): Int = newList.size

        override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            // Products are uniquely identified by name in this mock data set
            return oldList[oldItemPosition].name == newList[newItemPosition].name
        }

        override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }
    }
}
