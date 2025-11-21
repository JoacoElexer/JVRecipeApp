package org.example.project

import androidx.compose.runtime.*
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.example.project.ui.Screens.LoginScreen
import org.example.project.ui.Theme.RecipeTheme

@Preview
@Composable
fun App() {
    RecipeTheme {
        LoginScreen()
    }
}