package com.satyamcreation.app.productdetail

import android.view.Surface
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.DataObject
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LineWeight
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.satyamcreation.app.R

import com.satyamcreation.app.home.BannerSlider
import com.satyamcreation.app.home.NewArrivalCard
import java.time.format.TextStyle


@Composable
fun ProductDetailScreen(onBackClick: () -> Boolean) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { ProductDetailScreenTopBar(onBackClick) },
        bottomBar = { ProductDetailScreenBottomBar()}
    ) {
        innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 8.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "product_image") {
                BannerSlider(
                    banners = remember {
                        listOf(
                            R.drawable.baby,
                            R.drawable.baby,
                            R.drawable.baby,
                            R.drawable.baby
                        )
                    }
                )
            }

            item(key = "product_details") {
                ProductInfo()
            }

            item(key = "product_description") {
                ProductDescription()
            }

            item(key = "product_specification") {
                ProductSpecification()
            }

            item(key = "related_product") {
                RelatedProduct()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreenTopBar(
    onBackClick: () -> Boolean
) {
    TopAppBar(
        title = {},
        navigationIcon = {
            IconButton(
                onClick = { onBackClick() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back to Home"
                )
            }
        },

        actions = {
            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Add to Wishlist"
                )
            }

            IconButton(
                onClick = {}
            ) {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = "Share Product"
                )
            }
        }
    )
}
@Composable
fun ProductDetailScreenBottomBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = {},
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Red
            ),

            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(
                width = 1.dp,
                color = Color.Red
            )
        ) {
            Icon(
                imageVector = Icons.Default.FavoriteBorder,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )

            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = "Add to Wishlist",
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Button(
            onClick = {},
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC107),
                contentColor = Color.Black
            ),

            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Whatsapp,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )

            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = "Contact to Order",
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun ProductInfo() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Teddy Bear",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "₹500",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "50% OFF",
                    modifier = Modifier.background(
                        color = Color(0xFFFFC107),
                        shape = RoundedCornerShape(12.dp)
                    ).padding(horizontal = 8.dp),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "In Stock",
                color = Color(0xFF2E7D32),
                modifier = Modifier.background(
                    color = Color(0xFFC8E6C9),
                    shape = RoundedCornerShape(12.dp)
                ).padding(horizontal = 8.dp),
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "M.R.P ₹1000",
            textDecoration = TextDecoration.LineThrough,
            color = Color.Gray
        )
    }
}

@Composable
fun ProductDescription() {
    var expanded by remember {
        mutableStateOf(false)
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        tonalElevation = 2.dp,
        border = BorderStroke(
            width = 1.dp,
            color = Color(0xFFE0E0E0)
        ),

        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Description,
                    contentDescription = "Product Description"
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Product Description",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged.",
                maxLines = if(expanded) Int.MAX_VALUE else 3,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 20.sp,
                color = Color.DarkGray
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = { expanded = !expanded }
                ) {
                    Text(
                        text = if (expanded) "Show Less" else "Show More",
                        color = Color(0xFFFFC107),
                    )
                }
            }
        }
    }
}

@Composable
fun ProductSpecification() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        tonalElevation = 2.dp,
        border = BorderStroke(
            width = 1.dp,
            color = Color(0xFFE0E0E0)
        ),

        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Product Specification"
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Product Specification",
                    fontWeight = FontWeight.Bold
                )
            }

            SpecificationItem(
                title = "Material",
                value = "Soft Plush Fabric",
                icon = Icons.Default.Image
            )

            SpecificationItem(
                title = "Color",
                value = "Cream & Red",
                icon = Icons.Default.ColorLens
            )

            SpecificationItem(
                title = "Size",
                value = "12 Inches (30CM)",
                icon = Icons.Default.FormatSize
            )

            SpecificationItem(
                title = "Weight",
                value = "350g",
                icon = Icons.Default.LineWeight
            )

            SpecificationItem(
                title = "Ideal For",
                value = "Gift and Decoration",
                icon = Icons.Default.CardGiftcard
            )
        }
    }
}

@Composable
fun SpecificationItem(
    title: String,
    value: String,
    icon: ImageVector
) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.weight(1f)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = title,
                fontWeight = FontWeight.Bold
            )
        }

        Row(
            modifier = Modifier.weight(1f)
        ) {
            Text(value)
        }
    }

    HorizontalDivider(
        thickness = 1.dp,
        color = Color(0xFFE0E0E0)
    )
}

@Composable
fun RelatedProduct() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        tonalElevation = 2.dp,
        border = BorderStroke(
            width = 1.dp,
            color = Color(0xFFE0E0E0)
        ),

        color = Color.White
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp)
        ) {
            Row() {
                Icon(
                    imageVector = Icons.Default.CardGiftcard,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(5.dp))

                Text("Related Products", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    count = 10,
                    key = { rowIndex -> "related_product_row_$rowIndex" }
                ) {
                    RelatedCard()
                }
            }
        }
    }
}

@Composable
fun RelatedCard() {
    Card(
        modifier = Modifier.width(140.dp)
            .height(180.dp),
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
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.baby),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth()
                    .height(120.dp),
                contentScale = ContentScale.Crop
            )

            Text("Teddy Bear", fontWeight = FontWeight.Bold)
            Text("$250", fontWeight = FontWeight.Bold)
        }
    }
}