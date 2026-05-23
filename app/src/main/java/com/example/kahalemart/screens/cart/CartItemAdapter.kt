package com.example.kahalemart.screens.cart

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.CartItem

/**
 * Cart Item RecyclerView Adapter
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartItemAdapter.kt
 *
 * VIEW LAYER component.
 * Renders each cart item card with:
 * - Product image placeholder
 * - Product name and price
 * - Quantity controls (minus, count, plus)
 * - Delete button
 *
 * Delegates all user actions to the Activity via lambdas.
 */
class CartItemAdapter(
    var cartItems: List<CartItem>,
    val onIncreaseClick: (Int) -> Unit,
    val onDecreaseClick: (Int) -> Unit,
    val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<CartItemAdapter.CartViewHolder>() {

    /**
     * ViewHolder caches view references for efficient recycling.
     */
    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageviewCartProduct: ImageView = view.findViewById(R.id.imageviewCartProduct)
        val textviewCartProductName: TextView = view.findViewById(R.id.textviewCartProductName)
        val textviewCartProductPrice: TextView = view.findViewById(R.id.textviewCartProductPrice)
        val buttonQuantityMinus: TextView = view.findViewById(R.id.buttonQuantityMinus)
        val textviewQuantity: TextView = view.findViewById(R.id.textviewQuantity)
        val buttonQuantityPlus: TextView = view.findViewById(R.id.buttonQuantityPlus)
        val buttonDeleteItem: ImageView = view.findViewById(R.id.buttonDeleteItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]

        // Bind product data
        holder.textviewCartProductName.text = cartItem.product.name
        holder.textviewCartProductPrice.text = cartItem.product.price
        holder.textviewQuantity.text = cartItem.quantity.toString()

        // Quantity minus button
        holder.buttonQuantityMinus.setOnClickListener {
            onDecreaseClick(holder.adapterPosition)
        }

        // Quantity plus button
        holder.buttonQuantityPlus.setOnClickListener {
            onIncreaseClick(holder.adapterPosition)
        }

        // Delete button
        holder.buttonDeleteItem.setOnClickListener {
            onDeleteClick(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    /**
     * Update the adapter data and refresh the RecyclerView.
     *
     * @param newItems Updated list of cart items
     */
    fun updateItems(newItems: List<CartItem>) {
        cartItems = newItems
        notifyDataSetChanged()
    }
}
