package com.example.kahalemart.screens.orders

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Order

/**
 * Order Item RecyclerView Adapter
 * Location: app/src/main/java/com/example/kahalemart/screens/orders/OrderItemAdapter.kt
 *
 * VIEW LAYER component.
 * Renders each order card with:
 * - Product image placeholder
 * - Order number and date
 * - Status badge (color-coded: green/orange/red)
 * - Item count and total price
 * - "View Details" button
 *
 * Delegates user actions to the Activity via lambda.
 */
class OrderItemAdapter(
    val orders: List<Order>,
    val onViewDetailsClick: (Order, Int) -> Unit
) : RecyclerView.Adapter<OrderItemAdapter.OrderViewHolder>() {

    /**
     * ViewHolder caches view references for efficient recycling.
     */
    class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageviewOrderProduct: ImageView = view.findViewById(R.id.imageviewOrderProduct)
        val textviewOrderNumber: TextView = view.findViewById(R.id.textviewOrderNumber)
        val textviewOrderDate: TextView = view.findViewById(R.id.textviewOrderDate)
        val textviewOrderStatus: TextView = view.findViewById(R.id.textviewOrderStatus)
        val textviewOrderItemCount: TextView = view.findViewById(R.id.textviewOrderItemCount)
        val textviewOrderTotal: TextView = view.findViewById(R.id.textviewOrderTotal)
        val buttonViewDetails: TextView = view.findViewById(R.id.buttonViewDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]

        // Bind data
        holder.textviewOrderNumber.text = order.orderNumber
        holder.textviewOrderDate.text = order.date
        holder.textviewOrderItemCount.text = "${order.itemCount} items"
        holder.textviewOrderTotal.text = order.totalPrice

        // Apply status badge styling based on order status
        applyStatusStyle(holder.textviewOrderStatus, order.status)

        // View Details button click
        holder.buttonViewDetails.setOnClickListener {
            onViewDetailsClick(order, holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = orders.size

    /**
     * Apply the correct background, text, and color to the status badge
     * based on the order status string.
     *
     * - "Delivered"  → green background, green text, checkmark icon
     * - "Processing" → orange background, orange text, clock icon
     * - "Cancelled"  → red background, red text, X icon
     */
    fun applyStatusStyle(textview: TextView, status: String) {
        when (status) {
            "Delivered" -> {
                textview.text = "✓ Delivered"
                textview.setTextColor(textview.context.getColor(android.R.color.holo_green_dark))
                textview.setBackgroundResource(R.drawable.bg_status_delivered)
            }
            "Processing" -> {
                textview.text = "◎ Processing"
                textview.setTextColor(textview.context.getColor(android.R.color.holo_orange_dark))
                textview.setBackgroundResource(R.drawable.bg_status_processing)
            }
            "Cancelled" -> {
                textview.text = "✕ Cancelled"
                textview.setTextColor(textview.context.getColor(android.R.color.holo_red_light))
                textview.setBackgroundResource(R.drawable.bg_status_cancelled)
            }
            else -> {
                textview.text = status
                textview.setTextColor(textview.context.getColor(android.R.color.darker_gray))
                textview.setBackgroundResource(R.drawable.bg_status_delivered)
            }
        }
    }
}
