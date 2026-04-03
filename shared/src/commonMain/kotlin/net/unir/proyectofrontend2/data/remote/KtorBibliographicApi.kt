package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.dto.request.BibliographicRequest
import net.unir.proyectofrontend2.data.dto.response.BibliographicResponse

class KtorBibliographicApi(
    client: HttpClient
) : AbstractKtorApi(client), BibliographicApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun createBibliographic(request: BibliographicRequest): BibliographicResponse? =
        post(
            path = "$BASE_ENDPOINT/bibliographic",
            body = request,
            default = null
        )
}
