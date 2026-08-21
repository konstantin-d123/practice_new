package ci.nsu.mobile.main.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.InternalSerializationApi

@OptIn(InternalSerializationApi::class)
@Serializable
data class AuthResponse(
    val token: String
)