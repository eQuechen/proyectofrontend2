package net.unir.proyectofrontend2.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Language(
    val id: Long,
    val iso639Code: String,
)
