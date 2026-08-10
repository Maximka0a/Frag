package com.example.frag.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.frag.R

val ChakraPetch = FontFamily(
    Font(R.font.chakra_petch_600, FontWeight.SemiBold),
    Font(R.font.chakra_petch_700, FontWeight.Bold)
)

// Material 3 типографика — Roboto по умолчанию
val Typography = Typography(
    titleLarge = TextStyle(              // "Матч" в TopAppBar деталей
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    bodyMedium = TextStyle(              // название команды в карточке
        fontWeight = FontWeight.Medium,
        fontSize = 13.sp,
        lineHeight = 16.sp
    ),
    bodyLarge = TextStyle(               // название команды в деталях, игроки
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(               // турнир · стадия · формат
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(              // бейдж статуса
        fontWeight = FontWeight.Bold,
        fontSize = 10.sp,
        letterSpacing = 1.sp
    ),
    labelMedium = TextStyle(             // табы
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        letterSpacing = 1.4.sp
    )
)

// Акцентные стили — используешь напрямую, не через MaterialTheme.typography
val AppBarTitleStyle = TextStyle(
    fontFamily = ChakraPetch,
    fontWeight = FontWeight.Bold,
    fontSize = 22.sp,
    letterSpacing = 3.5.sp
)

val ScoreCardStyle = TextStyle(
    fontFamily = ChakraPetch,
    fontWeight = FontWeight.SemiBold,
    fontSize = 24.sp
)

val ScoreDetailsStyle = TextStyle(
    fontFamily = ChakraPetch,
    fontWeight = FontWeight.Bold,
    fontSize = 40.sp
)

val TeamLetterCardStyle = TextStyle(    // буква-заглушка логотипа в карточке
    fontFamily = ChakraPetch,
    fontWeight = FontWeight.SemiBold,
    fontSize = 18.sp
)

val TeamLetterDetailStyle = TextStyle(  // буква-заглушка логотипа на экране деталей
    fontFamily = ChakraPetch,
    fontWeight = FontWeight.SemiBold,
    fontSize = 28.sp
)

val InfoKeyStyle = TextStyle(           // подпись строки в блоке информации ("Турнир")
    fontWeight = FontWeight.Normal,
    fontSize = 13.sp,
    lineHeight = 20.sp
)

val InfoValueStyle = TextStyle(         // значение строки в блоке информации
    fontWeight = FontWeight.Medium,
    fontSize = 14.sp,
    lineHeight = 20.sp
)

val StateTitleStyle = TextStyle(        // заголовок пустого/ошибочного состояния
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    lineHeight = 24.sp
)

val StateSubtitleStyle = TextStyle(     // подпись под заголовком пустого/ошибочного состояния
    fontWeight = FontWeight.Normal,
    fontSize = 14.sp,
    lineHeight = 20.sp
)