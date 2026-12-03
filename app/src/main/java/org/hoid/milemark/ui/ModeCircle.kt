package org.hoid.milemark.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import org.hoid.milemark.R

@Composable
fun ModeCircle(
    mode: ModeColor,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    contentDesc: String = ""
) {
    val fill = mode.color.copy(alpha = 0.15f)
    Box(
        modifier = modifier
            .size(40.dp)
            .background(fill, CircleShape)
            .clickable(onClick = onClick ?: {}, enabled = onClick != null),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Image(
            imageVector = icon,
            contentDescription = contentDesc,
            modifier = Modifier.size(24.dp),
            colorFilter = ColorFilter.tint(mode.color)
        )
    }
}

@Composable
fun ModeIcon(mode: ModeColor, modifier: Modifier = Modifier) {
    val icon = when (mode) {
        ModeColor.Flight -> R.drawable.ic_mode_plane
        ModeColor.Train -> R.drawable.ic_mode_train
        ModeColor.Car -> R.drawable.ic_mode_car
        ModeColor.Bus -> R.drawable.ic_mode_bus
        ModeColor.Ferry -> R.drawable.ic_mode_ferry
        ModeColor.Other -> R.drawable.ic_mode_other
    }
    ModeCircle(
        mode = mode,
        icon = ImageVector.vectorResource(icon),
        modifier = modifier,
        contentDesc = mode.name
    )
}
