package com.ieltsprep.app.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ieltsprep.app.ui.navigation.AppBottomBar
import com.ieltsprep.app.ui.navigation.AppNavHost
import com.ieltsprep.app.ui.navigation.TopLevelDestination
import com.ieltsprep.app.ui.navigation.isTopLevelTab
import com.ieltsprep.app.ui.navigation.navigateTo

/** App shell: bottom bar on the five tabs, hidden on deeper screens. */
@Composable
fun IeltsPrepRoot() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        // Each screen handles its own top inset, so the shell adds none.
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (currentDestination.isTopLevelTab()) {
                AppBottomBar(
                    currentDestination = currentDestination,
                    onTabSelected = { tab: TopLevelDestination -> navController.navigateTo(tab.route) },
                )
            }
        },
    ) { padding ->
        AppNavHost(
            navController = navController,
            modifier = Modifier
                .padding(padding)
                .consumeWindowInsets(padding),
        )
    }
}
