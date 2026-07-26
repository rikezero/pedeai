package com.rikezero.pedeai.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/** Material3 buttons default to a fully-rounded pill regardless of [Shapes] — apply this explicitly. */
val PedeAiButtonShape = RoundedCornerShape(12.dp)
val PedeAiCompactButtonShape = RoundedCornerShape(10.dp)

val PedeAiShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)
