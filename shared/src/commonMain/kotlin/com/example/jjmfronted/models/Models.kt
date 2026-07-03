package com.example.jjmfronted.models

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

@Serializable
data class RegisterRequest(
    val email: String,
    val password: String,
    val name: String,
    val role: String = "STUDENT"
)

@Serializable
data class AuthResponse(
    val token: String? = null,
    val user: User
)

@Serializable
data class User(
    val id: Int,
    val email: String,
    val name: String,
    val role: String = "STUDENT"
)

/**
 * Modelo de datos para la respuesta de la API de vacantes.
 * Se utiliza en el Worker de segundo plano (VacancyCheckWorker)
 * para obtener las vacantes desde el backend.
 *
 * Separado de MockVacancy (datos de prueba) para mantener
 * la compatibilidad con la serializaci�n JSON de Ktor.
 *
 * @property id Identificador �nico de la vacante
 * @property companyId ID de la empresa que publica
 * @property companyName Nombre de la empresa
 * @property title T�tulo del puesto
 * @property description Descripci�n de actividades
 * @property requirements Requisitos de postulaci�n
 * @property area �rea de conocimiento
 * @property location Ubicaci�n
 * @property duration Duraci�n del periodo
 * @property schedule Horario
 * @property slots Cupos totales
 * @property appliedCount Postulaciones recibidas
 * @property isActive Estado de la vacante
 * @property createdAt Fecha de creaci�n (ISO)
 */
@Serializable
data class Vacancy(
    val id: Int,
    val companyId: Int,
    val companyName: String,
    val title: String,
    val description: String,
    val requirements: String,
    val area: String,
    val location: String,
    val duration: String,
    val schedule: String,
    val slots: Int,
    val appliedCount: Int = 0,
    val isActive: Boolean = true,
    val createdAt: String = ""
)
