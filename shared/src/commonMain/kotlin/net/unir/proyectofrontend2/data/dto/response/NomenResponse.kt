package net.unir.proyectofrontend2.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class NomenResponse(
    val id: Long,
    val note: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null,
    val resId: Long,
    val languageId: Long,
    val literal: String,
    val literalType: String = "TITLE",
)
