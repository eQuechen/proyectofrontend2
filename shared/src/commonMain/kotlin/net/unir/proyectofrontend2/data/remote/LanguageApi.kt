package net.unir.proyectofrontend2.data.remote

import net.unir.proyectofrontend2.data.model.Language

interface LanguageApi {
    suspend fun getLanguages(): List<Language>
}
