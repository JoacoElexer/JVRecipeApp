package org.example.project.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.example.project.data.services.KtorfitFactory
import org.example.project.domain.data.LoginBody
import org.example.project.domain.data.RegisterBody

class RecipeAppAuthViewModel() : ViewModel(){
    // DE ALGUNA FORMA !!! CREAR LA INSTANCIA DE KTORFIT
    // CREAR EL SERVICIO DE AUTH
    // MANDAR A LLAMAR A LA API CON LOS DATOS QUE ME PIDEN
    var message by mutableStateOf("")
    val authService = KtorfitFactory.getAuthService()

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            try {
                val registerBody = RegisterBody(
                    name = name,
                    email = email,
                    password = password)
                val result = authService.register(registerBody)
                if(result.isLogged){
                    // El usuario se registro y debo navegar a otra pantalla
                    // TODO: Crear navegacion a homescreen

                } else {
                    // No se pudo crear el usuario
                    message = result.message
                }
                println(result.toString())
            } catch (
                e: Exception
            ){
                message = "No se pudo registrar el usuario"
                println(e.toString())
            }
        }
    }
    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val request = LoginBody(
                    email = email,
                    password = password
                )
                val response = authService.login(request)
                if(response.isLogged){
                    // TODO: Navegar a homescreen y guardar el user ID en memoria

                } else {
                    message = response.message
                }
            }catch (
                e: Exception
            ){
                println(e.toString())
            }
        }
    }
}