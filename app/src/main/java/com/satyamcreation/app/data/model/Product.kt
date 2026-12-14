package com.satyamcreation.app.data.model

import com.google.firebase.Timestamp

data class Product(
    val productId: String = "",
    val productName: String = "",
    val mrpPrice: Double = 0.0,
    val discountPercentage: Double = 0.0,
    val sellingPrice: Double = 0.0,
    val description: String = "",
    val inStock: Boolean = false,
    val images: List<String> = emptyList(),
    val thumbnail: String = "",
    val material: String = "",
    val color: String = "",
    val size: String = "",
    val weight: String = "",
    val idealFor: String = "",
    val createdAt: Timestamp? = null,
    val category: String = "",
    val categoryId: String = ""
)