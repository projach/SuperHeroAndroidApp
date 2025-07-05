package gr.projach.superheroapp.ui.heroDetails

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.plum.superheroapp.R
import gr.projach.superheroapp.SuperHeroesList
import gr.projach.superheroapp.domain.model.SuperHeroModel
import gr.projach.superheroapp.ui.composables.ConfirmPopUpView
import gr.projach.superheroapp.ui.composables.HeroDetailsView
import gr.projach.superheroapp.ui.composables.PupUpView
import gr.projach.superheroapp.ui.composables.TopView
import gr.projach.superheroapp.ui.theme.BrandLight
import gr.projach.superheroapp.ui.theme.DangerLight

@Composable
fun DetailsScreen(navController: NavController, superHero: SuperHeroModel) {
    val viewModel: SuperHeroDetailsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = true) {
        viewModel.getIsSuperHeroInSquad(superHero)
    }

    if (uiState.isConfirmationNeeded) {
        Box {
            PupUpView(
                content = stringResource(R.string.confirmation_label),
                leftText = stringResource(R.string.dismiss),
                rightText = stringResource(R.string.confirm),
                onConfirmation = {
                    viewModel.onConfirmation(true)
                }, onDismissal = {
                    viewModel.onConfirmation(false)
                })
        }
    }

    if (uiState.hasError) {
        Box {
            ConfirmPopUpView(
                stringResource(R.string.character_error),
                stringResource(R.string.confirm)
            ) {
                navController.popBackStack(
                    SuperHeroesList,
                    false
                )
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Box {
            TopView(
                imgUrl = uiState.superHero.imgUrl,
                modifier = Modifier
                    .height(360.dp)
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.statusBars),
                backButtonModifier = Modifier
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(21.dp)
                    .clickable {
                        navController.popBackStack(
                            SuperHeroesList,
                            false
                        )
                    }
            )
        }
        HeroDetailsView(
            name = uiState.superHero.name,
            buttonColor = ButtonDefaults.buttonColors().copy(
                containerColor = if (uiState.isHeroOnSquad) DangerLight else BrandLight
            ),
            statusText = if (uiState.isHeroOnSquad) stringResource(R.string.fire_from_squad)
            else stringResource(R.string.hire_to_squad),
            descriptionTxt = uiState.superHero.description.ifEmpty {
                stringResource(
                    R.string.empty_bio
                )
            }
        ) {
            viewModel.onSquadButtonPress()
        }
    }
}