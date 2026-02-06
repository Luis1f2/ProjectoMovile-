package com.CreateSofwareInc.midication.feature.register.domain.usecase

import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterRequest
import com.CreateSofwareInc.midication.feature.register.domain.model.RegisterResult

interface RegisterRepository {
    suspend fun register(request: RegisterRequest): RegisterResult
}