package com.satyamcreation.app.presentation.productdetail

import android.annotation.SuppressLint
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.satyamcreation.app.ui.theme.AppColors
import com.satyamcreation.app.ui.theme.AppTypography
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.style.TextAlign
import coil.compose.AsyncImage
import com.satyamcreation.app.data.model.Product
import com.satyamcreation.app.presentation.common.ImageSlider
import com.satyamcreation.app.presentation.common.ProductViewModel
import com.satyamcreation.app.presentation.common.shimmerEffect
import com.satyamcreation.app.util.Resource

@Composable
fun ProductDetailScreen(
    onBackClick: () -> Unit,
    onRelatedProductClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    onShareClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {},
    onEnquireClick: () -> Unit = {},
    productId: String,
    productViewModel: ProductViewModel,
) {
    LaunchedEffect(productId) {
        productViewModel.fetchProductById(productId)
    }
    val productState by productViewModel.productDetailState.collectAsState()
    val categoryProductsState by productViewModel.categoryProductsState.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AppColors.background,
        topBar = {
            ProductDetailScreenTopBar(
                onBackClick = onBackClick,
                onShareClick = onShareClick,
                onFavoriteClick = onFavoriteClick
            )
        },

        bottomBar = {
            if(productState is Resource.Success) {
                ProductDetailScreenBottomBar(
                    onEnquireClick = onEnquireClick,
                    onFavoriteClick = onFavoriteClick
                )
            }
        }
    ) { innerPadding ->

        when(productState) {
            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(15.dp))
                        .shimmerEffect()
                ) {}
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = productState.message ?: "Error!",
                        style = AppTypography.bodyMedium,
                        color = AppColors.error
                    )
                }
            }

            is Resource.Success -> {
                val product = productState.data
                if(product != null) {
                    LaunchedEffect(product.categoryId) {
                        if (product.categoryId.isNotBlank()) {
                            productViewModel.fetchProductsByCategory(product.categoryId)
                        }
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentPadding = PaddingValues(vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item(key = "product_image") {
                            ImageSlider(
                                bannersImages = product.images,
                                modifier = Modifier.padding(horizontal = 16.dp),
                                aspectRatio = 1f,
                            )
                        }

                        item(key = "product_details") {
                            ProductInfo(
                                productName = product.productName,
                                sellingPrice = product.sellingPrice,
                                mrpPrice = product.mrpPrice,
                                discountPercentage = product.discountPercentage,
                                isInStock = product.inStock,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }

                        item(key = "product_description") {
                            ProductDescription(
                                description = product.description,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }

                        item(key = "product_specification") {
                            ProductSpecification(
                                material = product.material,
                                color = product.color,
                                size = product.size,
                                weight = product.weight,
                                idealFor = product.idealFor,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }

                        item(key = "related_product") {
                            RelatedProduct(
                                relatedProductsState = categoryProductsState,
                                currentProductId = product.productId,
                                onProductClick = onRelatedProductClick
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
private fun ProductDetailScreenTopBar(
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onShareClick: () -> Unit,
    isFavorite: Boolean = false
) {
    Column {
        TopAppBar(
            title = {},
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
                IconButton(onClick = onFavoriteClick) {
                    Icon(
                        imageVector = if (isFavorite) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = if (isFavorite) {
                            "Remove from Wishlist"
                        } else {
                            "Add to Wishlist"
                        },
                        tint = if (isFavorite) AppColors.error else AppColors.onSurface
                    )
                }

                IconButton(onClick = onShareClick) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share Product",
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

@Composable
private fun ProductDetailScreenBottomBar(
    onEnquireClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier,
    isFavorite: Boolean = false
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = AppColors.surface,
        shadowElevation = 6.dp
    ) {
        Column {
            HorizontalDivider(
                thickness = 1.dp,
                color = AppColors.outlineVariant
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, AppColors.error),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if(isFavorite) {
                            AppColors.error.copy(alpha = 0.08f)
                        } else {
                            AppColors.surface
                        },
                        contentColor = AppColors.error
                    )
                ) {
                    Icon(
                        imageVector = if(isFavorite) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = if(isFavorite) "Wishlisted" else "Add to Wishlist",
                        style = AppTypography.labelLarge,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Button(
                    onClick = onEnquireClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.primary,
                        contentColor = AppColors.onPrimary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Whatsapp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = "Contact to Order",
                        style = AppTypography.labelLarge,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductInfo(
    modifier: Modifier = Modifier,
    productName: String,
    sellingPrice: Double,
    mrpPrice: Double,
    discountPercentage: Double,
    isInStock: Boolean
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = productName,
            style = AppTypography.titleLarge,
            color = AppColors.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "₹%.0f".format(sellingPrice),
                    style = AppTypography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.onBackground,
                    maxLines = 1,
                    softWrap = false
                )


                Text(
                    text = "%.0f%%".format(discountPercentage),
                    style = AppTypography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.onPrimary,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier
                        .background(
                            color = AppColors.primary,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            val stockBgColor = if(isInStock) Color(0xFFC8E6C9) else AppColors.error.copy(alpha = 0.12f)
            val stockTextColor = if(isInStock) Color(0xFF2E7D32) else AppColors.error

            Text(
                text = if(isInStock) "In Stock" else "Out of Stock",
                style = AppTypography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = stockTextColor,
                maxLines = 1,
                softWrap = false,
                modifier = Modifier
                    .background(
                        color = stockBgColor,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }

        Text(
            text = "M.R.P. ₹%.0f".format(mrpPrice),
            style = AppTypography.bodyMedium,
            textDecoration = TextDecoration.LineThrough,
            color = AppColors.onSurfaceVariant
        )
    }
}

@Composable
private fun ProductDescription(
    modifier: Modifier = Modifier,
    description: String
) {
    if(description.isBlank()) return
    var expanded by remember { mutableStateOf(false) }
    var isTextOverflowing by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = AppColors.surface,
        contentColor = AppColors.onSurface,
        tonalElevation = 0.dp,
        border = BorderStroke(
            width = 1.dp,
            color = AppColors.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .animateContentSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = null,
                    tint = AppColors.onSurface,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Product Description",
                    style = AppTypography.titleMedium,
                    color = AppColors.onSurface
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                style = AppTypography.bodyMedium,
                color = AppColors.onSurfaceVariant,
                maxLines = if(expanded) Int.MAX_VALUE else 3,
                overflow = TextOverflow.Ellipsis,
                onTextLayout = { textLayoutResult ->
                    if (!expanded) {
                        isTextOverflowing = textLayoutResult.hasVisualOverflow
                    }
                }
            )

            if(isTextOverflowing || expanded) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = { expanded = !expanded },
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 0.dp)
                    ) {
                        Text(
                            text = if (expanded) "Show Less" else "Show More",
                            style = AppTypography.labelLarge,
                            color = AppColors.primary
                        )
                    }
                }
            }
        }
    }
}
data class SpecificationData( // This is a Part Time Helper Class
    val icon: ImageVector,
    val title: String,
    val value: String
)
@Composable
private fun ProductSpecification(
    modifier: Modifier = Modifier,
    material: String,
    color: String,
    size: String,
    weight: String,
    idealFor: String
) {
    val specifications: List<SpecificationData> = listOf(
        SpecificationData(Icons.Default.Layers, "Material", material),
        SpecificationData(Icons.Default.ColorLens, "Color", color),
        SpecificationData(Icons.Default.Straighten, "Size", size),
        SpecificationData(Icons.Default.Scale, "Weight", weight),
        SpecificationData(Icons.Default.CardGiftcard, "Ideal For", idealFor)
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = AppColors.surface,
        contentColor = AppColors.onSurface,
        tonalElevation = 0.dp,
        border = BorderStroke(
            width = 1.dp,
            color = AppColors.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = AppColors.onSurface,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Product Specification",
                    style = AppTypography.titleMedium,
                    color = AppColors.onSurface
                )
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = AppColors.outlineVariant.copy(alpha = 0.6f)
            )

            specifications.forEachIndexed { index, spec ->
                SpecificationItem(
                    icon = spec.icon,
                    title = spec.title,
                    value = spec.value
                )

                if (index < specifications.lastIndex) {
                    HorizontalDivider(
                        thickness = 0.5.dp,
                        color = AppColors.outlineVariant.copy(alpha = 0.4f)
                    )
                }
            }
        }
    }
}

@Composable
private fun SpecificationItem(
    icon: ImageVector,
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.weight(0.42f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AppColors.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = title,
                style = AppTypography.bodyMedium,
                color = AppColors.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Text(
            text = value,
            modifier = Modifier.weight(0.58f),
            style = AppTypography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = AppColors.onSurface
        )
    }
}

@Composable
private fun RelatedProduct(
    onProductClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    relatedProductsState: Resource<List<Product>>,
    currentProductId: String
) {
    when(relatedProductsState) {
        is Resource.Loading -> {}
        is Resource.Error -> {}
        is Resource.Success -> {
            val relatedProducts = (relatedProductsState.data ?: emptyList())
                .filter { it.productId != currentProductId }
                .take(10)

            if (relatedProducts.isEmpty()) return
            Column(
                modifier = modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CardGiftcard,
                        contentDescription = null,
                        tint = AppColors.onSurface,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Related Products",
                        style = AppTypography.titleMedium,
                        color = AppColors.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = relatedProducts,
                        key = { product -> "related_${product.productId}" }
                    ) { product ->
                        RelatedCard(
                            productId = product.productId,
                            thumbnail = product.thumbnail,
                            title = product.productName,
                            price = "₹%.0f".format(product.sellingPrice),
                            onCardClick = onProductClick
                        )
                    }
                }
            }
        }
    }

}

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
private fun RelatedCard(
    onCardClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = "Teddy Bear",
    price: String = "₹250",
    productId: String,
    thumbnail: String
) {
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val cardWidth = (screenWidth * 0.38f).coerceIn(130.dp, 165.dp)
    Column(
        modifier = modifier
            .width(cardWidth)
            .clip(RoundedCornerShape(12.dp))
            .clickable { onCardClick(productId) },
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            onClick = { onCardClick(productId) },
            modifier = modifier.fillMaxWidth()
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
                contentDescription = title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Text(
            text = title,
            style = AppTypography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = AppColors.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        )

        Text(
            text = price,
            style = AppTypography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = AppColors.onSurface,
            maxLines = 1,
            softWrap = false,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        )
    }
}