package edu.iesam.marvelapp.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.iesam.marvelapp.core.cache.AppCache
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class CoreModule {

    @Binds
    @Singleton
    abstract fun provideAppCache(appCacheTTL: AppCacheTTL): AppCache
}