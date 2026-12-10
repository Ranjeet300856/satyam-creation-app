package com.satyamcreation.app.data.model

import com.google.firebase.Timestamp

data class Product(
    val id: String = "",
    val name: String = "",
    val originalPrice: Double = 0.0,
    val discountPercentage: Double = 0.0,
    val finalPrice: Double = 0.0,
    val description: String = "",
    val isAvailable: Boolean = false,
    val images: List<String> = emptyList(),
    val thumbnail: String = "",
    val category: String = "",
    val material: String = "",
    val color: String = "",
    val size: String = "",
    val weight: String = "",
    val idealFor: String = "",
    val createdAt: Timestamp? = null
)