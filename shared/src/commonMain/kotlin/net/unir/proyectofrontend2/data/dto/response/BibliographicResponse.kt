package net.unir.proyectofrontend2.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class BibliographicResponse(
    val work: WorkResponse? = null,
    val workTitle: NomenResponse? = null,
    val expression: ExpressionResponse? = null,
    val language: LanguageResponse? = null,
    val manifestation: ManifestationResponse? = null,
)
