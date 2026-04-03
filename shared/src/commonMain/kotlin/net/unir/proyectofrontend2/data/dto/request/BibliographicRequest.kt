package net.unir.proyectofrontend2.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class BibliographicRequest(
    val workId: Long? = null,
    val workNote: String? = null,
    val workTitle: String? = null,
    val workTitleLanguageId: Long? = null,
    val expressionId: Long? = null,
    val expressionNote: String? = null,
    val expressionLanguageId: Long? = null,
    val expressionLanguageIso639Code: String? = null,
    val manifestationNote: String? = null,
    val publicationYear: Int? = null,
    val manifestationLanguageId: Long? = null,
    val manifestationLanguageIso639Code: String? = null,
    val isbn: String? = null,
)
