package com.satyamcreation.app.presentation.common

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.satyamcreation.app.ui.theme.AppColors

@Composable
fun ImageSlider(
    images: List<Int>,
    onImageClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    aspectRatio: Float = 16f / 9f
) {
    if (images.isEmpty()) return

    val pagerState = rememberPagerState(pageCount = { images.size })

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        HorizontalPager(
            state = pagerState,
            pageSpacing = 12.dp,
            key = { page -> page }
        ) { page ->
            Banner(
                banner = images[page],
                onImageClick = { onImageClick(page) },
                modifier = Modifier.aspectRatio(aspectRatio)
            )
        }

        if (images.size > 1) {
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp),
                horizontalArrangement = Arrangement.spacedBy(
                    space = 6.dp,
                    alignment = Alignment.CenterHorizontally
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(images.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    val dotSize by animateDpAsState(
                        targetValue = if (isSelected) 10.dp else 6.dp,
                        label = "dot_size"
                    )
                    val dotColor by animateColorAsState(
                        targetValue = if (isSelected) AppColors.primary else AppColors.outlineVariant,
                        label = "dot_color"
                    )

                    Box(
                        modifier = Modifier
                            .size(dotSize)
                            .background(
                                color = dotColor,
                                shape = CircleShape
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun Banner(
    banner: Int,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onImageClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.surfaceVariant
        )
    ) {
        Image(
            painter = painterResource(id = banner),
            contentDescription = "Banner Image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}