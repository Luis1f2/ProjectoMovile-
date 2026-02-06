package com.CreateSofwareInc.midication.feature.register.presentation.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterRequest
import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterResult
import com.CreateSofwareInc.midication.feature.register.domain.usecase.RegisterUserUseCase

class RegisterViewModel(
    private val registerUserUseCase: RegisterUserUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state: StateFlow<RegisterState> = _state.asStateFlow()

    fun onNameChange(value: String) {
        _state.update { it.copy(name = value) }
    }

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value) }
    }

    fun onConfirmPasswordChange(value: String) {
        _state.update { it.copy(confirmpassword = value) }
    }

    fun onRegister() {
        val current = _state.value

        val request = RegisterRequest(
            name = current.name,
            email = current.email,
            password = current.password,
            confirmPassword = current.confirmpassword
        )

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = "") }

            when (val result = registerUserUseCase(request)) {
                is RegisterResult.Success -> {
                    _state.update { it.copy(isLoading = false) }
                }
                is RegisterResult.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }
}
