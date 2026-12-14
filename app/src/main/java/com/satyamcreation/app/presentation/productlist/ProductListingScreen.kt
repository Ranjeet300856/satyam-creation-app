package com.satyamcreation.app.presentation.productlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.satyamcreation.app.presentation.common.ProductCard
import com.satyamcreation.app.presentation.common.ProductViewModel
import com.satyamcreation.app.ui.theme.AppColors
import com.satyamcreation.app.ui.theme.AppTypography
import com.satyamcreation.app.util.Resource
import kotlin.collections.first

@Composable
fun ProductListingScreen(
    categoryId: String,
    categoryName: String,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit,
    onCardClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onFavoriteClick: () -> Unit = {},
    productViewModel: ProductViewModel
) {
    LaunchedEffect(categoryId) {
        productViewModel.fetchProductsByCategory(categoryId)
    }

    val state by productViewModel.categoryProductsState.collectAsState()
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AppColors.background,
        topBar = {
            ProductListingScreenTopBar(
                onBackClick = onBackClick,
                onSearchClick = onSearchClick,
                categoryName = categoryName
            )
        }
    ) { innerPadding ->
        when(state) {
            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.message ?: "Error loading products",
                        color = AppColors.error
                    )
                }
            }

            is Resource.Success -> {
                val products = state.data ?: emptyList()
                if (products.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Is category me abhi koi product nahi hai",
                            style = AppTypography.bodyLarge,
                            color = AppColors.onSurfaceVariant
                        )
                    }
                } else {
                    LazyVerticalGrid(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(
                            items = products,
                            key = { product -> product.productId }
                        ) { product ->
                            ProductCard(
                                productId = product.productId,
                                productName = product.productName,
                                sellingPrice = "₹%.0f".format(product.sellingPrice),
                                thumbnail = product.thumbnail,
                                onCardClick = onCardClick,
                                onFavoriteClick = onFavoriteClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductListingScreenTopBar(
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit,
    categoryName: String,
) {
    Column {
        TopAppBar(
            title = {
                Text(
                    text = categoryName,
                    style = AppTypography.titleLarge,
                    color = AppColors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = AppColors.onSurface
                    )
                }
            },
            actions = {
                IconButton(onClick = onSearchClick) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Product",
                        tint = AppColors.onSurface
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = AppColors.surface
            )
        )

        HorizontalDivider(
            thickness = 1.dp,
            color = AppColors.outlineVariant
        )
    }
}