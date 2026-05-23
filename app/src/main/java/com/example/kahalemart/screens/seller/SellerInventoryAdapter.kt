package com.example.kahalemart.screens.seller

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product

/**
 * Seller Inventory RecyclerView Adapter
 * Location: app/src/main/java/com/example/kahalemart/screens/seller/SellerInventoryAdapter.kt
 *
 * VIEW LAYER component.
 * Displays the list of products the seller has in inventory.
 */
class SellerInventoryAdapter(
    var products: List<Product>
) : RecyclerView.Adapter<SellerInventoryAdapter.InventoryViewHolder>() {

    class InventoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textviewSellerProductName: TextView = view.findViewById(R.id.textviewSellerProductName)
        val textviewSellerProductQty: TextView = view.findViewById(R.id.textviewSellerProductQty)
        val textviewSellerProductPrice: TextView = view.findViewById(R.id.textviewSellerProductPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InventoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_seller_product, parent, false)
        return InventoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: InventoryViewHolder, position: Int) {
        val product = products[position]
        holder.textviewSellerProductName.text = product.name
        holder.textviewSellerProductQty.text = product.unit
        holder.textviewSellerProductPrice.text = product.price
    }

    override fun getItemCount(): Int = products.size

    /**
     * Update the adapter data and refresh.
     */
    fun updateProducts(newProducts: List<Product>) {
        products = newProducts
        notifyDataSetChanged()
    }
}
