package com.satyamcreation.app.presentation.navigation

sealed class AppRoutes(
    val route: String,
) {
    data object Home : AppRoutes("home")
    data object SearchProduct : AppRoutes("search_product")
    data object Category : AppRoutes("category")
    data object Wishlist : AppRoutes("wishlist")
    data object Profile : AppRoutes("profile")
    data object ProductListing : AppRoutes("product_listing")
    data object ProductDetail : AppRoutes("product_detail/{productId}") {
        fun createRoute(productId: String): String {
            return "product_detail/$productId"
        }
    }
    data object Notification : AppRoutes("notification")
}