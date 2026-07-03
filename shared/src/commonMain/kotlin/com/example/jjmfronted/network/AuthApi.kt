package com.example.jjmfronted.network

import com.example.jjmfronted.models.AuthResponse
import com.example.jjmfronted.models.LoginRequest
import com.example.jjmfronted.models.RegisterRequest
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

object AuthApi {

    private const val BASE_URL = "https://jjmbackend-production.up.railway.app"
    private val json = Json { ignoreUnknownKeys = true }

    private val client = HttpClient {
        install(ContentNegotiation) {
            json(json)
        }
    }

    private suspend fun handleResponse(response: HttpResponse): Result<AuthResponse> {
        return if (response.status.isSuccess()) {
            runCatching { response.body<AuthResponse>() }
        } else {
            val errorBody = try { response.body<Map<String, String>>() } catch (_: Exception) { null }
            val message = errorBody?.get("error") ?: "Error del servidor (${response.status.value})"
            Result.failure(Exception(message))
        }
    }

    suspend fun login(email: String, password: String): Result<AuthResponse> {
        return try {
            val response = client.post("$BASE_URL/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(email, password))
            }
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(Exception("Error de conexi\u00f3n: ${e.message}"))
        }
    }

    suspend fun register(email: String, password: String, name: String, role: String = "ESTUDIANTE"): Result<AuthResponse> {
        return try {
            val response = client.post("$BASE_URL/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(RegisterRequest(email, password, name, role))
            }
            handleResponse(response)
        } catch (e: Exception) {
            Result.failure(Exception("Error de conexi\u00f3n: ${e.message}"))
        }
    }

    suspend fun health(): Result<Map<String, String>> {
        return runCatching {
            val response = client.get("$BASE_URL/health")
            response.body()
        }
    }
}
