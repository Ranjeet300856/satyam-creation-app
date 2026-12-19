package com.satyamcreation.app.presentation.signup

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SignUpViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    // Full Name
    fun onFullNameChange(value: String) {
        _uiState.update {
            it.copy(
                fullName = value,
                fullNameError = null,
                generalError = null,
                isSignUpSuccessful = false
            )
        }
    }

    // Phone Number
    fun onPhoneNumberChange(value: String) {
        _uiState.update {
            it.copy(
                phoneNumber = value,
                phoneNumberError = null,
                generalError = null,
                isSignUpSuccessful = false
            )
        }
    }

    // Email
    fun onEmailChange(value: String) {
        _uiState.update {
            it.copy(
                email = value,
                emailError = null,
                generalError = null,
                isSignUpSuccessful = false
            )
        }
    }

    // Password
    fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                password = value,
                passwordError = null,
                generalError = null,
                isSignUpSuccessful = false
            )
        }
    }

    // Confirm Password
    fun onConfirmPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                confirmPassword = value,
                confirmPasswordError = null,
                generalError = null,
                isSignUpSuccessful = false
            )
        }
    }

    // Password Visibility
    fun togglePasswordVisibility() {
        _uiState.update {
            it.copy(
                isPasswordVisible = !it.isPasswordVisible
            )
        }
    }

    // Confirm Password Visibility
    fun toggleConfirmPasswordVisibility() {
        _uiState.update {
            it.copy(
                isConfirmPasswordVisible = !it.isConfirmPasswordVisible
            )
        }
    }

    fun validateForm(): Boolean {
        val state = _uiState.value

        // Full Name Validation
        val name = state.fullName.trim()
        val fullNameError = when {
            name.isBlank() -> "Full Name is required"
            name.length < 3 -> "Name must contain at least 3 characters"
            !name.matches(Regex("^[\\p{L} .'-]+$")) -> "Name contains invalid characters"
            else -> null
        }

        // Phone Number Validation
        val phone = state.phoneNumber.trim()
        val phoneNumberError = when {
            phone.isBlank() -> "Phone Number is required"
            !phone.matches(Regex("^[0-9]{10}$")) -> "Enter a valid 10-digit phone number"
            else -> null
        }

        // Email Validation
        val email = state.email.trim()
        val emailError = when {
            email.isBlank() -> "Email is required"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Enter a valid email address"
            else -> null
        }

        // Password Validation
        val passwordError = when {
            state.password.isBlank() -> "Password is required"
            state.password.length < 8 -> "Password must contain at least 8 characters"
            !state.password.any { it.isUpperCase() } -> "Password must contain an uppercase letter"
            !state.password.any { it.isLowerCase() } -> "Password must contain a lowercase letter"
            !state.password.any { it.isDigit() } -> "Password must contain a number"
            !state.password.any { !it.isLetterOrDigit() && !it.isWhitespace() } -> "Password must contain a special character"
            state.password.any { it.isWhitespace() } -> "Password must not contain spaces"
            else -> null
        }

        // Confirm Password Validation
        val confirmPasswordError = when {
            state.confirmPassword.isBlank() -> "Please confirm your password"
            state.password != state.confirmPassword -> "Passwords do not match"
            else -> null
        }

        // Update UI State
        _uiState.update {
            it.copy(
                fullNameError = fullNameError,
                phoneNumberError = phoneNumberError,
                emailError = emailError,
                passwordError = passwordError,
                confirmPasswordError = confirmPasswordError
            )
        }

        return fullNameError == null &&
                phoneNumberError == null &&
                emailError == null &&
                passwordError == null &&
                confirmPasswordError == null
    }

    // General Error
    fun setGeneralError(message: String?) {
        _uiState.update {
            it.copy(generalError = message)
        }
    }

    // Clear All Errors
    fun clearErrors() {
        _uiState.update {
            it.copy(
                fullNameError = null,
                phoneNumberError = null,
                emailError = null,
                passwordError = null,
                confirmPasswordError = null,
                generalError = null
            )
        }
    }

    // Sign Up Success
    fun setSignUpSuccess() {
        _uiState.update {
            it.copy(
                isSignUpSuccessful = true,
                generalError = null
            )
        }
    }

    // Start Loading
    fun startLoading() {
        _uiState.update {
            it.copy(
                isLoading = true,
                generalError = null
            )
        }
    }

    // Stop Loading
    fun stopLoading() {
        _uiState.update {
            it.copy(isLoading = false)
        }
    }
}