package gr.projach.superheroapp.ui.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gr.projach.superheroapp.ui.theme.Typography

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
