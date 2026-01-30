package com.mustafa.uservault.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mustafa.uservault.ui.feature.display.DisplayScreen
import com.mustafa.uservault.ui.feature.input.InputScreen
import com.mustafa.uservault.ui.feature.setting.SettingsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Input.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Screen.Input.route) {
            InputScreen(
                onNavigateToDisplay = {
                    navController.navigate(Screen.Display.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Setting.route)
                }
            )
        }

        composable(route = Screen.Display.route) {
            DisplayScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Screen.Setting.route) {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
