package com.satyamcreation.app.presentation.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.satyamcreation.app.presentation.common.BottomBar
import com.satyamcreation.app.ui.theme.AppColors
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Login
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.satyamcreation.app.R
import com.satyamcreation.app.ui.theme.AppTypography

@Composable
fun ProfileScreen(
    onBackClick: () -> Boolean,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            BottomBar(
                selectedIndex = 4,
                onItemSelected = onTabSelected
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.bg),
                contentDescription = "Background Image",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.app_logo),
                    contentDescription = "App Logo",
                    modifier = Modifier.size(180.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Welcome to Satyam Creation",
                    style = AppTypography.titleLarge,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                ProfileActionButton(
                    onButtonClick = {},
                    buttonText = "Login",
                    buttonIcon = Icons.Default.Login,
                    contentDescription = "Login"
                )

                Spacer(modifier = Modifier.height(12.dp))

                ProfileActionButton(
                    onButtonClick = {},
                    buttonText = "Create Account",
                    buttonIcon = Icons.Default.AccountCircle,
                    contentDescription = "Create a new account",
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.surface,
                        contentColor = AppColors.onSurface
                    )
                )
            }
        }
    }
}

@Composable
fun ProfileActionButton(
    modifier: Modifier = Modifier,
    onButtonClick: () -> Unit,
    buttonText: String,
    buttonIcon: ImageVector,
    contentDescription: String,
    colors: ButtonColors = ButtonDefaults.buttonColors(
        containerColor = AppColors.primary,
        contentColor = AppColors.onPrimary
    )
) {
    Button(
        onClick = onButtonClick,
        modifier = modifier
            .widthIn(max = 400.dp)
            .fillMaxWidth()
            .heightIn(min = 50.dp),
        colors = colors,
        border = BorderStroke(
            width = 1.dp,
            color = AppColors.primary
        )
    ) {
        Icon(
            imageVector = buttonIcon,
            contentDescription = contentDescription
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = buttonText)
    }
}