package com.plum.superheroapp.ui.heroList

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.plum.superheroapp.R
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.ui.theme.BorderColor
import com.plum.superheroapp.ui.theme.Typography

@Composable
fun SuperHeroesList(
    superHeroes: List<SuperHeroModel>,
    onEndOfList: () -> Unit,
    onHeroClick: (SuperHeroModel) -> Unit
) {
    LazyColumn {
        itemsIndexed(items = superHeroes, key = { index, item ->
            item.id
        }) { index, hero ->
            SuperHeroListView(
                hero.name,
                hero.imgUrl
            ) {
                onHeroClick.invoke(hero)
            }
            if (index == superHeroes.size - 1) {
                onEndOfList.invoke()
            }
        }
    }
}

@Composable
fun SuperHeroesSquadList(
    superHeroes: List<SuperHeroModel>,
    onEndOfList: () -> Unit,
    onHeroClick: (SuperHeroModel) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            LocalContext.current.getString(R.string.my_squad),
            Modifier.padding(start = 16.dp, top = 16.dp, bottom = 16.dp)
        )
        LazyRow {
            itemsIndexed(superHeroes) { index, hero ->
                SuperHeroSquadView(
                    hero.name,
                    hero.imgUrl
                ) {
                    onHeroClick.invoke(hero)
                }
                if (index == superHeroes.size - 1) {
                    onEndOfList.invoke()
                }
            }
        }
    }
}

@Composable
fun SuperHeroSquadView(
    superHeroName: String,
    imgUrl: String,
    onHeroClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(start = 16.dp)
            .clickable {
                onHeroClick.invoke()
            }
    ) {
        SuperHeroView(
            superHeroName = superHeroName,
            imgUrl = imgUrl,
            modifier = Modifier
                .padding(end = 8.dp, bottom = 8.dp)
                .width(64.dp)
                .height(64.dp)
                .border(1.dp, BorderColor, CircleShape)
                .clip(
                    CircleShape
                ),
            txtModifier = Modifier
                .width(64.dp)
                .align(Alignment.CenterHorizontally),
            style = Typography.caption
        )
    }
}

@Composable
fun SuperHeroListView(
    superHeroName: String,
    imgUrl: String,
    onHeroClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onHeroClick.invoke()
            }
    ) {
        SuperHeroView(
            superHeroName = superHeroName,
            imgUrl = imgUrl,
            modifier = Modifier
                .padding(16.dp)
                .requiredWidth(40.dp)
                .requiredHeight(40.dp)
                .border(1.dp, BorderColor, CircleShape)
                .clip(
                    CircleShape
                ),
            txtModifier = Modifier.align(Alignment.CenterVertically),
            style = Typography.subtitle1
        )
    }
}

@Composable
fun SuperHeroView(
    superHeroName: String,
    imgUrl: String,
    modifier: Modifier,
    txtModifier: Modifier,
    style: TextStyle
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current).data(imgUrl).build(),
        contentDescription = null,
        modifier = modifier
    )
    Text(
        text = superHeroName,
        modifier = txtModifier,
        overflow = TextOverflow.Ellipsis,
        maxLines = 2,
        style = style
    )
}

@Composable
fun LoadingOverlay(isLoading: Boolean, modifier: Modifier, content: @Composable () -> Unit) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        content()
        if (isLoading) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}