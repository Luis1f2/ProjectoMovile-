package com.CreateSofwareInc.midication.feature.register.domain.usecase

import android.util.Patterns
import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterRequest
import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterResult

class ValidateRegisterUseCase {

    operator fun invoke(request: RegisterRequest): RegisterResult {
        val name = request.name.trim()
        val email = request.email.trim()
        val password = request.password
        val confirm = request.confirmPassword


        if (name.isEmpty()) return RegisterResult.Error("El nombre es obligatorio.")
        if (email.isEmpty()) return RegisterResult.Error("El email es obligatorio.")
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return RegisterResult.Error("El email no es válido.")
        }

        if (password.length < 6) return RegisterResult.Error("La contraseña debe tener al menos 6 caracteres.")
        if (password != confirm) return RegisterResult.Error("Las contraseñas no coinciden.")

        return RegisterResult.Success
    }
}
