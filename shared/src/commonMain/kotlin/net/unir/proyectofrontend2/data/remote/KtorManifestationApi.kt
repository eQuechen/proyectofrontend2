package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.model.Manifestation

class KtorManifestationApi(
    client: HttpClient
) : AbstractKtorApi(client), ManifestationApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun getManifestations(): List<Manifestation> =
        get(path = "${BASE_ENDPOINT}/manifestations", default = emptyList())

//    override suspend fun createManifestation(): Manifestation =
//        post(
//            path = "",
//            body = Manifestation,
//            default = null
//        )
}
