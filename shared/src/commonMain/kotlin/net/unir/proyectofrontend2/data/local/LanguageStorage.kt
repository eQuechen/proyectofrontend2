package net.unir.proyectofrontend2.data.local

import kotlinx.coroutines.flow.Flow
import net.unir.proyectofrontend2.data.model.Language

interface LanguageStorage {
    suspend fun saveLanguages(newLanguages: List<Language>)
    fun getLanguages(): Flow<List<Language>>
    fun getLanguageById(id: Long): Flow<Language?>
}
