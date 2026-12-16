package com.istudio.runora.auth.domain

import com.istudio.runora.core.domain.util.DataError
import com.istudio.runora.core.domain.util.EmptyResult

interface AuthRepository {
    suspend fun login(email: String, password: String): EmptyResult<DataError.Network>
    suspend fun register(email: String, password: String): EmptyResult<DataError.Network>
}