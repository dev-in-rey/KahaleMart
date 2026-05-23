package com.example.kahalemart.screens.cart

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.kahalemart.R
import com.example.kahalemart.data.models.CartItem

/**
 * Cart Item RecyclerView Adapter
 * Location: app/src/main/java/com/example/kahalemart/screens/cart/CartItemAdapter.kt
 *
 * Uses Coil to load product images from URI.
 */
class CartItemAdapter(
    var cartItems: List<CartItem>,
    val onIncreaseClick: (Int) -> Unit,
    val onDecreaseClick: (Int) -> Unit,
    val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<CartItemAdapter.CartViewHolder>() {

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

        holder.textviewCartProductName.text = cartItem.product.name
        holder.textviewCartProductPrice.text = cartItem.product.price
        holder.textviewQuantity.text = cartItem.quantity.toString()

        // Load product image using Coil
        if (cartItem.product.imageUri.isNotEmpty()) {
            holder.imageviewCartProduct.load(Uri.parse(cartItem.product.imageUri)) {
                crossfade(true)
                placeholder(R.drawable.bg_cart_image_placeholder)
                error(R.drawable.bg_cart_image_placeholder)
            }
        } else {
            holder.imageviewCartProduct.setImageResource(0)
            holder.imageviewCartProduct.setBackgroundResource(R.drawable.bg_cart_image_placeholder)
        }

        holder.buttonQuantityMinus.setOnClickListener {
            onDecreaseClick(holder.adapterPosition)
        }

        holder.buttonQuantityPlus.setOnClickListener {
            onIncreaseClick(holder.adapterPosition)
        }

        holder.buttonDeleteItem.setOnClickListener {
            onDeleteClick(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateItems(newItems: List<CartItem>) {
        cartItems = newItems
        notifyDataSetChanged()
    }
}
