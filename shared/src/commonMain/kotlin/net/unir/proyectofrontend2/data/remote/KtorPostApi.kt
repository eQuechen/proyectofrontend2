package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.model.Post

class KtorPostApi(
    client: HttpClient
) : AbstractKtorApi(client), PostApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun getPosts(): List<Post> =
        get("${BASE_ENDPOINT}/posts", default = emptyList())
}
