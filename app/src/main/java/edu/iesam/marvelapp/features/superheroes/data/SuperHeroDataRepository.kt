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
            SuperHero("O", "Superman", "super-man", "https://www.magnific.com/es/foto-gratis/nina-elegante-parque-primavera_4976170.htm#fromView=keyword&page=1&position=5&uuid=600d3310-c7bc-44c8-8caa-86b41c2bc1cd&track=ais_hybrid&query=Pictures+picture"),
            SuperHero("1", "Superwoman", "super-woman", "https://"),
            SuperHero("2", "Spiderman", "spider-man", "https://"),
            SuperHero("3", "Batman", "bat-man", "https://")
        )
    }


}