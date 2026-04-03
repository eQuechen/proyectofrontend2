package net.unir.proyectofrontend2.data.local

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import net.unir.proyectofrontend2.data.model.Language

class InMemoryLanguageStorage : LanguageStorage {
    private val storedLanguages = MutableStateFlow(emptyList<Language>())

    override suspend fun saveLanguages(newLanguages: List<Language>) {
        storedLanguages.value = newLanguages
    }

    override fun getLanguages(): Flow<List<Language>> = storedLanguages

    override fun getLanguageById(id: Long): Flow<Language?> = storedLanguages.map {
        it.find { language ->
            language.id == id
        }
    }
}
