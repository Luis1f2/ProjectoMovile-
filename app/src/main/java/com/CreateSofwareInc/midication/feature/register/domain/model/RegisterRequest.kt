package com.CreateSofwareInc.midication.feature.register.domain.model

data class RegisterRequest (
    val name: String,
    val email: String,
    val password: String,
    val confirmPassword: String
)