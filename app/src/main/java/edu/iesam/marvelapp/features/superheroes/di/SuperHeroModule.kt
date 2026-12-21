package edu.iesam.marvelapp.features.superheroes.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiService
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SuperHeroModule {

    @Provides
    @Singleton
    fun provideSuperHeroApiService(retrofit: Retrofit): SuperHeroApiService =
        retrofit.create(SuperHeroApiService::class.java)
}