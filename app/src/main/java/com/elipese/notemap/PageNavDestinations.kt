package com.elipese.notemap

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

enum class PageNavDestinations(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val description: String
) {
    NOTES("notes", "Notes", Icons.Default.List, "A list view that presents note items"),
    STATISTICS("statistics", "Statistics", Icons.Default.Build, "A data view that presents note statistics data")
}