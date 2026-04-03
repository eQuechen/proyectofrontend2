package net.unir.proyectofrontend2.data.remote

import net.unir.proyectofrontend2.data.dto.request.BibliographicRequest
import net.unir.proyectofrontend2.data.dto.response.BibliographicResponse

interface BibliographicApi {
    suspend fun createBibliographic(request: BibliographicRequest): BibliographicResponse?
}
