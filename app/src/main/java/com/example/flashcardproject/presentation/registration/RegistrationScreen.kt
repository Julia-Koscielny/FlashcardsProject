package com.example.flashcardproject.presentation.registration

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.flashcardproject.data.user.RegistrationResult
import com.example.flashcardproject.presentation.user.UserViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.sp

@Composable
fun RegistrationScreen(
    userViewModel: UserViewModel,
    onRegistrationSuccess: (Long) -> Unit,
    onLoginClick: () -> Unit
) {
   var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
   var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(userViewModel) {
        userViewModel.registrationResult.collect { result ->
            when(result){
                is RegistrationResult.Success ->  {
                    onRegistrationSuccess(result.userId)
                }

                RegistrationResult.UsernameTaken -> {
                    errorMessage = "Username is already taken"
                }

                RegistrationResult.Error -> {
                  errorMessage = "Registration failed"
                }

            }
        }
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome",
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = username,
            onValueChange = {username = it},
            label = {Text("Username")},
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            singleLine = true

        )

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = {Text("Password")},
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            singleLine = true

        )

        errorMessage?.let {message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Button(
            onClick = {
                errorMessage = null
                userViewModel.register(username, password)
            },
            enabled = username.isNotBlank() && password.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(text = "Submit", fontSize = 16.sp)
        }

        Button(
            onClick = onLoginClick
        ){}
    }
}