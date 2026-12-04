package com.satyamcreation.app.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.res.painterResource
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.satyamcreation.app.R
import com.satyamcreation.app.ui.theme.AppColors
import com.satyamcreation.app.ui.theme.AppTypography

@Composable
fun HomeScreen(
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onSearchClick: () -> Unit,
    onProductCategoryClick: (String) -> Unit,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                onItemSelected = {}
            )
        }
    ) {
        innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 12.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp,
                start = 16.dp,
                end = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(space = 18.dp)
        ) {
            item(key = "search_product") { SearchBarPlaceholder(onSearchClick = onSearchClick) }
            item(key = "banner_slider") { BannerSlider(onProductCategoryClick = onProductCategoryClick) }
            item(key = "product_category") { ProductCategory(onProductCategoryClick = onProductCategoryClick) }
            newArrivalsSection(onCardClick = onCardClick)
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

data class BottomNavItem(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@Composable
fun BottomBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = remember {
        listOf(
            BottomNavItem("Home", Icons.Filled.Home, Icons.Outlined.Home),
            BottomNavItem("Search", Icons.Filled.Search, Icons.Outlined.Search),
            BottomNavItem("Categories", Icons.Filled.Category, Icons.Outlined.Category),
            BottomNavItem("Wishlist", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
            BottomNavItem("Profile", Icons.Filled.Person, Icons.Outlined.Person)
        )
    }

    Column(modifier = modifier.fillMaxWidth()) {
        HorizontalDivider(
            thickness = 1.dp,
            color = AppColors.outlineVariant
        )

        NavigationBar(
            modifier = Modifier.fillMaxWidth(),
            containerColor = AppColors.surface,
            tonalElevation = 0.dp
        ) {
            items.forEachIndexed { index, item ->
                val isSelected = selectedIndex == index

                NavigationBarItem(
                    selected = isSelected,
                    onClick = {
                        if (!isSelected) {
                            onItemSelected(index)
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = AppTypography.labelSmall,
                            maxLines = 1,
                            softWrap = false,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    alwaysShowLabel = true,

                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = AppColors.onPrimaryContainer,
                        selectedTextColor = AppColors.onSurface,
                        indicatorColor = AppColors.primaryContainer,
                        unselectedIconColor = AppColors.onSurfaceVariant,
                        unselectedTextColor = AppColors.onSurfaceVariant
                    )
                )
            }
        }
    }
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
fun BannerSlider(
    banners: List<Int> = remember {
        listOf(
            R.drawable.banner1,
            R.drawable.banner2,
            R.drawable.banner3,
            R.drawable.banner4
        )
    },
    onProductCategoryClick: (String) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { banners.size })
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        HorizontalPager(
            state = pagerState,
            pageSpacing = 12.dp,
            key = { page -> page }
        ) {
            page ->
            Banner(banner = banners[page], onProductCategoryClick = onProductCategoryClick)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp),
            horizontalArrangement = Arrangement.spacedBy(space = 5.dp, alignment = Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(pagerState.pageCount) { index ->
                Box(
                    modifier = Modifier
                        .size(if (pagerState.currentPage == index) 10.dp else 5.dp)
                        .background(
                            color = if (pagerState.currentPage == index)
                                Color(0xFFFFC107)
                            else
                                Color.LightGray,
                            shape = CircleShape
                        )
                )
            }
        }
    }
}

@Composable
private fun Banner(
    banner: Int,
    onProductCategoryClick: (String) -> Unit
) {
    Card(
        onClick = { onProductCategoryClick("") },
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16.9f / 9f),
        shape = RoundedCornerShape(15.dp)
    ) {
        Image(
            painter = painterResource(id = banner),
            contentDescription = "Banner Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun ProductCategory(
    onProductCategoryClick: (String) -> Unit
) {
    val categories = remember {
        listOf(
            R.drawable.toys to "Toys",
            R.drawable.gifts to "Gifts",
            R.drawable.photo_frame to "Photo Frame",
            R.drawable.products to "Products"
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Shop By Category",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            TextButton(onClick = {}) {
                Text(
                    text = "View All",
                    color = Color(0xFFFFC107)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(space = 12.dp)
        ) {
            items(
                items = categories,
                key = { it.first }
            ) { (imageRes, title) ->
                CategoryCard(
                    id = imageRes,
                    description = "$title Category",
                    onProductCategoryClick = { onProductCategoryClick(title) }
                )
            }
        }
    }
}

@Composable
private fun CategoryCard(
    id: Int,
    description: String,
    onProductCategoryClick: (String) -> Unit,
) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .aspectRatio(1f)
            .clickable { onProductCategoryClick(description) },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 2.dp
        ),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        border = BorderStroke(
            width = 1.dp,
            color = Color(0xFFE0E0E0)
        )
    ) {
        Image(
            painter = painterResource(id = id),
            contentDescription = description,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

fun LazyListScope.newArrivalsSection(onCardClick: () -> Unit) {
    item(key = "new_arrivals_header") {
        Text(
            text = "New Arrivals",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
    }

    items(
        count = 10,
        key = { rowIndex -> "new_arrival_row_$rowIndex" }
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            NewArrivalCard(
                imageRes = R.drawable.tedy,
                title = "Teddy Bear and Gifts",
                price = "₹500",
                modifier = Modifier.weight(1f),
                onCardClick = onCardClick
            )
            NewArrivalCard(
                imageRes = R.drawable.tedy,
                title = "Teddy Bear and Gifts",
                price = "₹500",
                modifier = Modifier.weight(1f),
                onCardClick = onCardClick
            )
        }
    }
}

@Composable
fun NewArrivalCard(
    @DrawableRes imageRes: Int,
    title: String,
    price: String,
    modifier: Modifier = Modifier,
    isFavorite: Boolean = false,
    onCardClick: () -> Unit
) {
    Card(
        onClick = { onCardClick() },
        modifier = modifier.aspectRatio(0.60f),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        ),
        border = BorderStroke(1.dp, color = Color(0xFFE0E0E0))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, color = Color(0xFFE0E0E0), shape = RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )

                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Add to Favourites",
                    tint = if (isFavorite) Color.Red else Color.Gray,
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                )
            }

            Text(
                text = price,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Button(
                onClick = { onCardClick() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFC107),
                    contentColor = Color.Black
                )
            ) {
                Text(
                    text = "View Details",
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}