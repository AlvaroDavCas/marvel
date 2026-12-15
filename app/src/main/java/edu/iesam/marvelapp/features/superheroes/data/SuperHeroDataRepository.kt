package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

/**
 * Clase encargada de gestionar la fuente de datos: xml, base de datos, API, etc...
 */

class SuperHeroDataRepository(private val xmlLocalDataSource: SuperHeroXmlLocalDataSource) :
    SuperHeroRepository {

    override fun getAll(): List<SuperHero> {
        return listOf(
            SuperHero("O", "Beatrice", "beatrice-unimeko", "https://preview.redd.it/what-exactly-about-beatrice-from-unimeko-makes-her-such-a-v0-g2h05t7ll2ug1.png?width=640&crop=smart&auto=webp&s=20b7c6b0291c3e80ba3d13e5f0907e7e2c719d98"),
            SuperHero("1", "lux", "luxana", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ6MvWbsZ91AgcXw_oxKmBXkqYLhMHsT8R0T_rxaa3UrXKhLCxguKF-w_c&s=10"),
            SuperHero("2", "Yugi", "yugi", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQu9xilFgsW_t61ePHhREQGWuTJgfcwJwTH5n754L3ujg&s=10"),
            SuperHero("3", "Spiderman", "spider-man", "https://"),
            SuperHero("4", "Spiderman", "spider-man", "https://"),
            SuperHero("5", "Spiderman", "spider-man", "https://"),
            SuperHero("6", "Spiderman", "spider-man", "https://"),
            SuperHero("7", "Spiderman", "spider-man", "https://"),
            SuperHero("8", "Batman", "bat-man", "https://")
        )
    }


}