package com.satyamcreation.app.presentation.navigation

import androidx.compose.runtime.Composable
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
import com.satyamcreation.app.presentation.signup.SignUpScreen
import com.satyamcreation.app.presentation.signup.SignUpViewModel
import com.satyamcreation.app.presentation.wishlist.WishlistScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val productViewModel: ProductViewModel = viewModel()
    val signUpViewModel: SignUpViewModel = viewModel()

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
                onProductCategoryClick = { categoryId, categoryName ->
                    navController.navigate(AppRoutes.ProductListing.createRoute(categoryId, categoryName))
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
        composable(
            route = AppRoutes.ProductListing.route,
            arguments = listOf(
                navArgument("categoryId") { type = NavType.StringType },
                navArgument("categoryName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId") ?: ""
            val categoryName = backStackEntry.arguments?.getString("categoryName") ?: "Products"
            ProductListingScreen(
                onBackClick = { navController.popBackStack() },
                categoryId = categoryId,
                categoryName = categoryName,
                onCardClick = { productId ->
                    navController.navigate(AppRoutes.ProductDetail.createRoute(productId))
                },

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
                onRelatedProductClick = { clickedRelatedId ->
                    navController.navigate(AppRoutes.ProductDetail.createRoute(clickedRelatedId))
                },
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
                onSignUpClick = { navController.navigate(AppRoutes.SignUp.route)}
            )
        }

        //SignUp Screen Destination
        composable(route = AppRoutes.SignUp.route) {
            SignUpScreen(
                onBackClick = { navController.popBackStack() },
                signUpViewModel = signUpViewModel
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