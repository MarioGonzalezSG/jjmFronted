package com.example.jjmfronted.worker

import android.content.Context
import android.content.SharedPreferences

/**
 * Almac�n local que guarda los IDs de las vacantes que ya
 * han sido notificadas al usuario.
 *
 * Utiliza SharedPreferences para persistir los datos entre
 * ejecuciones del Worker, evitando que se muestren
 * notificaciones repetidas para las mismas vacantes.
 *
 * Los IDs se almacenan como un String separado por comas:
 * "1,2,3,5" para los IDs notificados {1, 2, 3, 5}.
 */
class NotifiedVacancyStore(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("vacancy_notifications", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_NOTIFIED_IDS = "notified_ids"
        private const val SEPARATOR = ","
    }

    /**
     * Obtiene el conjunto de IDs de vacantes ya notificadas.
     */
    fun getNotifiedIds(): Set<Int> {
        val stored = prefs.getString(KEY_NOTIFIED_IDS, "") ?: ""
        if (stored.isBlank()) return emptySet()
        return try {
            stored.split(SEPARATOR).mapNotNull { it.trim().toIntOrNull() }.toSet()
        } catch (e: Exception) {
            emptySet()
        }
    }

    /**
     * Convierte un conjunto de IDs a String separado por comas.
     */
    private fun encodeIds(ids: Set<Int>): String {
        return ids.sorted().joinToString(SEPARATOR)
    }

    /**
     * Registra una vacante como ya notificada.
     *
     * @param id ID de la vacante a marcar
     */
    fun markAsNotified(id: Int) {
        val ids = getNotifiedIds().toMutableSet()
        ids.add(id)
        prefs.edit().putString(KEY_NOTIFIED_IDS, encodeIds(ids)).apply()
    }

    /**
     * Verifica si una vacante ya fue notificada anteriormente.
     *
     * @param id ID de la vacante a verificar
     * @return true si ya fue notificada, false en caso contrario
     */
    fun isAlreadyNotified(id: Int): Boolean {
        return id in getNotifiedIds()
    }

    /**
     * Filtra una lista de vacantes, devolviendo solo aquellas
     * que a�n no han sido notificadas.
     *
     * @param vacancies Lista completa de vacantes
     * @return Lista de vacantes no notificadas
     */
    fun filterNewVacancies(vacancies: List<com.example.jjmfronted.models.Vacancy>): List<com.example.jjmfronted.models.Vacancy> {
        val notifiedIds = getNotifiedIds()
        return vacancies.filter { it.id !in notifiedIds }
    }

    /**
     * Registra m�ltiples vacantes como notificadas a la vez.
     *
     * @param ids Lista de IDs a marcar
     */
    fun markMultipleAsNotified(ids: List<Int>) {
        val currentIds = getNotifiedIds().toMutableSet()
        currentIds.addAll(ids)
        prefs.edit().putString(KEY_NOTIFIED_IDS, encodeIds(currentIds)).apply()
    }
}
