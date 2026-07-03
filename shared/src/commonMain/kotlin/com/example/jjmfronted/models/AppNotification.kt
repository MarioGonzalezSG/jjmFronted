package com.example.jjmfronted.models

import kotlinx.serialization.Serializable

@Serializable
data class AppNotification(
    val id: Int,
    val title: String,
    val message: String,
    val type: NotificationType,
    val createdAt: String,
    val isRead: Boolean = false,
    val relatedId: Int? = null,
    val userId: Int = 0
)

@Serializable
enum class NotificationType {
    VACANCY_NEW,
    APPLICATION_UPDATE,
    MESSAGE,
    DOCUMENT,
    REMINDER,
    SYSTEM
}
