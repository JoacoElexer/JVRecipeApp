package org.example.project.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.example.project.data.services.KtorfitFactory
import org.example.project.domain.data.Prompt
import org.example.project.domain.data.Recipe
import org.example.project.domain.data.RecipePreview

class HomeViewModel : ViewModel() {
    private val recipeService = KtorfitFactory.getRecipeService()
    var ingredients by mutableStateOf("")
    var generatedRecipe by mutableStateOf<RecipePreview?>(null)
    var recentRecipes by mutableStateOf<List<Recipe>>(listOf())
    var recipes by mutableStateOf<List<Recipe>>(listOf())
    val userId = 2

    init {
        loadRecipes()
    }

    fun loadRecipes() {
        viewModelScope.launch {
            try {
                val result = recipeService.getRecipeByUserId(userId)
                recipes = result
                recentRecipes = recipes.takeLast(5).reversed()
            } catch (e: Exception) {
                println(e.toString())
            }
        }
    }

    fun generateRecipe() {
        viewModelScope.launch {
            try {
                val prompt = Prompt(
                    ingredients = ingredients
                )
                val result = recipeService.generateRecipe(prompt)
                generatedRecipe = result
                println(result.toString())
            } catch (e: Exception) {
                println(e.toString())
            }
        }
    }
}