package org.example.project.data.services

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import org.example.project.domain.data.AuthResponse
import org.example.project.domain.data.LoginBody
import org.example.project.domain.data.RegisterBody

interface AuthService {
    @POST("auth/register")
    suspend fun register(@Body request: RegisterBody) : AuthResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginBody) : AuthResponse
}