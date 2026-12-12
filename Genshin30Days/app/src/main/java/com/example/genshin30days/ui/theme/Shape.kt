package com.example.genshin30days.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CircleShape
val Shapes = Shapes(
    small = CircleShape,
    medium = RoundedCornerShape(bottomStart = 16.dp, topEnd = 16.dp) // Скошенные карточки
)