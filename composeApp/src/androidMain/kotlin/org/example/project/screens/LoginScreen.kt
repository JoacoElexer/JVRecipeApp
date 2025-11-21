package org.example.project.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.example.project.ui.viewModels.RecipeAppAuthViewModel

@Composable
fun LoginScreen(){
    val colors = MaterialTheme.colorScheme
    val authViewModel : RecipeAppAuthViewModel = viewModel()
    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    Box (
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ){
        Box (
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
                .background(colors.primary)
        ){

        }
        Column(
            modifier = Modifier
                .align(alignment = Alignment.Center)
                .width(300.dp)
                .height(400.dp)
                .padding(horizontal = 10.dp)
                .shadow(10.dp, RoundedCornerShape(40.dp))
                .clip(RoundedCornerShape(40.dp))
                .background(colors.surface),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Crear Cuenta"
            )
            OutlinedTextField(
                value = email,
                onValueChange = {email = it},
                placeholder = {
                    Text(
                        "Correo electronico"
                    )
                }
            )
            OutlinedTextField(
                value = password,
                onValueChange = {password = it},
                placeholder = {
                    Text(
                        "Contraseña",
                        color = colors.onSurfaceVariant
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    cursorColor = colors.primary
                )
            )
            Button(
                onClick = {
                    if(email.isBlank() || password.isBlank()){ return@Button }
                    authViewModel.login(
                        email,
                        password
                    )
                }
            ) {
                Text(
                    "Registrarse"
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)

@Composable
fun LoginPreview(){
    LoginScreen()
}