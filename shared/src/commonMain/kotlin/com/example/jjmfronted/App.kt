package com.example.jjmfronted

import androidx.compose.runtime.*
import com.example.jjmfronted.models.User
import com.example.jjmfronted.models.UserRole
import com.example.jjmfronted.navigation.AdminNavigation
import com.example.jjmfronted.navigation.CompanyNavigation
import com.example.jjmfronted.navigation.StudentNavigation
import com.example.jjmfronted.network.AuthApi
import com.example.jjmfronted.screens.auth.ForgotPasswordScreen
import com.example.jjmfronted.screens.auth.LoginScreen
import com.example.jjmfronted.screens.auth.RegisterScreen
import com.example.jjmfronted.ui.theme.JJMTheme
import kotlinx.coroutines.launch

/**
 * Estados globales de autenticaci�n.
 * Maneja el flujo de login, registro y recuperaci�n de contrase�a.
 */
sealed class AuthScreen {
    data object Login : AuthScreen()
    data object Register : AuthScreen()
    data object ForgotPassword : AuthScreen()
}

/**
 * Punto de entrada principal de la aplicaci�n.
 * Act�a como router global:
 * 1. Si no hay usuario autenticado -> flujo de Auth
 * 2. Si hay usuario -> navegaci�n seg�n su rol
 */
@Composable
fun App(onUserChanged: ((User) -> Unit)? = null) {
    JJMTheme {
        var authScreen by remember { mutableStateOf<AuthScreen>(AuthScreen.Login) }
        var currentUser by remember { mutableStateOf<User?>(null) }
        var currentRole by remember { mutableStateOf(UserRole.STUDENT) }
        var isLoading by remember { mutableStateOf(false) }
        var error by remember { mutableStateOf<String?>(null) }
        val scope = rememberCoroutineScope()

        // Router principal: sin autenticaci�n -> Auth, con autenticaci�n -> Rol
        if (currentUser == null) {
            when (authScreen) {
                is AuthScreen.Login -> {
                    LoginScreen(
                        onLogin = { email, password ->
                            scope.launch {
                                isLoading = true
                                error = null
                                val result = AuthApi.login(email, password)
                                result.fold(
                                    onSuccess = { response ->
                                        currentUser = response.user
                                        currentRole = UserRole.fromBackendRole(response.user.role)
                                        onUserChanged?.invoke(response.user)
                                        isLoading = false
                                    },
                                    onFailure = { e ->
                                        error = e.message ?: "Credenciales inv\u00e1lidas"
                                        isLoading = false
                                    }
                                )
                            }
                        },
                        onNavigateToRegister = { authScreen = AuthScreen.Register; error = null },
                        onNavigateToForgotPassword = { authScreen = AuthScreen.ForgotPassword },
                        isLoading = isLoading,
                        error = error
                    )
                }

                is AuthScreen.Register -> {
                    RegisterScreen(
                        onRegister = { email, password, name, role ->
                            scope.launch {
                                isLoading = true
                                error = null
                                val result = AuthApi.register(email, password, name, role.backendRole)
                                result.fold(
                                    onSuccess = { response ->
                                        currentUser = response.user
                                        currentRole = role
                                        onUserChanged?.invoke(response.user)
                                        isLoading = false
                                    },
                                    onFailure = { e ->
                                        error = e.message ?: "Error al registrarse"
                                        isLoading = false
                                    }
                                )
                            }
                        },
                        onNavigateToLogin = { authScreen = AuthScreen.Login; error = null },
                        isLoading = isLoading,
                        error = error
                    )
                }

                is AuthScreen.ForgotPassword -> {
                    ForgotPasswordScreen(onBack = { authScreen = AuthScreen.Login })
                }
            }
        } else {
            // Usuario autenticado -> navegaci�n por rol
            when (currentRole) {
                UserRole.STUDENT -> StudentNavigation(
                    user = currentUser!!,
                    onLogout = {
                        currentUser = null
                        authScreen = AuthScreen.Login
                    }
                )

                UserRole.COMPANY -> CompanyNavigation(
                    user = currentUser!!,
                    onLogout = {
                        currentUser = null
                        authScreen = AuthScreen.Login
                    }
                )

                UserRole.ADMIN -> AdminNavigation(
                    user = currentUser!!,
                    onLogout = {
                        currentUser = null
                        authScreen = AuthScreen.Login
                    }
                )
            }
        }
    }
}
