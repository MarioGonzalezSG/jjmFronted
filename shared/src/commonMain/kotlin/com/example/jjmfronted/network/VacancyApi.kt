package com.example.jjmfronted.network

import com.example.jjmfronted.models.Vacancy
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*

/**
 * API cliente para obtener las vacantes desde el backend.
 *
 * Sigue el mismo patr�n que [AuthApi]:
 * - Ktor HttpClient como motor de red
 * - ContentNegotiation con JSON para serializaci�n
 * - Misma BASE_URL que el resto de la aplicaci�n
 *
 * Este objeto es utilizado por [VacancyCheckWorker] en segundo plano
 * para consultar nuevas vacantes peri�dicamente.
 */
object VacancyApi {

    /** URL base del backend (misma que AuthApi) */
    private const val BASE_URL = "https://jjmbackend-production.up.railway.app"

    /** Cliente HTTP compartido */
    private val client = HttpClient {
        install(ContentNegotiation) {
            json()
        }
    }

    /**
     * Obtiene todas las vacantes activas desde el backend.
     *
     * Realiza una petici�n GET a /vacancies y deserializa
     * la respuesta JSON en una lista de objetos [Vacancy].
     *
     * @return Result con la lista de vacantes si la operaci�n
     *         fue exitosa, o con el error en caso contrario.
     */
    suspend fun getVacancies(): Result<List<Vacancy>> {
        return runCatching {
            val response = client.get("$BASE_URL/vacancies")
            response.body<List<Vacancy>>()
        }
    }
}
