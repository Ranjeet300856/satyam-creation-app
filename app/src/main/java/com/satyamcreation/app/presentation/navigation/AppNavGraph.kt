package com.satyamcreation.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.satyamcreation.app.presentation.category.CategoryScreen
import com.satyamcreation.app.presentation.common.ProductViewModel
import com.satyamcreation.app.presentation.home.HomeScreen
import com.satyamcreation.app.presentation.notification.NotificationScreen
import com.satyamcreation.app.presentation.productdetail.ProductDetailScreen
import com.satyamcreation.app.presentation.productlist.ProductListingScreen
import com.satyamcreation.app.presentation.profile.ProfileScreen
import com.satyamcreation.app.presentation.searchproduct.SearchProductScreen
import com.satyamcreation.app.presentation.wishlist.WishlistScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val productViewModel: ProductViewModel = viewModel()
    var categoryName by rememberSaveable {
        mutableStateOf("")
    }

    val onTabSelected: (Int) -> Unit = { index ->
        val targetRoute = when(index) {
            0 -> AppRoutes.Home.route
            1 -> AppRoutes.SearchProduct.route
            2 -> AppRoutes.Category.route
            3 -> AppRoutes.Wishlist.route
            4 -> AppRoutes.Profile.route
            else -> AppRoutes.Home.route
        }
        navController.navigate(targetRoute) {
            popUpTo(AppRoutes.Home.route) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Home.route,
    ) {
        //Home Screen Destination
        composable(route = AppRoutes.Home.route) {
            HomeScreen(
                onTabSelected = onTabSelected,
                onProductCategoryClick = { title ->
                    categoryName = title
                    navController.navigate(AppRoutes.ProductListing.route)
                },
                onViewAllClick = { navController.navigate(AppRoutes.Category.route) },
                onCardClick = { productId ->
                    navController.navigate(AppRoutes.ProductDetail.createRoute(productId))
                },

                onSearchClick = { onTabSelected(1) },
                onMenuClick = {},
                onNotificationClick = { navController.navigate(AppRoutes.Notification.route) },
                productViewModel = productViewModel
            )
        }

        //Product Listing Screen Destination
        composable(route = AppRoutes.ProductListing.route) {
            ProductListingScreen(
                onBackClick = { navController.popBackStack() },
                categoryName = categoryName,
                onCardClick = { navController.navigate(AppRoutes.ProductDetail.route) },
                onSearchClick = { navController.navigate(AppRoutes.SearchProduct.route) },
                productViewModel = productViewModel
            )
        }

        //Product Detail Screen Destination
        composable(
            route = AppRoutes.ProductDetail.route,
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                productId = productId,
                onBackClick = { navController.popBackStack() },
                onRelatedProductClick = { navController.navigate(AppRoutes.ProductDetail.route) },
                productViewModel = productViewModel
            )
        }

        //Search Product Destination
        composable(route = AppRoutes.SearchProduct.route) {
            SearchProductScreen(
                onTabSelected = onTabSelected,
                onBackClick = { navController.popBackStack() }
            )
        }

        //Category Screen Destination
        composable(route = AppRoutes.Category.route) {
            CategoryScreen(
                onTabSelected = onTabSelected,
                onBackClick = { navController.popBackStack() }
            )
        }

        //Wishlist Screen Destination
        composable(route = AppRoutes.Wishlist.route) {
            WishlistScreen(
                onTabSelected = onTabSelected,
                onBackClick = { navController.popBackStack() }
            )
        }

        //Profile Screen Destination
        composable(route = AppRoutes.Profile.route) {
            ProfileScreen(
                onTabSelected = onTabSelected,
                onBackClick = { navController.popBackStack() }
            )
        }

        //Notification Screen Destination
        composable(route = AppRoutes.Notification.route) {
            NotificationScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}