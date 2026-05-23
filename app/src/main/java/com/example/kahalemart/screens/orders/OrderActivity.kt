package com.example.kahalemart.screens.orders
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kahalemart.R
import com.example.kahalemart.data.models.Order
import com.example.kahalemart.utils.BottomNavHelper
import com.example.kahalemart.utils.NavDestination
import com.example.kahalemart.utils.NavigableView
import com.example.kahalemart.utils.showToast
import com.google.android.material.bottomnavigation.BottomNavigationView
class OrderActivity : AppCompatActivity(), OrderContract.View, NavigableView {
    var presenter: OrderPresenter? = null
    var linearlayoutOrdersContent: LinearLayout? = null
    var recyclerviewOrders: RecyclerView? = null
    var linearlayoutEmptyState: LinearLayout? = null
    var buttonStartShopping: Button? = null
    var bottomNavigation: BottomNavigationView? = null
    var orderItemAdapter: OrderItemAdapter? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orders)
        presenter = OrderPresenter(this)
        setupViews()
        setupListeners()
        setupBottomNavigation()
        presenter?.loadOrders()
    }
    fun setupViews() {
        linearlayoutOrdersContent = findViewById(R.id.linearlayoutOrdersContent)
        recyclerviewOrders = findViewById(R.id.recyclerviewOrders)
        linearlayoutEmptyState = findViewById(R.id.linearlayoutEmptyState)
        buttonStartShopping = findViewById(R.id.buttonStartShopping)
        bottomNavigation = findViewById(R.id.bottomNavigation)
        recyclerviewOrders?.layoutManager = LinearLayoutManager(this)
    }
    fun setupListeners() {
        buttonStartShopping?.setOnClickListener {
            navigateTo(NavDestination.HOME)
        }
    }
    fun setupBottomNavigation() {
        BottomNavHelper.setupWithSync(bottomNavigation, R.id.nav_orders) { destination ->
            presenter?.onNavigationItemSelected(destination)
        }
    }
    override fun onResume() {
        super.onResume()
        BottomNavHelper.syncActiveTab(bottomNavigation, R.id.nav_orders)
        presenter?.loadOrders()
    }
    override fun navigateTo(destination: NavDestination) {
        BottomNavHelper.navigateTo(this, destination)
    }
    override fun showEmptyState() {
        linearlayoutOrdersContent?.visibility = View.GONE
        linearlayoutEmptyState?.visibility = View.VISIBLE
    }
    override fun showOrderHistory(orders: List<Order>) {
        linearlayoutOrdersContent?.visibility = View.VISIBLE
        linearlayoutEmptyState?.visibility = View.GONE
        orderItemAdapter = OrderItemAdapter(orders) { order, position ->
            presenter?.onViewDetailsClicked(order, position)
        }
        recyclerviewOrders?.adapter = orderItemAdapter
    }
    override fun showMessage(message: String) {
        showToast(message)
    }
}
