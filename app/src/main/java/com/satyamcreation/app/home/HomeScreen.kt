package com.satyamcreation.app.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.satyamcreation.app.R

@Composable
fun HomeScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopBar() }
    ) {
        innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
        ) {
            SearchProduct()
            BannerSlider()
            ProductCategory()
            NewArrivals()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 25.sp
                        )
                    ) {
                        append("Satyam")
                    }

                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFFFC107),
                            fontSize = 25.sp
                        )
                    ) {
                        append("Creation")
                    }
                }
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

@Composable
fun SearchProduct() {
    Surface(
        modifier = Modifier.fillMaxWidth()
            .heightIn(min = 56.dp, max = 70.dp)
            .padding(horizontal = 15.dp, vertical = 8.dp),
        tonalElevation = 2.dp,
        shape = RoundedCornerShape(28.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search Icon",
                modifier = Modifier.padding(start = 10.dp)
            )

            TextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.weight(1f),
                singleLine = true,
                placeholder = { Text("Search Product") },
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
}

@Composable
fun BannerSlider() {
    val pagerState = rememberPagerState(pageCount = { 4 })
    Column() {
        HorizontalPager(
            state = pagerState
        ) {
                page ->
            when(page) {
                0 -> Banner(banner = R.drawable.banner1,)
                1 -> Banner(banner = R.drawable.banner2,)
                2 -> Banner(banner = R.drawable.banner3,)
                else -> Banner(banner = R.drawable.banner4,)
            }
        }

        Spacer(modifier = Modifier.height(5.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(space = 5.dp, alignment = Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(pagerState.pageCount) { index ->
                Box(
                    modifier = Modifier
                        .size(if(pagerState.currentPage == index) 10.dp else 5.dp)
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
fun Banner(
    banner: Int,
) {
    Card(
        modifier = Modifier.fillMaxWidth()
            .heightIn(min = 180.dp, max = 180.dp)
            .padding(horizontal = 13.dp, vertical = 10.dp),
        shape = RoundedCornerShape(15.dp)
    ) {
        Image(
            painter = painterResource(id = banner),
            contentDescription = "Banner Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
    }
}

@Composable
fun ProductCategory() {
    Column(
        modifier = Modifier.padding(10.dp)
    ) {
        Text(
            text = "Shop By Category"
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(space = 12.dp, alignment = Alignment.CenterHorizontally),
        ) {
            items(count = 4) {
                when {
                    it == 0 -> CategoryCard(id = R.drawable.toys)
                    it == 1 -> CategoryCard(id = R.drawable.gifts)
                    it == 2 -> CategoryCard(id = R.drawable.photo_frame)
                    it == 3 -> CategoryCard(id = R.drawable.products)
                }
            }
        }
    }
}

@Composable
fun CategoryCard(
    id: Int
) {
    Card(
        modifier = Modifier.size(150.dp)
            .border(2.dp, Color.Gray, shape = RoundedCornerShape(15.dp))
    ) {
        Image(
            painter = painterResource(id = id),
            contentDescription = "Toys Category",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun NewArrivals() {
    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(10.dp)
    ) {
        Text(
            text = "New Arrivals"
        )

        Spacer(modifier = Modifier.height(10.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(count = 16) { index ->
                NewArrivalCard(R.drawable.products)
            }
        }
    }
}

@Composable
fun NewArrivalCard(
    id: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth()
            .height(250.dp)
            .border(1.dp, Color.Gray, shape = RoundedCornerShape(15.dp))
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(id = R.drawable.tedy),
                contentDescription = "Toys Category",
                modifier = Modifier.size(170.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Teddy Bear", fontWeight = FontWeight.Bold)
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Add to Favourites"
                )
            }

            Text("$500", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}