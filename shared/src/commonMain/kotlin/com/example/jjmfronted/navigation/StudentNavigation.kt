package com.example.jjmfronted.navigation

import androidx.compose.runtime.*
import com.example.jjmfronted.models.MockVacancy
import com.example.jjmfronted.models.User
import com.example.jjmfronted.screens.ProfileScreen
import com.example.jjmfronted.screens.NotificationsScreen
import com.example.jjmfronted.screens.student.*

/**
 * Estados de navegaci�n para el flujo del rol Estudiante.
 * Cada estado representa una pantalla que el estudiante puede visitar.
 */
sealed class StudentScreen {
    data object Home : StudentScreen()
    data class VacancyDetail(val vacancy: MockVacancy) : StudentScreen()
    data object Applications : StudentScreen()
    data object Documents : StudentScreen()
    data object Map : StudentScreen()
    data object Profile : StudentScreen()
    data object Notifications : StudentScreen()
}

/**
 * Navegaci�n independiente para el rol Estudiante.
 * Gestiona sus propias pantallas y estado interno,
 * manteniendo solo la referencia al usuario y el callback de logout.
 */
@Composable
fun StudentNavigation(
    user: User,
    onLogout: () -> Unit
) {
    var currentScreen by remember { mutableStateOf<StudentScreen>(StudentScreen.Home) }

    when (val screen = currentScreen) {
        is StudentScreen.Home -> {
            StudentHomeScreen(
                user = user,
                onVacancyClick = { vacancy ->
                    currentScreen = StudentScreen.VacancyDetail(vacancy)
                },
                onApplicationsClick = { currentScreen = StudentScreen.Applications },
                onDocumentsClick = { currentScreen = StudentScreen.Documents },
                onMapClick = { currentScreen = StudentScreen.Map },
                onProfileClick = { currentScreen = StudentScreen.Profile },
                onNotificationsClick = { currentScreen = StudentScreen.Notifications },
                onLogout = onLogout
            )
        }

        is StudentScreen.VacancyDetail -> {
            VacancyDetailScreen(
                vacancy = screen.vacancy,
                onBack = { currentScreen = StudentScreen.Home },
                onApply = { currentScreen = StudentScreen.Applications }
            )
        }

        is StudentScreen.Applications -> {
            ApplicationStatusScreen(
                onBack = { currentScreen = StudentScreen.Home }
            )
        }

        is StudentScreen.Documents -> {
            StudentDocumentsScreen(
                onBack = { currentScreen = StudentScreen.Home }
            )
        }

        is StudentScreen.Map -> {
            MapScreen(
                onBack = { currentScreen = StudentScreen.Home },
                onVacancyClick = { vacancy ->
                    currentScreen = StudentScreen.VacancyDetail(vacancy)
                }
            )
        }

        is StudentScreen.Profile -> {
            ProfileScreen(
                user = user,
                onBack = { currentScreen = StudentScreen.Home },
                onLogout = onLogout
            )
        }

        is StudentScreen.Notifications -> {
            NotificationsScreen(
                onBack = { currentScreen = StudentScreen.Home },
                userId = user.id
            )
        }
    }
}
