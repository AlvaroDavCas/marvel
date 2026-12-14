package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.serialization.KotlinJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel

class MainActivity : AppCompatActivity() {

    val useCase = GetSuperHeroUseCase(
        SuperHeroDataRepository(
            SuperHeroXmlLocalDataSource(
                this,
                KotlinJsonSerializer.create(),
                AppCacheTTL(this, LocalAppTime())
            )
        )
    )

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(useCase)
    }

    /**
     * Ciclo de vida: Paso 1 OnCreate
     */

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        Log.d("MainActivity", "OnCreate")
        initObserver()
        viewModel.loadSuperHeroes()

    }

    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            bind(uiState)
        }
    }

    /**
     * Se recoge la informacion del viewModel
     */

    private fun bind(uiState: SuperHeroListViewModel.UiState) {

        renderLoading(uiState.isLoading)

        renderError(uiState.hasError)

        uiState.superHeroes?.let { superHeroes ->
            if (superHeroes.isEmpty()) {
                renderEmptySuperHeroList()
            } else {
                renderSuperHeroList(superHeroes)
            }
        }

    }

    private fun renderLoading(isLoading: Boolean) {

    }

    private fun renderError(hasError: Boolean){

    }

    private fun renderEmptySuperHeroList(){

    }

    private fun renderSuperHeroList(superHero: List<SuperHero>) {

    }


}