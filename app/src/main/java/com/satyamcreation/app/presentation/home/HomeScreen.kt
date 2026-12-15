package com.satyamcreation.app.presentation.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.satyamcreation.app.data.model.Banner
import com.satyamcreation.app.data.model.Category
import com.satyamcreation.app.data.model.Product
import com.satyamcreation.app.presentation.common.BottomBar
import com.satyamcreation.app.presentation.common.ImageSlider
import com.satyamcreation.app.presentation.common.ProductCard
import com.satyamcreation.app.presentation.common.ProductViewModel
import com.satyamcreation.app.presentation.common.shimmerEffect
import com.satyamcreation.app.ui.theme.AppColors
import com.satyamcreation.app.ui.theme.AppTypography
import com.satyamcreation.app.util.Resource

@Composable
fun HomeScreen(
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onSearchClick: () -> Unit,
    onProductCategoryClick: (String, String) -> Unit,
    onViewAllClick: () -> Unit,
    onCardClick: (String) -> Unit,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel
) {
    val bannersState by productViewModel.bannersState.collectAsState()
    val categoriesState by productViewModel.categoriesState.collectAsState()
    val productsState by productViewModel.productsState.collectAsState()
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopBar(
                onMenuClick = onMenuClick,
                onNotificationClick = onNotificationClick
            )
        },

        bottomBar = {
            BottomBar(
                selectedIndex = 0,
                onItemSelected = onTabSelected
            )
        }
    ) {
        innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 12.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(space = 18.dp)
        ) {
            item(key = "search_product") {
                SearchBarPlaceholder(
                    onSearchClick = onSearchClick,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item(key = "banner_slider") {
                ImageSliderHome(
                    bannersState = bannersState,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }

            item(key = "product_category") {
                ProductCategory(
                    categoriesState = categoriesState,
                    onProductCategoryClick = onProductCategoryClick,
                    onViewAllClick = onViewAllClick,
                    onRetry = { productViewModel.fetchAllCategories() }
                )
            }

            newArrivalsSection(
                onCardClick = onCardClick,
                productsState = productsState
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val onSurfaceColor = AppColors.onSurface
    val primaryColor = AppColors.primary
    val baseTextStyle = AppTypography.titleLarge.toSpanStyle()

    val titleText = remember(onSurfaceColor, primaryColor, baseTextStyle) {
        buildAnnotatedString {
            withStyle(style = baseTextStyle.copy(color = onSurfaceColor)) {
                append("Satyam")
            }
            withStyle(style = baseTextStyle.copy(color = primaryColor)) {
                append("Creation")
            }
        }
    }

    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = titleText,
                maxLines = 1
            )
        },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Open Menu",
                    tint = onSurfaceColor
                )
            }
        },
        actions = {
            IconButton(onClick = onNotificationClick) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = onSurfaceColor
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AppColors.surface,
            scrolledContainerColor = AppColors.surface
        )
    )
}

@Composable
fun SearchBarPlaceholder(
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onSearchClick,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp),
        shape = CircleShape,
        color = AppColors.surface,
        border = BorderStroke(1.dp, AppColors.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search Products",
                tint = AppColors.onSurfaceVariant
            )

            Text(
                text = "Search gifts, frames, toys...",
                style = AppTypography.bodyMedium,
                color = AppColors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun ImageSliderHome(
    bannersState: Resource<List<Banner>>,
    modifier: Modifier = Modifier
) {
    when(bannersState) {
        is Resource.Loading -> {
            Box(
                modifier = modifier.fillMaxWidth()
                    .aspectRatio(16f/ 9f)
                    .clip(RoundedCornerShape(15.dp))
                    .shimmerEffect()
            )
        }

        is Resource.Success -> {
            ImageSlider(
                bannersImages = bannersState.data?.map { it.bannerImage } ?: emptyList(),
                modifier = modifier
            )
        }

        is Resource.Error -> {}
    }
}

@Composable
fun ProductCategory(
    onViewAllClick: () -> Unit,
    onProductCategoryClick: (String, String) -> Unit,
    modifier: Modifier = Modifier,
    categoriesState: Resource<List<Category>>,
    onRetry: () -> Unit
) {
    if(categoriesState is Resource.Success && categoriesState.data.isNullOrEmpty()) {
        return
    }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Shop By Category",
                style = AppTypography.titleMedium,
                color = AppColors.onBackground
            )

            if(categoriesState is Resource.Success) {
                TextButton(
                    onClick = { onViewAllClick() },
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    Text(
                        text = "View All",
                        style = AppTypography.labelLarge,
                        color = AppColors.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when(categoriesState) {
            is Resource.Loading -> {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    userScrollEnabled = false
                ) {
                    items(4) {
                        CategoryCardShimmer()
                    }
                }
            }

            is Resource.Success -> {
                val categories = categoriesState.data ?: emptyList()
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(space = 12.dp)
                ) {
                    items(
                        items = categories,
                        key = { category -> category.categoryId }
                    ) {
                        CategoryCard(
                            id = it.categoryId,
                            name = it.categoryName,
                            description = it.description,
                            thumbnail = it.thumbnail,
                            modifier = Modifier.weight(1f),
                            onCategoryClick = onProductCategoryClick
                        )
                    }
                }
            }

            is Resource.Error -> {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AppColors.surfaceVariant.copy(alpha = 0.4f)
                    ),
                    border = BorderStroke(1.dp, AppColors.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = categoriesState.message ?: "Category couldn't be loaded!",
                            style = AppTypography.bodyMedium,
                            color = AppColors.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        TextButton(onClick = onRetry) {
                            Text(
                                text = "Retry",
                                color = AppColors.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryCard(
    modifier: Modifier = Modifier,
    id: String,
    description: String,
    name: String,
    thumbnail: String,
    onCategoryClick: (String, String) -> Unit
) {
    Column(
        modifier = modifier
            .size(width = 130.dp, height = 150.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            onClick = {
                onCategoryClick(id, name)
            },
            modifier = modifier
                .width(130.dp)
                .aspectRatio(1f),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = 2.dp
            ),

            colors = CardDefaults.cardColors(
                containerColor = AppColors.surface
            ),

            border = BorderStroke(
                width = 1.dp,
                color = AppColors.outlineVariant
            )
        ) {
            AsyncImage(
                model = thumbnail,
                contentDescription = description,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = name,
            style = AppTypography.labelLarge,
            color = AppColors.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun CategoryCardShimmer(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .size(width = 130.dp, height = 150.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .width(130.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .shimmerEffect()
        )
        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .width(80.dp)
                .height(10.dp)
                .clip(RoundedCornerShape(4.dp))
                .shimmerEffect()
        )
    }
}

fun LazyListScope.newArrivalsSection(
    onCardClick: (String) -> Unit,
    onFavoriteClick: () -> Unit = {},
    productsState: Resource<List<Product>>
) {
    item(key = "new_arrivals_header") {
        Text(
            text = "New Arrivals",
            style = AppTypography.titleMedium,
            color = AppColors.onBackground,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
    }

    when(productsState) {
        is Resource.Loading -> {
            item(key = "new_arrivals_loading") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.75f)
                        .clip(RoundedCornerShape(12.dp))
                        .shimmerEffect(),
                ) {}
            }
        }

        is Resource.Success -> {
            val products = productsState.data ?: emptyList()
            if (products.isEmpty()) {
                item(key = "new_arrivals_empty") {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No products available",
                            style = AppTypography.bodyMedium,
                            color = AppColors.onSurfaceVariant
                        )
                    }
                }
            } else {
                val rows = products.chunked(2)
                items(
                    items = rows,
                    key = { rowProducts -> "row_${rowProducts.first().productId}" }
                ) { rowProducts ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val firstProduct = rowProducts[0]
                        ProductCard(
                            productId = firstProduct.productId,
                            productName = firstProduct.productName,
                            sellingPrice = "₹%.0f".format(firstProduct.sellingPrice),
                            thumbnail = firstProduct.thumbnail,
                            modifier = Modifier.weight(1f),
                            onCardClick = onCardClick,
                            onFavoriteClick = onFavoriteClick
                        )

                        if (rowProducts.size > 1) {
                            val secondProduct = rowProducts[1]
                            ProductCard(
                                productId = secondProduct.productId,
                                productName = secondProduct.productName,
                                sellingPrice = "₹%.0f".format(secondProduct.sellingPrice),
                                thumbnail = secondProduct.thumbnail,
                                modifier = Modifier.weight(1f),
                                onCardClick = onCardClick,
                                onFavoriteClick = onFavoriteClick,
                            )
                        } else {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        is Resource.Error -> {
            item(key = "new_arrivals_error") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = productsState.message ?: "Failed to load products",
                        style = AppTypography.bodyMedium,
                        color = AppColors.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = {}) {
                        Text(text = "Retry")
                    }
                }
            }
        }
    }
}