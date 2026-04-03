package net.unir.proyectofrontend2.data.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import net.unir.proyectofrontend2.data.local.LanguageStorage
import net.unir.proyectofrontend2.data.model.Language
import net.unir.proyectofrontend2.data.remote.LanguageApi

class LanguageRepository(
    private val languageApi: LanguageApi,
    private val languageStorage: LanguageStorage,
) {
    private val scope = CoroutineScope(SupervisorJob())

    fun initialize() {
        scope.launch {
            refresh()
        }
    }

    suspend fun refresh() {
        languageStorage.saveLanguages(languageApi.getLanguages())
    }

    fun getLanguages(): Flow<List<Language>> = languageStorage.getLanguages()

    fun getLanguageById(id: Long): Flow<Language?> = languageStorage.getLanguageById(id)
}
