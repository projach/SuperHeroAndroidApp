package gr.projach.superheroapp.ui.composables

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import coil3.compose.AsyncImage
import coil3.request.ImageRequest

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