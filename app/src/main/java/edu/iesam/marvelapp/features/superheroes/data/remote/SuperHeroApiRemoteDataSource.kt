package edu.iesam.marvelapp.features.superheroes.data.remote

import edu.iesam.marvelapp.core.remote.api.ApiClient
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import javax.inject.Inject

class SuperHeroApiRemoteDataSource @Inject constructor(val superHeroApiService: SuperHeroApiService) {

    suspend fun getSuperHeroes(): Result<List<SuperHero>> {

        return ApiClient.safeApiCall {
            superHeroApiService.getSuperHeroes().map {
                it.toDomain()
            }
        }

    }

}