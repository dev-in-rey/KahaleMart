package com.example.kahalemart.screens.dashboard

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Product

/**
 * Custom ListView Adapter with Click, Long-Click, and Remove functionality
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/ProductListAdapter.kt
 * 
 * This adapter is part of the VIEW layer in MVP architecture.
 * It handles the display logic for each item in the ListView.
 * 
 * RESPONSIBILITIES:
 * - Render each list item
 * - Handle item clicks (normal and long)
 * - Handle remove button clicks
 * - Update the list when data changes
 */
class ProductListAdapter(
    private val context: Context,
    private var products: List<Product>,
    private val itemClickListener: OnProductItemClickListener
) : BaseAdapter() {

    /**
     * Interface for handling item interactions
     * This allows the Activity (View) to communicate with the Presenter
     */
    interface OnProductItemClickListener {
        // Called when the entire item is clicked (normal click)
        fun onProductItemClick(product: Product, position: Int)
        
        // Called when the entire item is long-clicked
        fun onProductItemLongClick(product: Product, position: Int): Boolean
        
        // Called when the remove button is clicked
        fun onProductRemoveClick(product: Product, position: Int)
    }

    /**
     * Get the number of items in the list
     */
    override fun getCount(): Int {
        return products.size
    }

    /**
     * Get the item at a specific position
     */
    override fun getItem(position: Int): Any {
        return products[position]
    }

    /**
     * Get the item ID at a specific position
     */
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    /**
     * Create and return the view for each list item
     * This method uses the ViewHolder pattern for efficient scrolling
     * 
     * @param position The position of the item in the list
     * @param convertView The recycled view (if available)
     * @param parent The parent ViewGroup
     * @return The view for the list item
     */
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        // ViewHolder pattern for efficient scrolling
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            // Inflate the item layout
            view = LayoutInflater.from(context).inflate(R.layout.item_product_list, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        // Get the product at this position
        val product = products[position]

        // Bind data to views
        holder.textviewProductTitle.text = product.name
        holder.textviewProductSubtitle.text = product.price

        // Set NORMAL CLICK listener for the product info area (title + subtitle)
        holder.linearlayoutProductInfo.setOnClickListener {
            itemClickListener.onProductItemClick(product, position)
        }

        // Set LONG CLICK listener for the product info area
        holder.linearlayoutProductInfo.setOnLongClickListener {
            itemClickListener.onProductItemLongClick(product, position)
        }

        // Set click listener for the remove button
        holder.buttonRemoveProduct.setOnClickListener {
            itemClickListener.onProductRemoveClick(product, position)
        }

        return view
    }

    /**
     * Update the adapter's data and refresh the ListView
     * This method is called when items are added or removed
     * 
     * @param newProducts The updated list of products
     */
    fun updateProducts(newProducts: List<Product>) {
        this.products = newProducts
        notifyDataSetChanged() // Tells ListView to refresh
    }

    /**
     * ViewHolder pattern to cache view references
     * Improves performance by avoiding repeated findViewById calls
     */
    private class ViewHolder(view: View) {
        val linearlayoutProductInfo: LinearLayout = view.findViewById(R.id.linearlayoutProductInfo)
        val textviewProductTitle: TextView = view.findViewById(R.id.textviewProductTitle)
        val textviewProductSubtitle: TextView = view.findViewById(R.id.textviewProductSubtitle)
        val buttonRemoveProduct: Button = view.findViewById(R.id.buttonRemoveProduct)
    }
}
