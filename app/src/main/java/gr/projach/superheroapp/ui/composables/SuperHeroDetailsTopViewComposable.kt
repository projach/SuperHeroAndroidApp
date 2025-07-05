package gr.projach.superheroapp.ui.composables

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import com.plum.superheroapp.R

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
