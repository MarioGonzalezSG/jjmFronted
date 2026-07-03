package com.example.jjmfronted.navigation

import androidx.compose.runtime.*
import com.example.jjmfronted.screens.ProfileScreen
import com.example.jjmfronted.screens.NotificationsScreen
import com.example.jjmfronted.screens.admin.*

sealed class AdminScreen {
    data object Home : AdminScreen()
    data object Documents : AdminScreen()
    data object Deliveries : AdminScreen()
    data object Profile : AdminScreen()
    data object Notifications : AdminScreen()
}

/**
 * Navegaci�n independiente para el rol Administrador / Vinculaci�n.
 */
@Composable
fun AdminNavigation(
    user: com.example.jjmfronted.models.User,
    onLogout: () -> Unit
) {
    var currentScreen by remember { mutableStateOf<AdminScreen>(AdminScreen.Home) }

    when (val screen = currentScreen) {
        is AdminScreen.Home -> {
            AdminHomeScreen(
                onDocumentsClick = { currentScreen = AdminScreen.Documents },
                onDeliveriesClick = { currentScreen = AdminScreen.Deliveries },
                onProfileClick = { currentScreen = AdminScreen.Profile },
                onNotificationsClick = { currentScreen = AdminScreen.Notifications },
                onLogout = onLogout
            )
        }

        is AdminScreen.Documents -> {
            AdminDocumentsScreen(
                onBack = { currentScreen = AdminScreen.Home }
            )
        }

        is AdminScreen.Deliveries -> {
            AdminDeliveriesScreen(
                onBack = { currentScreen = AdminScreen.Home }
            )
        }

        is AdminScreen.Profile -> {
            ProfileScreen(
                user = null,
                onBack = { currentScreen = AdminScreen.Home },
                onLogout = onLogout
            )
        }

        is AdminScreen.Notifications -> {
            NotificationsScreen(
                onBack = { currentScreen = AdminScreen.Home },
                userId = user.id
            )
        }
    }
}
