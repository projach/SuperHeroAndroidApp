package com.plum.superheroapp.ui.heroList

import android.util.Log
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.ui.theme.BorderColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroListScreen() {
    val viewModel: SuperHeroListViewModel = hiltViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Superhero Squad Maker") },
            )

        }
    ) { innerPadding ->
        when (uiState) {
            is SuperHeroListUiState.ShowHeroes -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                ) {
                    SuperHeroesList(
                        (uiState as SuperHeroListUiState.ShowHeroes).heroesModel
                    )
                }
            }

            is SuperHeroListUiState.Loading -> {
                LoadingView()
            }
        }
    }
}

@Composable
fun SuperHeroesSquadList() {
    LazyRow {

    }
}

@Composable
fun SuperHeroesList(
    superHeroes: List<SuperHeroModel>
) {
    LazyColumn {
        items(superHeroes) { hero ->
            SuperHeroView(
                hero.name,
                hero.thumbnail.imgUrl
            )
        }
    }
}

@Composable
fun SuperHeroView(
    superHeroName: String,
    imgUrl: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                Log.d("super", "superhero name $superHeroName")
                //Todo(navigate to hero details
            }) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current).data(imgUrl).build(),
            onError = { Log.d("coil", "error on image ${it.result}") },
            contentDescription = "super hero $superHeroName",
            modifier = Modifier
                .padding(16.dp)
                .requiredWidth(40.dp)
                .requiredHeight(40.dp)
                .border(1.dp, BorderColor, CircleShape)
                .clip(
                    CircleShape
                )
        )
        Text(text = superHeroName, Modifier.align(Alignment.CenterVertically))
    }
}

@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }

}