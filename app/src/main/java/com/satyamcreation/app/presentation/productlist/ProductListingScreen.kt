package com.satyamcreation.app.presentation.productlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.satyamcreation.app.R
import com.satyamcreation.app.presentation.common.ProductCard
import com.satyamcreation.app.presentation.common.ProductViewModel
import com.satyamcreation.app.ui.theme.AppColors
import com.satyamcreation.app.ui.theme.AppTypography

@Composable
fun ProductListingScreen(
    categoryName: String,
    onBackClick: () -> Unit,
    onSearchClick: () -> Unit,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier,
    onFavoriteClick: () -> Unit = {},
    productViewModel: ProductViewModel
) {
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
    ) {
        innerPadding ->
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
                count = 10,
                key = { index -> "product_$index" }
            ) {
                //ProductCard(
                //    imageRes = R.drawable.tedy,
                //    title = "Teddy Bear and Gifts",
                //    price = "₹500",
                //    onCardClick = onCardClick,
                //    onFavoriteClick = onFavoriteClick,
                //)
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