package org.hoid.milemark.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.hoid.milemark.ui.*
import androidx.compose.material3.Text

@Preview(showBackground = false, name = "FilterPill dark")
@Composable
fun FilterPillPreview() {
    MilemarkTheme {
        FilterPill(
            segments = listOf("All Time", "2026", "2025"),
            selectedIndex = 1
        )
    }
}

@Preview(showBackground = false, name = "ModeChip dark")
@Composable
fun ModeChipPreview() {
    MilemarkTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
        ) {
            ModeChip(mode = ModeColor.Flight, selected = false)
            ModeChip(mode = ModeColor.Flight, selected = true)
            ModeChip(mode = ModeColor.Ferry, selected = false)
        }
    }
}

@Preview(showBackground = false, name = "PendingBadge dark")
@Composable
fun PendingBadgePreview() {
    MilemarkTheme {
        PendingBadge(count = 2)
    }
}

// Filter pill: segmented capsule on navy, active segment blue with white text (ui.md §4).
@Composable
fun FilterPill(
    segments: List<String>,
    selectedIndex: Int,
    onSegmentClick: ((Int) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    require(segments.isNotEmpty())
    val selected = selectedIndex.coerceIn(0, segments.lastIndex)
    Row(
        modifier = modifier
            .clip(Shape.pill)
            .background(Color.navy)
            .padding(2.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(0.dp)
    ) {
        segments.forEachIndexed { index, label ->
            val active = index == selected
            if (active) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp, vertical = 6.dp)
                        .background(Color.blue, Shape.pill)
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                        .clickable(onClick = { onSegmentClick?.invoke(index) }, enabled = onSegmentClick != null),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = label, style = BodyMedium, color = ComposeColor(0xFFFFFFFF))
                }
            } else {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp, vertical = 6.dp)
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                        .clickable(onClick = { onSegmentClick?.invoke(index) }, enabled = onSegmentClick != null),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = label, style = BodyMedium, color = Color.textMuted)
                }
            }
            if (index < segments.lastIndex) {
                Spacer(Modifier.width(2.dp))
            }
        }
    }
}

// Mode chip: outlined capsule, border+text at 40% (unselected) or 100% (selected); selected fills (ui.md §4).
@Composable
fun ModeChip(
    mode: ModeColor,
    selected: Boolean,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val borderColor = mode.color.copy(alpha = if (selected) 1f else 0.4f)
    val textColor = if (selected) ComposeColor(0xFFFFFFFF) else mode.color.copy(alpha = if (selected) 1f else 0.4f)
    val fill = if (selected) mode.color else ComposeColor(0xFF000000).copy(alpha = 0f)
    Box(
        modifier = modifier
            .clickable(onClick = onClick ?: {}, enabled = onClick != null)
            .clip(Shape.pill)
            .background(fill, Shape.pill)
            .border(BorderStroke(1.dp, borderColor), Shape.pill)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = mode.name, style = BodyMedium, color = textColor)
    }
}

// Pending badge: orange capsule with ground text, hidden at zero (ui.md §4).
@Composable
fun PendingBadge(
    count: Int,
    modifier: Modifier = Modifier
) {
    if (count <= 0) return
    Box(
        modifier = modifier
            .clip(Shape.pill)
            .background(Color.orange)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(text = "$count New Trips", style = Caption, color = Color.ground)
    }
}
