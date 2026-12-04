package com.satyamcreation.app.navigation

sealed class AppRoutes(
    val route: String,
) {
    data object Home : AppRoutes("home")
    data object ProductListing : AppRoutes("product_listing")
    data object ProductDetail : AppRoutes("product_detail")
    data object SearchProduct : AppRoutes("search_product")
}