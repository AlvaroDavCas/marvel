package edu.iesam.marvelapp.features.superheroes.presentation

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import edu.iesam.marvelapp.core.domain.ErrorApp
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class SuperHeroListViewModel(private val getSuperHeroUseCase: GetSuperHeroUseCase) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    fun loadSuperHeroes() {

        viewModelScope.launch {
            //1. Mostramos el loading
            _uiState.value = UiState(isLoading = true)

            //2.Mostramos datos

            val resultSuperHeroes = getSuperHeroUseCase.invoke()
            _uiState.value = UiState(
                isLoading = true,
                superHeroes = resultSuperHeroes.getOrNull(),
                error = resultSuperHeroes.exceptionOrNull() as ErrorApp?,
                superHero = null
            )

        }

    }

    data class UiState(
        val isLoading: Boolean = false,
        val error: ErrorApp? = null,
        val superHeroes: List<SuperHero>? = null,
        val superHero: SuperHero? = null
    )

    companion object {


        fun factory(getSuperHeroUseCase: GetSuperHeroUseCase) = viewModelFactory {
            initializer { SuperHeroListViewModel(getSuperHeroUseCase) }
        }
    }
}