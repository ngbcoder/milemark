package org.hoid.milemark.ui

import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// Shape tokens (ui.md §3.4).
object Shape {
    val card = RoundedCornerShape(CornerSize(16.dp), CornerSize(16.dp), CornerSize(16.dp), CornerSize(16.dp))
    val sheetTop = RoundedCornerShape(CornerSize(24.dp), CornerSize(24.dp), CornerSize(0.dp), CornerSize(0.dp))
    val input = RoundedCornerShape(CornerSize(12.dp), CornerSize(12.dp), CornerSize(12.dp), CornerSize(12.dp))
    val cover = RoundedCornerShape(CornerSize(20.dp), CornerSize(20.dp), CornerSize(20.dp), CornerSize(20.dp))
    val pill = RoundedCornerShape(CornerSize(50.dp), CornerSize(50.dp), CornerSize(50.dp), CornerSize(50.dp))
}

// Spacing tokens (ui.md §3.4).
object Spacing {
    val grid = 8.dp
    val gutter = 16.dp
    val touchTarget = 44.dp
}
