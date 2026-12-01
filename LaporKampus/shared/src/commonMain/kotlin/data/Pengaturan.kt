package data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class Pengaturan(private val dataStore: DataStore<Preferences>) {
    private val TEMA_GELAP = booleanPreferencesKey("tema_gelap")

    val temaGelap: Flow<Boolean> =
        dataStore.data.map { it[TEMA_GELAP] ?: false }

    suspend fun ubahTema(gelap: Boolean) {
        dataStore.edit { it[TEMA_GELAP] = gelap }
    }
}