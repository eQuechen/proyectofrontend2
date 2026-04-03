package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.model.Expression

class KtorExpressionApi(
    client: HttpClient
) : AbstractKtorApi(client), ExpressionApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun getExpressions(): List<Expression> =
        get("${BASE_ENDPOINT}/expressions", default = emptyList())
}
