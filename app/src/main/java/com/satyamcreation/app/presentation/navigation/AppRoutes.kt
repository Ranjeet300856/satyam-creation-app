package com.satyamcreation.app.presentation.navigation

sealed class AppRoutes(
    val route: String,
) {
    data object Home : AppRoutes("home")
    data object SearchProduct : AppRoutes("search_product")
    data object Category : AppRoutes("category")
    data object Wishlist : AppRoutes("wishlist")
    data object Profile : AppRoutes("profile")
    data object SignUp : AppRoutes("signup")
    data object ProductListing : AppRoutes("product_listing/{categoryId}/{categoryName}") {
        fun createRoute(categoryId: String, categoryName: String): String {
            val encodedName = android.net.Uri.encode(categoryName)
            return "product_listing/$categoryId/$encodedName"
        }
    }

    data object ProductDetail : AppRoutes("product_detail/{productId}") {
        fun createRoute(productId: String): String {
            return "product_detail/$productId"
        }
    }
    data object Notification : AppRoutes("notification")
}