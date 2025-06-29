package com.plum.superheroapp.ui.heroDetails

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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.plum.superheroapp.R
import com.plum.superheroapp.SuperHeroesList
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.ui.composables.ConfirmView
import com.plum.superheroapp.ui.composables.HeroDetailsView
import com.plum.superheroapp.ui.composables.TopView
import com.plum.superheroapp.ui.theme.BrandLight
import com.plum.superheroapp.ui.theme.DangerLight

@Composable
fun DetailsScreen(navController: NavController, superHero: SuperHeroModel) {
    val viewModel: SuperHeroDetailsViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = true) {
        viewModel.getIsSuperHeroInSquad(superHero)
    }

    if (uiState.isConfirmationNeeded) {
        Box {
            ConfirmView(onConfirmation = {
                viewModel.onConfirmation(true)
            }, onDismissal = {
                viewModel.onConfirmation(false)
            })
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
            statusText = if (uiState.isHeroOnSquad) LocalContext.current.resources.getString(R.string.fire_from_squad)
            else LocalContext.current.resources.getString(R.string.hire_to_squad),
            descriptionTxt = uiState.superHero.description.ifEmpty {
                LocalContext.current.resources.getString(
                    R.string.empty_bio
                )
            }
        ) {
            viewModel.onSquadButtonPress()
        }
    }
}