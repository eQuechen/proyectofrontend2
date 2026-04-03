package net.unir.proyectofrontend2.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class LanguageResponse(
    val id: Long,
    val iso639Code: String,
)
