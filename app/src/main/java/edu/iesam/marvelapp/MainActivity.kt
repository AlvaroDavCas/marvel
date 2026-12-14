package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {


    private val viewModel: SuperHeroListViewModel  by viewModels {
        SuperHeroListViewModel.factory(
            GetSuperHeroUseCase(
                SuperHeroDataRepository(
                    SuperHeroXmlLocalDataSource(
                        this,
                        GsonJsonSerializer.create(),
                        AppCacheTTL(this, LocalAppTime())
                    )
                )
            )
        )
    }


    private val adapterSuperHero = SuperHeroAdapter()
    private lateinit var rvSuperHeroes : RecyclerView

    // Ciclo de vida : Paso 1 OnCreate
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets }
        Log.d("MainActivity","OnCreate")
        initView()
        initObserver()
        viewModel.loadSuperHeroes()


    }


    private fun initView(){
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets }
        rvSuperHeroes = findViewById(R.id.superhero_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter = adapterSuperHero
    }

    private fun initObserver(){
        viewModel.uiState.observe(this){
                uiState -> bind(uiState)
        }
    }
    // se recorre la información del viewModel

    private fun bind (uiState: SuperHeroListViewModel.UiState){
        renderLoading(uiState.isLoading)
        renderError(uiState.hasError)
        uiState.superHeroes?.let { superHeroes ->
            if (superHeroes.isEmpty()){
                renderEmptySuperHeroList()
            }else{
                renderSuperHeroList(superHeroes)
            }
        }


    }



    /* private fun renderUi(superHero: SuperHero) {

         val labelNameSuperHero =
             findViewById<ConstraintLayout>(R.id.superhero_layout).findViewById<TextView>(R.id.superhero_name)
         labelNameSuperHero.text = superHero.name
         val labelSlugSuperHero =
             findViewById<ConstraintLayout>(R.id.superhero_layout).findViewById<TextView>(R.id.superhero_slug)
         labelSlugSuperHero.text = superHero.slug
     }*/

    private fun renderLoading(isLoading: Boolean){}
    private fun renderError(hasError: Boolean){}
    fun renderEmptySuperHeroList() {}
    private fun renderSuperHeroList(superHero : List <SuperHero>){

        this.adapterSuperHero.submitList(superHero)

    }


}