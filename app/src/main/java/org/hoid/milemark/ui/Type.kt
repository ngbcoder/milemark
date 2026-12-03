package org.hoid.milemark.ui

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

// Inter, with system sans as fallback (ui.md §3.3). Bundling Inter is 0.5.1;
// until then this resolves to the system default sans.
val Inter = FontFamily.Default

// Typography roles (ui.md §3.3).
val DisplayLarge = TextStyle(
    fontFamily = Inter,
    fontSize = 28.sp,
    fontWeight = FontWeight.Bold
)
val StatValue = TextStyle(
    fontFamily = Inter,
    fontSize = 24.sp,
    fontWeight = FontWeight.Bold
)
val TitleLarge = TextStyle(
    fontFamily = Inter,
    fontSize = 17.sp,
    fontWeight = FontWeight.SemiBold
)
val BodyLarge = TextStyle(
    fontFamily = Inter,
    fontSize = 16.sp,
    fontWeight = FontWeight.Normal
)
val BodyMedium = TextStyle(
    fontFamily = Inter,
    fontSize = 14.sp,
    fontWeight = FontWeight.Normal
)
val LabelLarge = TextStyle(
    fontFamily = Inter,
    fontSize = 14.sp,
    fontWeight = FontWeight.SemiBold
)
val Caption = TextStyle(
    fontFamily = Inter,
    fontSize = 12.sp,
    fontWeight = FontWeight.Normal,
    color = Color.textMuted
)
val Overline = TextStyle(
    fontFamily = Inter,
    fontSize = 11.sp,
    fontWeight = FontWeight.SemiBold,
    color = Color.textMuted,
    letterSpacing = 0.08.em
)
