package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.model.Language

class KtorLanguageApi(
    client: HttpClient
) : AbstractKtorApi(client), LanguageApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun getLanguages(): List<Language> =
        get("$BASE_ENDPOINT/languages", default = emptyList())
}
