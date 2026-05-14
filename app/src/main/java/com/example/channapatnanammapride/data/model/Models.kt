package com.example.channapatnanammapride.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class ProcessStep(
    val id: Int, 
    val title: String, 
    val desc: String, 
    val icon: ImageVector, 
    val color: Color,
    val detailedInfo: String = ""
)

data class ToyProduct(
    val name: String,
    val price: String,
    val stock: String,
    val imageUrl: String,
    val color: Color,
    val isOutOfStock: Boolean = false
)

data class Artisan(
    val id: String, // Toy ID assigned to them
    val name: String,
    val knName: String = "",
    val rating: Float,
    val experience: String,
    val knExperience: String = "",
    val about: String,
    val knAbout: String = "",
    val specialty: String,
    val knSpecialty: String = "",
    val imageUrl: String,
    val upiId: String = "",
    val latitude: Double = 12.6518,
    val longitude: Double = 77.2006
)

data class OrderItem(
    val id: String,
    val toyName: String,
    val imageUrl: String,
    val price: String,
    val date: String,
    val status: OrderStatus = OrderStatus.PLACED
)

enum class OrderStatus {
    PLACED, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}
