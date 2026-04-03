package net.unir.proyectofrontend2.data.remote

import io.ktor.client.HttpClient
import net.unir.proyectofrontend2.data.model.Agent

class KtorAgentApi(
    client: HttpClient
) : AbstractKtorApi(client), AgentApi {
    companion object {
        private const val BASE_ENDPOINT =
            "http://10.0.2.2:8080/api"
    }

    override suspend fun getAgents(): List<Agent> =
        get("${BASE_ENDPOINT}/agents", default = emptyList())
}
