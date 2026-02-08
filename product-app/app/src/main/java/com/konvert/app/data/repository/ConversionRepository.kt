package com.konvert.app.data.repository

import com.konvert.app.data.local.PreferencesManager
import com.konvert.app.domain.models.FavoriteConversion
import com.konvert.app.domain.models.UnitCategory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ConversionRepository @Inject constructor(
    private val preferencesManager: PreferencesManager
) {
    val favorites: Flow<Set<FavoriteConversion>> = preferencesManager.favorites
    val lastCategory: Flow<UnitCategory> = preferencesManager.lastCategory
    val onboardingComplete: Flow<Boolean> = preferencesManager.onboardingComplete
    val darkMode: Flow<String> = preferencesManager.darkMode

    suspend fun saveLastCategory(category: UnitCategory) {
        preferencesManager.setLastCategory(category)
    }

    suspend fun addFavorite(fav: FavoriteConversion) {
        preferencesManager.addFavorite(fav)
    }

    suspend fun removeFavorite(fav: FavoriteConversion) {
        preferencesManager.removeFavorite(fav)
    }

    suspend fun completeOnboarding() {
        preferencesManager.setOnboardingComplete()
    }

    suspend fun setDarkMode(mode: String) {
        preferencesManager.setDarkMode(mode)
    }
}
