package org.hoid.milemark.ui

import androidx.compose.ui.graphics.Color as ComposeColor

object Color {
    // Base palette (ui.md §3.1)
    val ground = ComposeColor(0xFF1A0F12)
    val navy = ComposeColor(0xFF102154)
    val blue = ComposeColor(0xFF386BDB)
    val orange = ComposeColor(0xFFFF8920)
    val green = ComposeColor(0xFF5DE398)

    // Derived tints (ui.md §3.1)
    val navyDeep = ComposeColor(0xFF0B183F)
    val navyRaised = ComposeColor(0xFF1E3585)
    val line = ComposeColor(0xFF26397A)
    val lineStrong = ComposeColor(0xFF34488F)
    val text = ComposeColor(0xFFE8ECF4)
    val textMuted = ComposeColor(0xFF9AA8D0)
    val flightTint = ComposeColor(0xFF5B8DF5)
    val ferry = ComposeColor(0xFFCFD8F0)

    // Semantic aliases (ui.md §3.1)
    val primary = blue
    val success = green
    val attention = orange
}

// Transit-mode → color mapping (ui.md §3.2). One color per mode, everywhere.
enum class ModeColor(val color: ComposeColor, val dashed: Boolean, val lifted: Boolean, val glow: Boolean) {
    Flight(Color.flightTint, dashed = false, lifted = true, glow = true),
    Train(Color.orange, dashed = false, lifted = false, glow = false),
    Car(Color.green, dashed = false, lifted = false, glow = false),
    Bus(Color.green, dashed = false, lifted = false, glow = false),
    Ferry(Color.ferry, dashed = true, lifted = false, glow = false),
    Other(Color.textMuted, dashed = false, lifted = false, glow = false);
}
