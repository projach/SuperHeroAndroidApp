package gr.projach.superheroapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import dagger.hilt.android.AndroidEntryPoint
import gr.projach.superheroapp.domain.model.SuperHeroModel
import gr.projach.superheroapp.ui.heroDetails.DetailsScreen
import gr.projach.superheroapp.ui.heroList.HeroListScreen
import gr.projach.superheroapp.ui.theme.SuperheroappTheme


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge()

        setContent {
            SuperheroappTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = SuperHeroesList
                ) {
                    composable<SuperHeroesList> { HeroListScreen(navController) }
                    composable<SuperHeroDetails> { backStackEntry ->
                        val args = backStackEntry.toRoute<SuperHeroDetails>()
                        DetailsScreen(
                            navController = navController,
                            superHero = SuperHeroModel(
                                id = args.id,
                                name = args.name,
                                description = args.description,
                                imgUrl = args.imgUrl
                            )
                        )
                    }
                }
            }
        }
    }
}


