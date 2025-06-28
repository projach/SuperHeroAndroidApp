package com.plum.superheroapp.ui.heroDetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.plum.superheroapp.R
import com.plum.superheroapp.SuperHeroesList
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.ui.theme.BrandLight
import com.plum.superheroapp.ui.theme.DangerLight
import com.plum.superheroapp.ui.theme.Typography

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmView(
    onConfirmation: () -> Unit,
    onDismissal: () -> Unit
) {
    val openDialog = remember { mutableStateOf(true) }

    if (openDialog.value) {
        BasicAlertDialog(
            onDismissRequest = {
                onDismissal.invoke()
                openDialog.value = false
            }
        ) {
            Surface(
                modifier = Modifier
                    .wrapContentWidth()
                    .wrapContentHeight(),
                tonalElevation = AlertDialogDefaults.TonalElevation
            ) {
                Column {
                    Text(
                        text = LocalContext.current.getString(R.string.confirmation_label),
                        style = Typography.h3,
                        modifier = Modifier.padding(6.dp).align(Alignment.CenterHorizontally)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        TextButton(
                            onClick = {
                                onDismissal.invoke()
                                openDialog.value = false
                            },
                            modifier = Modifier.padding(8.dp),
                        ) {
                            Text("Dismiss")
                        }
                        TextButton(
                            onClick = {
                                onConfirmation()
                                openDialog.value = false
                            },
                            modifier = Modifier.padding(8.dp),
                        ) {
                            Text("Confirm")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TopView(
    imgUrl: String,
    modifier: Modifier,
    backButtonModifier: Modifier,
) {
    AsyncImage(
        model = imgUrl,
        contentDescription = null,
        modifier = modifier,
        contentScale = ContentScale.FillWidth,
    )
    Image(
        painter = painterResource(R.drawable.close),
        contentDescription = null,
        modifier = backButtonModifier
    )
}

@Composable
fun HeroDetailsView(
    name: String,
    buttonColor: ButtonColors,
    statusText: String,
    descriptionTxt: String,
    onStatusChange: () -> Unit
) {
    Text(
        text = name,
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(top = 32.dp),
        style = Typography.h3
    )
    Button(
        onClick = {
            onStatusChange.invoke()
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 32.dp),
        colors = buttonColor
    ) {
        Text(text = statusText, style = Typography.h6)
    }
    Text(
        text = descriptionTxt,
        modifier = Modifier.padding(horizontal = 16.dp),
        style = Typography.body1
    )
}
