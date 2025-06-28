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
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
    val isSuperHeroOnSquad by viewModel.isHeroOnSquad.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = true) {
        viewModel.getIsSuperHeroInSquad(superHero)
    }

    Column(
        Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Box {
            TopView(
                imgUrl = superHero.imgUrl,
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
            name = superHero.name,
            buttonColor = ButtonDefaults.buttonColors().copy(
                containerColor = if (isSuperHeroOnSquad) DangerLight else BrandLight
            ),
            statusText = if (isSuperHeroOnSquad) LocalContext.current.resources.getString(R.string.fire_from_squad)
            else LocalContext.current.resources.getString(R.string.hire_to_squad),
            descriptionTxt = superHero.description.ifEmpty {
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
    onConfirmation: () -> Unit
){
    BasicAlertDialog(
        onDismissRequest = {}
    ){
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            TextButton(
                onClick = { },
                modifier = Modifier.padding(8.dp),
            ) {
                Text("Dismiss")
            }
            TextButton(
                onClick = { onConfirmation() },
                modifier = Modifier.padding(8.dp),
            ) {
                Text("Confirm")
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
