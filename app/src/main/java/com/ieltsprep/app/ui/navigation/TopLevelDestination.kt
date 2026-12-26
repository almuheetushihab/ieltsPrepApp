package com.ieltsprep.app.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.ui.graphics.vector.ImageVector
import com.ieltsprep.app.R

/** The five bottom bar tabs. */
enum class TopLevelDestination(
    val route: Destination,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
) {
    HOME(Destination.Home, R.string.nav_home, Icons.Outlined.Home, Icons.Filled.Home),
    LEARN(Destination.Learn, R.string.nav_learn, Icons.Outlined.School, Icons.Filled.School),
    PRACTICE(Destination.Practice, R.string.nav_practice, Icons.Outlined.Mic, Icons.Filled.Mic),
    LIBRARY(Destination.Library, R.string.nav_library, Icons.Outlined.Folder, Icons.Filled.Folder),
    PROFILE(Destination.Profile, R.string.nav_profile, Icons.Outlined.Person, Icons.Filled.Person),
}
