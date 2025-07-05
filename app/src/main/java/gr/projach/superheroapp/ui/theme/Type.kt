package gr.projach.superheroapp.ui.theme

import androidx.compose.material.Typography
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

val Typography = Typography(
    h3 = Typography().h3.copy(
        fontSize = 34.sp,
        lineHeight = 40.sp,
        fontWeight = FontWeight(400)
    ),
    h6 = Typography().h6.copy(
        fontSize = 20.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight(500),
        textAlign = TextAlign.Center
    ),
    body1 = Typography().body1.copy(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight(400)
    ),
    subtitle1 = Typography().body1.copy(
        fontSize = 16.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight(400)
    ),
    caption = Typography().body1.copy(
        fontSize = 12.sp,
        lineHeight = 16.sp,
        fontWeight = FontWeight(400),
        textAlign = TextAlign.Center
    ),
)
