package com.CreateSofwareInc.midication.feature.register.presentation.viewmodels

data class RegisterState (
    val  name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmpassword: String = "",
    val error: String = "",
    val isLoading: Boolean = false
)