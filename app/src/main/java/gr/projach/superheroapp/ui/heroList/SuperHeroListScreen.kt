package gr.projach.superheroapp.ui.heroList

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.plum.superheroapp.R
import gr.projach.superheroapp.SuperHeroDetails
import gr.projach.superheroapp.ui.composables.ConfirmPopUpView
import gr.projach.superheroapp.ui.composables.LoadingOverlay
import gr.projach.superheroapp.ui.composables.SuperHeroesList
import gr.projach.superheroapp.ui.composables.SuperHeroesSquadList
import gr.projach.superheroapp.ui.theme.BrandLight
import gr.projach.superheroapp.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroListScreen(navController: NavController) {
    val viewModel: SuperHeroListViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LifecycleResumeEffect(key1 = null) {
        //call on OnResume after coming back from details screen
        viewModel.refreshSquad()
        onPauseOrDispose {}
    }

    if (uiState.error.hasError) {
        val errorMessage = when (uiState.error){
            ErrorType.CHARACTERS -> stringResource(R.string.api_error)
            ErrorType.SQUAD -> stringResource(R.string.query_error)
            ErrorType.NONE -> ""
        }

        Box {
            ConfirmPopUpView(
                content = errorMessage,
                text = stringResource(R.string.try_again)
            ) {
                viewModel.loadScreen()
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        stringResource(R.string.top_bar_label),
                        style = Typography.h6
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors().copy(
                    containerColor = BrandLight
                )
            )
        }
    ) { innerPadding ->
        LoadingOverlay(
            isLoading = uiState.isLoading,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                if (uiState.squadList.isNotEmpty()) {
                    SuperHeroesSquadList(
                        uiState.squadList,
                        onEndOfList = {},
                        onHeroClick = {
                            navController.navigate(
                                SuperHeroDetails(
                                    id = it.id,
                                    name = it.name,
                                    description = it.description,
                                    imgUrl = it.imgUrl
                                )
                            )
                        }
                    )
                }
                SuperHeroesList(
                    uiState.heroesList,
                    onHeroClick = {
                        navController.navigate(
                            SuperHeroDetails(
                                id = it.id,
                                name = it.name,
                                description = it.description,
                                imgUrl = it.imgUrl
                            )
                        )
                    },
                    onEndOfList = {
                        viewModel.refreshCharacters()
                    }
                )
            }
        }
    }
}

