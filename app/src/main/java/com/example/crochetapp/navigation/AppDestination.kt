package com.example.crochetapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.List
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.crochetapp.R

enum class AppDestinations(
    val label: Int,
    val icon: ImageVector
) {
    // String resources for each screen
    HOME(R.string.home, Icons.Outlined.Home),
    PROJECTS(R.string.projects, Icons.Outlined.List),
    INSPIRATION(R.string.inspiration, Icons.Outlined.MenuBook),
    PROFILE(R.string.profile, Icons.Outlined.PersonOutline)
}