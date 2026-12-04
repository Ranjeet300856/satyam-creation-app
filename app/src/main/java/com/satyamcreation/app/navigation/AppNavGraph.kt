package com.satyamcreation.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.satyamcreation.app.home.HomeScreen
import com.satyamcreation.app.productdetail.ProductDetailScreen
import com.satyamcreation.app.productlist.ProductListingScreen
import com.satyamcreation.app.searchproduct.SearchProductScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController()
) {
    var categoryName by rememberSaveable {
        mutableStateOf("")
    }

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Home.route
    ) {
        //Home Screen Destination
        composable(
            route = AppRoutes.Home.route,
        ) {
            HomeScreen(
                onProductCategoryClick = { title ->
                    categoryName = title
                    navController.navigate(AppRoutes.ProductListing.route)
                },

                onCardClick = { navController.navigate(AppRoutes.ProductDetail.route) },
                onSearchClick = { navController.navigate(AppRoutes.SearchProduct.route)},
                onMenuClick = {},
                onNotificationClick = {}
            )
        }

        //Product Listing Screen Destination
        composable(
            route = AppRoutes.ProductListing.route,
        ) {
            ProductListingScreen(
                onBackClick = { navController.popBackStack() },
                categoryName = categoryName,
                onCardClick = { navController.navigate(AppRoutes.ProductDetail.route) }
            )
        }

        //Product Detail Screen Destination
        composable(
            route = AppRoutes.ProductDetail.route,
        ) {
            ProductDetailScreen(onBackClick = { navController.popBackStack() })
        }

        //Search Product Destination
        composable(
            route = AppRoutes.SearchProduct.route
        ) {
            SearchProductScreen(onBackClick = { navController.popBackStack() })
        }
    }
}