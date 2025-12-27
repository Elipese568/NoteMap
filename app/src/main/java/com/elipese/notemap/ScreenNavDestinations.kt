package com.elipese.notemap

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

enum class ScreenNavDestinations(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val description: String
) {
    NOTES("notes", "Notes", Icons.Default.List, "A list view that presents note items"),
    JOURNAL("journal", "Journal", Icons.Default.Edit, "A daily journal view where users can record their thoughts and experiences"),
    STATISTICS("statistics", "Statistics", Icons.Default.Build, "A data view that presents note statistics data")
}