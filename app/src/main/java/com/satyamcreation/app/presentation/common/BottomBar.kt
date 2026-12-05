package com.satyamcreation.app.presentation.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.satyamcreation.app.ui.theme.AppColors
import com.satyamcreation.app.ui.theme.AppTypography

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