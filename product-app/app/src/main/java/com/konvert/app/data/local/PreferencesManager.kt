package com.konvert.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.konvert.app.domain.models.FavoriteConversion
import com.konvert.app.domain.models.UnitCategory
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "konvert_prefs")

@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val dataStore = context.dataStore

    private object Keys {
        val ONBOARDING_COMPLETE = booleanPreferencesKey("onboarding_complete")
        val LAST_CATEGORY = stringPreferencesKey("last_category")
        val FAVORITES = stringSetPreferencesKey("favorites")
        val DARK_MODE = stringPreferencesKey("dark_mode") // "system", "light", "dark"
    }

    val onboardingComplete: Flow<Boolean> = dataStore.data.map { prefs ->
        prefs[Keys.ONBOARDING_COMPLETE] ?: false
    }

    val lastCategory: Flow<UnitCategory> = dataStore.data.map { prefs ->
        val name = prefs[Keys.LAST_CATEGORY] ?: UnitCategory.LENGTH.name
        try {
            UnitCategory.valueOf(name)
        } catch (_: IllegalArgumentException) {
            UnitCategory.LENGTH
        }
    }

    val favorites: Flow<Set<FavoriteConversion>> = dataStore.data.map { prefs ->
        val raw = prefs[Keys.FAVORITES] ?: emptySet()
        raw.mapNotNull { entry ->
            val parts = entry.split("|")
            if (parts.size == 3) {
                try {
                    FavoriteConversion(
                        fromUnitId = parts[0],
                        toUnitId = parts[1],
                        category = UnitCategory.valueOf(parts[2])
                    )
                } catch (_: IllegalArgumentException) {
                    null
                }
            } else null
        }.toSet()
    }

    val darkMode: Flow<String> = dataStore.data.map { prefs ->
        prefs[Keys.DARK_MODE] ?: "system"
    }

    suspend fun setOnboardingComplete() {
        dataStore.edit { it[Keys.ONBOARDING_COMPLETE] = true }
    }

    suspend fun setLastCategory(category: UnitCategory) {
        dataStore.edit { it[Keys.LAST_CATEGORY] = category.name }
    }

    suspend fun addFavorite(fav: FavoriteConversion) {
        dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES]?.toMutableSet() ?: mutableSetOf()
            current.add("${fav.fromUnitId}|${fav.toUnitId}|${fav.category.name}")
            prefs[Keys.FAVORITES] = current
        }
    }

    suspend fun removeFavorite(fav: FavoriteConversion) {
        dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES]?.toMutableSet() ?: mutableSetOf()
            current.remove("${fav.fromUnitId}|${fav.toUnitId}|${fav.category.name}")
            prefs[Keys.FAVORITES] = current
        }
    }

    suspend fun setDarkMode(mode: String) {
        dataStore.edit { it[Keys.DARK_MODE] = mode }
    }
}
