package com.example.jjmfronted.worker

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

/**
 * Programador de tareas peri�dicas usando WorkManager.
 *
 * Configura el [VacancyCheckWorker] para ejecutarse cada 6 horas
 * en segundo plano, incluso si la aplicaci�n est� cerrada.
 *
 * WorkManager garantiza la ejecuci�n respetando:
 * - Doze Mode (Android 6+): usa ventanas de mantenimiento
 * - Battery Optimization: agrupa trabajos para ahorrar bater�a
 * - Reintentos autom�ticos: con backoff exponencial en caso de error
 *
 * El intervalo m�nimo real puede variar seg�n la versi�n de Android
 * y las condiciones del dispositivo (bater�a baja, modo reposo, etc.).
 */
object WorkScheduler {

    /** Nombre �nico para identificar el trabajo peri�dico */
    private const val WORK_NAME = "vacancy_check_work"

    /** Intervalo de ejecuci�n en horas */
    private const val INTERVAL_HOURS = 6L

    /**
     * Programa la tarea peri�dica de verificaci�n de vacantes.
     *
     * Si ya existe una tarea programada con el mismo nombre,
     * no se crea una nueva (evita duplicados en cada
     * reinicio de la aplicaci�n).
     *
     * @param context Contexto de la aplicaci�n
     */
    fun schedule(context: Context) {
        val workManager = WorkManager.getInstance(context)

        // Verificar si ya existe un trabajo programado
        val existingWork = workManager.getWorkInfosForUniqueWork(WORK_NAME).get()

        val isAlreadyScheduled = existingWork.any {
            it.state == WorkInfo.State.ENQUEUED ||
            it.state == WorkInfo.State.RUNNING
        }

        if (isAlreadyScheduled) {
            // Ya hay un trabajo programado, no duplicar
            return
        }

        // Crear la solicitud de trabajo peri�dico
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED) // Requiere conexi�n a Internet
            .build()

        val workRequest = PeriodicWorkRequestBuilder<VacancyCheckWorker>(
            INTERVAL_HOURS, TimeUnit.HOURS
        )
            .setConstraints(constraints)
            .setBackoffCriteria(
                BackoffPolicy.EXPONENTIAL,
                1, TimeUnit.MINUTES
            )
            .build()

        // Registrar el trabajo como "UniqueWork" para evitar duplicados
        workManager.enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP, // Mantener el existente si ya hay uno
            workRequest
        )
    }
}
