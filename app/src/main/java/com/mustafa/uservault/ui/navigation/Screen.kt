package com.mustafa.uservault.ui.navigation

sealed class Screen(val route: String) {
    data object Input : Screen("input_screen")
    data object Display : Screen("display_screen")
    data object Setting : Screen("setting_screen")
}