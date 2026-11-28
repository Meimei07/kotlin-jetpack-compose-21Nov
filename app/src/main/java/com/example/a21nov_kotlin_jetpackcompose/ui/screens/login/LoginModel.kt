package com.example.a21nov_kotlin_jetpackcompose.ui.screens.login

data class LoginModel(
    val email: String = "",
    val password: String = "",
    var isLoginSuccess: Boolean = false,
) {
    val isLoginEnable: Boolean
        get() = email.isNotBlank() && password.length > 6
}
