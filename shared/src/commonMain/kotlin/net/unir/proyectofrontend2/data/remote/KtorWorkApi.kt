package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.model.Work

class KtorWorkApi(
    client: HttpClient
) : AbstractKtorApi(client), WorkApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun getWorks(): List<Work> =
        get("${BASE_ENDPOINT}/works", default = emptyList())
}
