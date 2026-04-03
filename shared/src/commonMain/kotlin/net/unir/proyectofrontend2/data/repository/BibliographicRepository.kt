package net.unir.proyectofrontend2.data.repository

import net.unir.proyectofrontend2.data.dto.request.BibliographicRequest
import net.unir.proyectofrontend2.data.dto.response.BibliographicResponse
import net.unir.proyectofrontend2.data.remote.BibliographicApi

class BibliographicRepository(
    private val bibliographicApi: BibliographicApi,
) {
    suspend fun createManifestation(request: BibliographicRequest): BibliographicResponse? =
        bibliographicApi.createBibliographic(request)
}
