package com.example.placesapp.ui.screens.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.placesapp.ui.theme.BgLight
import com.example.placesapp.ui.theme.Terracotta
import com.example.placesapp.ui.theme.TextDark
import com.example.placesapp.ui.theme.TextGray

/**
 * LoginScreen — "Welcome Back!" ეკრანი.
 * onLoginSuccess → ნავიგაცია Home-ზე, onNavigateSignup → Sign up ეკრანზე.
 */
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateSignup: () -> Unit,
    viewModel: AuthViewModel = viewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    // successEvent-ს ვუსმენთ ერთჯერადად → ნავიგაცია
    LaunchedEffect(Unit) {
        viewModel.successEvent.collect { onLoginSuccess() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
    ) {
        Spacer(Modifier.height(40.dp))
        Text("Welcome Back! 😍", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextDark)
        Spacer(Modifier.height(8.dp))
        Text(
            "Happy to see you again! Please enter your email and password to login to your account.",
            fontSize = 14.sp, color = TextGray
        )
        Spacer(Modifier.height(28.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it; viewModel.clearError() },
            placeholder = { Text("Email Address") },
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(14.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it; viewModel.clearError() },
            placeholder = { Text("Your Password") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Spacer(Modifier.height(8.dp))
            Text(error!!, color = Color.Red, fontSize = 13.sp)
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = { viewModel.login(email, password) },
            enabled = !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = Terracotta),
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth().height(54.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.height(22.dp))
            } else {
                Text("Login", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Divider(Modifier.weight(1f))
            Text("  Or  ", color = TextGray, fontSize = 13.sp)
            Divider(Modifier.weight(1f))
        }
        Spacer(Modifier.height(18.dp))

        OutlinedButton(
            onClick = { viewModel.login("google@user.com", "google") },
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth().height(54.dp)
        ) {
            Text("G  Login with Google", color = TextDark, fontWeight = FontWeight.SemiBold)
        }

        Spacer(Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Don't have an account? ", color = TextGray, fontSize = 14.sp)
            TextButton(onClick = onNavigateSignup) {
                Text("Sign up", color = TextDark, fontWeight = FontWeight.Bold)
            }
        }
    }
}
