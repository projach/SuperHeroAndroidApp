package gr.projach.superheroapp.ui.composables

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import gr.projach.superheroapp.domain.model.SuperHeroModel
import gr.projach.superheroapp.ui.theme.BorderColor
import gr.projach.superheroapp.ui.theme.Typography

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