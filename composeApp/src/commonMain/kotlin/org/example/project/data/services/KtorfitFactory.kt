package org.example.project.data.services

import de.jensklingenberg.ktorfit.Ktorfit
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorfitFactory{
    val baseUrl = "https://recipes.pjasoft.com/api/"

    // Clientes http, axios, fetch
    // No tenemos la certeza de que la api va a responder con success

    private val httpClient = HttpClient {
        expectSuccess = false
        // Permite que la api tarde mas en su respuesta, (por defecto solo da 10 seg)
        install(HttpTimeout){
            requestTimeoutMillis = 40000
            connectTimeoutMillis = 40000
            socketTimeoutMillis = 40000
        }
        install(ContentNegotiation){
            json(
                Json {
                    isLenient = true // Permite Json imperfectos o incompletos
                    ignoreUnknownKeys = true // Ignora propiedades no mapeadas
                }
            )
        }
        defaultRequest {
            contentType(ContentType.Application.Json)
            accept(ContentType.Application.Json)
        }
    }

    private val ktorfit = Ktorfit
        .Builder()
        .httpClient(httpClient)
        .baseUrl(baseUrl)
        .build()

    fun createAuthService() : AuthService {
        return ktorfit.createAuthService()
    }

    fun createRecipeService() : RecipeService {
        return ktorfit.createRecipeService()
    }
}