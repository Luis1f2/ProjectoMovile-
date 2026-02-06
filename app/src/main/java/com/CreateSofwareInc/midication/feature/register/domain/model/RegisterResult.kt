package com.CreateSofwareInc.midication.feature.register.domain.model

sealed class RegisterResult {
    data object Success: RegisterResult()
    data class Error(val message: String) : RegisterResult()

}