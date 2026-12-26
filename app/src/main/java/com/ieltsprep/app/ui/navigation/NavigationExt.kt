package com.ieltsprep.app.ui.navigation

import androidx.navigation.NavController

/**
 * Single entry point for moving between screens.
 * Tabs keep their own state, other screens are pushed on top.
 */
fun NavController.navigateTo(destination: Destination) {
    if (destination.isTopLevel) {
        navigate(destination) {
            popUpTo<Destination.Home> { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    } else {
        navigate(destination)
    }
}
