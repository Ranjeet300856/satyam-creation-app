package com.satyamcreation.app.presentation.signup

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.satyamcreation.app.ui.theme.AppColors
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.satyamcreation.app.ui.theme.AppTypography

@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    signUpViewModel: SignUpViewModel
) {
    val uiState by signUpViewModel.uiState.collectAsState()
    val onSurfaceColor = AppColors.onSurface
    val primaryColor = AppColors.primary
    val headingText = remember(onSurfaceColor, primaryColor) {
        buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    color = onSurfaceColor,
                    fontWeight = FontWeight.SemiBold
                )
            ) {
                append("Create Your\n")
            }
            withStyle(
                style = SpanStyle(
                    color = primaryColor,
                    fontWeight = FontWeight.Bold
                )
            ) {
                append("New Customer Account")
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = { SignUpScreenTopBar(onBackClick) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = headingText,
                modifier = Modifier
                    .widthIn(max = 450.dp)
                    .fillMaxWidth(),
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                lineHeight = 38.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            InputField(
                value = uiState.fullName,
                onValueChange = signUpViewModel::onFullNameChange,
                label = "Full Name",
                placeholder = "Customer Name",
                leadingIcon = Icons.Default.Person,
                keyboardType = KeyboardType.Text,
                errorMessage = uiState.fullNameError
            )

            InputField(
                value = uiState.phoneNumber,
                onValueChange = signUpViewModel::onPhoneNumberChange,
                label = "Phone Number",
                placeholder = "Enter Phone Number",
                leadingIcon = Icons.Default.Call,
                keyboardType = KeyboardType.Phone,
                errorMessage = uiState.phoneNumberError
            )

            InputField(
                value = uiState.email,
                onValueChange = signUpViewModel::onEmailChange,
                label = "Email",
                placeholder = "Enter Email",
                leadingIcon = Icons.Default.Email,
                keyboardType = KeyboardType.Email,
                errorMessage = uiState.emailError
            )

            InputField(
                value = uiState.password,
                onValueChange = signUpViewModel::onPasswordChange,
                label = "Password",
                placeholder = "Enter Password",
                leadingIcon = Icons.Default.Lock,
                keyboardType = KeyboardType.Password,
                visualTransformation = if(uiState.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                errorMessage = uiState.passwordError,
                trailingIcon = {
                    IconButton(
                        onClick = { signUpViewModel.togglePasswordVisibility() }
                    ) {
                        Icon(
                            imageVector = if(uiState.isPasswordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                            contentDescription = "Toggle Password Visibility"
                        )
                    }
                }
            )

            InputField(
                value = uiState.confirmPassword,
                onValueChange = signUpViewModel::onConfirmPasswordChange,
                label = "Confirm Password",
                placeholder = "Confirm Password",
                leadingIcon = Icons.Default.Lock,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
                visualTransformation = if(uiState.isConfirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                errorMessage = uiState.confirmPasswordError,
                trailingIcon = {
                    IconButton(
                        onClick = { signUpViewModel.toggleConfirmPasswordVisibility() }
                    ) {
                        Icon(
                            imageVector = if (uiState.isConfirmPasswordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                            contentDescription = "Toggle Confirm Password Visibility"
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(4.dp))

            uiState.generalError?.let { error ->
                Text(
                    text = error,
                    color = AppColors.error,
                    style = AppTypography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                )
            }

            if(uiState.isSignUpSuccessful) {
                Text(
                    text = "Account created successfully!",
                    color = AppColors.primary,
                    style = AppTypography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                )
            }

            Button(
                onClick = { signUpViewModel.validateForm() },
                modifier = Modifier
                    .widthIn(max = 450.dp)
                    .fillMaxWidth()
                    .heightIn(min = 50.dp),
                border = BorderStroke(
                    width = 1.dp,
                    color = AppColors.primary
                ),
                enabled = !uiState.isLoading
            ) {
                if(uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Sign Up")
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account?",
                    color = AppColors.onSurface
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Login",
                    color = AppColors.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreenTopBar(onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = "Sign Up",
                color = AppColors.onSurface
            )
        },
        navigationIcon = {
            IconButton(
                onClick = { onBackClick() }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = AppColors.onSurface
                )
            }
        }
    )
}

@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    leadingIcon: ImageVector,
    keyboardType: KeyboardType,
    modifier: Modifier = Modifier,
    imeAction: ImeAction = ImeAction.Next,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    errorMessage: String? = null,
    trailingIcon: (@Composable () -> Unit)? = null
) {
    val focusManager = LocalFocusManager.current
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier
            .widthIn(max = 450.dp)
            .fillMaxWidth(),
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        leadingIcon = {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                tint = AppColors.primary
            )
        },
        singleLine = true,
        isError = errorMessage != null,
        supportingText = {
            errorMessage?.let {
                Text(text = it)
            }
        },
        trailingIcon = trailingIcon,
        shape = RoundedCornerShape(12.dp),
        visualTransformation = visualTransformation,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = AppColors.surface,
            unfocusedContainerColor = AppColors.surface,
            cursorColor = AppColors.primary,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),

        keyboardActions = KeyboardActions(
            onNext = {
                focusManager.moveFocus(FocusDirection.Down)
            },
            onDone = {
                focusManager.clearFocus()
            }
        )
    )
}