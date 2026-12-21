package edu.iesam.marvelapp.core.remote.api

import edu.iesam.marvelapp.core.domain.ErrorApp
import kotlinx.coroutines.CancellationException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException


object ApiClient {

    suspend fun <T> safeApiCall(apiCall: suspend () -> T): Result<T> =
        try {
            Result.success(apiCall())
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            Result.failure(ErrorApp.Internet)
        } catch (e: Exception) {
            Result.failure(ErrorApp.Unknown)
        }
}