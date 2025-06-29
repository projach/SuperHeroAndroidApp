package com.plum.superheroapp.ui.composables

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.plum.superheroapp.R
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.ui.theme.BorderColor
import com.plum.superheroapp.ui.theme.Typography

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