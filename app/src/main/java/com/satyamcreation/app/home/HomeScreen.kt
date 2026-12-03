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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.satyamcreation.app.R

@Composable
fun HomeScreen(
    onProductCategoryClick: (String) -> Unit,
    onCardClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopBar() },
        bottomBar = { BottomBar(
            selectedIndex = 0,
            onItemSelected = {}
        ) }
    ) {
        innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(space = 18.dp)
        ) {
            item(key = "search_product") { SearchProduct() }
            item(key = "banner_slider") { BannerSlider() }
            item(key = "product_category") {
                ProductCategory(
                    onProductCategoryClick
                )
            }
            newArrivalsSection(
                onCardClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    val primaryStyle = styledText(MaterialTheme.colorScheme.onSurface)
    val accentStyle = styledText(Color(0xFFFFC107))

    val titleText = remember(primaryStyle, accentStyle) {
        buildAnnotatedString {
            withStyle(style = primaryStyle) {
                append("Satyam")
            }
            withStyle(style = accentStyle) {
                append("Creation")
            }
        }
    }

    CenterAlignedTopAppBar(
        title = {
            Text(
                text = titleText
            )
        },

        navigationIcon = {
            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Navigation Drawer"
                )
            }
        },

        actions = {
            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notification Icon"
                )
            }
        }
    )
}

private fun styledText(
    color: Color
): SpanStyle {
    return SpanStyle(
        fontWeight = FontWeight.Bold,
        color = color,
        fontSize = 25.sp
    )
}

@Composable
fun BottomBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    val items = remember {
        listOf(
            Triple("Home", Icons.Filled.Home, Icons.Outlined.Home),
            Triple("Search", Icons.Filled.Search, Icons.Outlined.Search),
            Triple("Category", Icons.Filled.Category, Icons.Outlined.Category),
            Triple("Wishlist", Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder),
            Triple("Profile", Icons.Filled.Person, Icons.Outlined.Person)
        )
    }

    NavigationBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        items.forEachIndexed { index, (label, selectedIcon, unselectedIcon) ->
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
                        imageVector = if (isSelected) selectedIcon else unselectedIcon,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        text = label,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                alwaysShowLabel = true,

                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFFFFC107),
                    selectedTextColor = Color(0xFFFFC107),
                    indicatorColor = Color.Transparent,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}

@Composable
fun SearchProduct() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp),
        tonalElevation = 2.dp,
        shape = RoundedCornerShape(28.dp)
    ) {
        TextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = { Text("Search Product") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon"
                )
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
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
    }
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
            Banner(banner = banners[page])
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
    banner: Int
) {
    Card(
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
        Text(
            text = "Shop By Category",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )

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