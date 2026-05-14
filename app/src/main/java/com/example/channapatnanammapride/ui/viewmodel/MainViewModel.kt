package com.example.channapatnanammapride.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.channapatnanammapride.data.model.OrderItem
import com.example.channapatnanammapride.data.model.OrderStatus
import com.example.channapatnanammapride.data.model.ToyProduct
import java.text.SimpleDateFormat
import java.util.*

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    // Favorites and Wishlist state
    val favoriteArtisans = mutableStateListOf<String>()
    val wishlistItems = mutableStateListOf<String>()
    val orders = mutableStateListOf<OrderItem>()
    
    // Counter for favorite artisans
    val artisanFavoriteCount: Int
        get() = favoriteArtisans.size

    fun toggleArtisanFavorite(name: String) {
        if (favoriteArtisans.contains(name)) {
            favoriteArtisans.remove(name)
        } else {
            favoriteArtisans.add(name)
        }
    }

    fun toggleWishlist(toyName: String) {
        if (wishlistItems.contains(toyName)) {
            wishlistItems.remove(toyName)
        } else {
            wishlistItems.add(toyName)
        }
    }
    
    fun isWishlisted(toyName: String): Boolean = wishlistItems.contains(toyName)
    fun isArtisanFavorite(name: String): Boolean = favoriteArtisans.contains(name)

    fun placeOrder(toy: ToyProduct) {
        val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        val order = OrderItem(
            id = (100000..999999).random().toString(),
            toyName = toy.name,
            imageUrl = toy.imageUrl,
            price = toy.price,
            date = dateFormat.format(Date()),
            status = OrderStatus.PLACED
        )
        orders.add(0, order)
        
        // Save to Firebase in the background
        viewModelScope.launch {
            com.example.channapatnanammapride.utils.FirebaseHelper.placeOrder(order, "GUEST_USER")
        }
    }

    fun cancelOrder(orderId: String) {
        val index = orders.indexOfFirst { it.id == orderId }
        if (index != -1) {
            orders[index] = orders[index].copy(status = OrderStatus.CANCELLED)
        }
    }

    // User Profile
    var userUpiId by mutableStateOf("arjun@upi")
    var userPhone by mutableStateOf("+91 98765 43210")
}
