package com.example.jjmfronted.navigation

import androidx.compose.runtime.*
import com.example.jjmfronted.screens.ProfileScreen
import com.example.jjmfronted.screens.NotificationsScreen
import com.example.jjmfronted.screens.company.*

sealed class CompanyScreen {
    data object Home : CompanyScreen()
    data object Vacancies : CompanyScreen()
    data object Requests : CompanyScreen()
    data object Attendance : CompanyScreen()
    data object Documents : CompanyScreen()
    data object Profile : CompanyScreen()
    data object Notifications : CompanyScreen()
}

/**
 * Navegaci�n independiente para el rol Empresa.
 */
@Composable
fun CompanyNavigation(
    user: com.example.jjmfronted.models.User,
    onLogout: () -> Unit
) {
    var currentScreen by remember { mutableStateOf<CompanyScreen>(CompanyScreen.Home) }

    when (val screen = currentScreen) {
        is CompanyScreen.Home -> {
            CompanyHomeScreen(
                onVacanciesClick = { currentScreen = CompanyScreen.Vacancies },
                onRequestsClick = { currentScreen = CompanyScreen.Requests },
                onAttendanceClick = { currentScreen = CompanyScreen.Attendance },
                onDocumentsClick = { currentScreen = CompanyScreen.Documents },
                onProfileClick = { currentScreen = CompanyScreen.Profile },
                onNotificationsClick = { currentScreen = CompanyScreen.Notifications },
                onLogout = onLogout
            )
        }

        is CompanyScreen.Vacancies -> {
            CompanyVacanciesScreen(
                onBack = { currentScreen = CompanyScreen.Home }
            )
        }

        is CompanyScreen.Requests -> {
            CompanyRequestsScreen(
                onBack = { currentScreen = CompanyScreen.Home }
            )
        }

        is CompanyScreen.Attendance -> {
            AttendanceScreen(
                onBack = { currentScreen = CompanyScreen.Home }
            )
        }

        is CompanyScreen.Documents -> {
            CompanyDocumentsScreen(
                onBack = { currentScreen = CompanyScreen.Home }
            )
        }

        is CompanyScreen.Profile -> {
            ProfileScreen(
                user = null,
                onBack = { currentScreen = CompanyScreen.Home },
                onLogout = onLogout
            )
        }

        is CompanyScreen.Notifications -> {
            NotificationsScreen(
                onBack = { currentScreen = CompanyScreen.Home },
                userId = user.id
            )
        }
    }
}
