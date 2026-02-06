package com.CreateSofwareInc.midication.feature.register.domain.usecase

import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterRequest
import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterResult

class RegisterUserUseCase(
    private val validateRegister: ValidateRegisterUseCase,
    private val repository: RegisterRepository
)
{

    suspend operator fun invoke(request: RegisterRequest): RegisterResult {
        val validation = validateRegister(request)
        if (validation is RegisterResult.Error) return validation

        return repository.register(request)
    }

}