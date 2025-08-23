package com.example.blogmultiplatform.models

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
sealed class UserCheckResponse {
    @Serializable
    data class Success(
        @Contextual val user: UserWithoutPassword
    ) : UserCheckResponse()

    @Serializable
    data class Error(val message: String) : UserCheckResponse()
}
