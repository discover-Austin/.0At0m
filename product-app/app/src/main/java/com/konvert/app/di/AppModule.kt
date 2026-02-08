package com.konvert.app.di

import android.content.Context
import com.konvert.app.data.local.PreferencesManager
import com.konvert.app.data.repository.ConversionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePreferencesManager(
        @ApplicationContext context: Context
    ): PreferencesManager = PreferencesManager(context)

    @Provides
    @Singleton
    fun provideConversionRepository(
        preferencesManager: PreferencesManager
    ): ConversionRepository = ConversionRepository(preferencesManager)
}
