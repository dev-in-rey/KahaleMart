package com.example.kahalemart.screens.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Category

/**
 * Category RecyclerView Adapter - horizontal scrolling category chips
 * Location: app/src/main/java/com/example/kahalemart/screens/dashboard/CategoryAdapter.kt
 *
 * VIEW LAYER component.
 * Responsibilities:
 * - Render each category item (icon + label)
 * - Apply selected / unselected visual state
 * - Delegate click events to the Activity via lambda
 *
 * Selected state:
 * - Icon circle background → bg_category_circle_selected (solid green)
 * - Icon tint             → white
 * - Label text style      → bold
 * - Label text colour     → #2E7D32 (green)
 *
 * Unselected state:
 * - Icon circle background → bg_category_circle (light green tint)
 * - Icon tint             → #2E7D32 (green)
 * - Label text style      → normal
 * - Label text colour     → #333333 (dark grey)
 */
class CategoryAdapter(
    val categories: List<Category>,
    val onCategoryClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    // Tracks which category id is currently selected (null = none)
    var selectedCategoryId: String? = null

    /**
     * ViewHolder caches view references for efficient recycling.
     */
    class CategoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val linearlayoutCategoryIcon: LinearLayout = view.findViewById(R.id.linearlayoutCategoryIcon)
        val imageviewCategoryIcon: ImageView = view.findViewById(R.id.imageviewCategoryIcon)
        val textviewCategoryName: TextView = view.findViewById(R.id.textviewCategoryName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        val isSelected = category.id == selectedCategoryId

        // Bind label
        holder.textviewCategoryName.text = category.name

        // Bind icon
        holder.imageviewCategoryIcon.setImageResource(category.iconResId)

        // Apply visual state
        applySelectionState(holder, isSelected)

        // Forward click to Activity → Presenter
        holder.itemView.setOnClickListener {
            onCategoryClick(category)
        }
    }

    override fun getItemCount(): Int = categories.size

    /**
     * Update the selected category and refresh only the two affected items
     * (previously selected + newly selected) for smooth, efficient updates.
     *
     * @param newSelectedId The id of the newly selected category, or null to clear
     */
    fun setSelectedCategory(newSelectedId: String?) {
        val previousId = selectedCategoryId
        selectedCategoryId = newSelectedId

        // Refresh the previously selected item (deselect it)
        if (previousId != null) {
            val prevIndex = categories.indexOfFirst { it.id == previousId }
            if (prevIndex != -1) notifyItemChanged(prevIndex)
        }

        // Refresh the newly selected item (select it)
        if (newSelectedId != null) {
            val newIndex = categories.indexOfFirst { it.id == newSelectedId }
            if (newIndex != -1) notifyItemChanged(newIndex)
        }
    }

    /**
     * Apply the correct background, icon tint, and text style
     * based on whether this item is selected.
     */
    fun applySelectionState(holder: CategoryViewHolder, isSelected: Boolean) {
        if (isSelected) {
            // Selected: solid green circle, white icon, bold green label
            holder.linearlayoutCategoryIcon.setBackgroundResource(
                R.drawable.bg_category_circle_selected
            )
            holder.imageviewCategoryIcon.setColorFilter(
                holder.itemView.context.getColor(android.R.color.white)
            )
            holder.textviewCategoryName.setTextColor(
                holder.itemView.context.getColor(android.R.color.holo_green_dark)
            )
            holder.textviewCategoryName.setTypeface(
                null, android.graphics.Typeface.BOLD
            )
        } else {
            // Unselected: light green circle, green icon, normal grey label
            holder.linearlayoutCategoryIcon.setBackgroundResource(
                R.drawable.bg_category_circle
            )
            holder.imageviewCategoryIcon.setColorFilter(
                holder.itemView.context.getColor(android.R.color.holo_green_dark)
            )
            holder.textviewCategoryName.setTextColor(
                android.graphics.Color.parseColor("#333333")
            )
            holder.textviewCategoryName.setTypeface(
                null, android.graphics.Typeface.NORMAL
            )
        }
    }
}
