package org.example.project.data.services

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Query
import org.example.project.domain.data.Prompt
import org.example.project.domain.data.Recipe
import org.example.project.domain.data.RecipePreview

interface RecipeService {
    @POST("recipes/ai-generate")
    suspend fun generatedRecipe(@Body prompt: Prompt) : RecipePreview

    @GET("recipes")
    suspend fun getRecipeByUserId( @Query("userId") userId : Int) : List<Recipe>

    @POST("recipes")
    suspend fun saveGeneratedRecipe(@Body request: Prompt) : Recipe
}