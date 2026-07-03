package com.example.jjmfronted.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.jjmfronted.getUserId
import com.example.jjmfronted.network.CreateNotificationRequest
import com.example.jjmfronted.network.NotificationApi
import com.example.jjmfronted.network.VacancyApi

class VacancyCheckWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            val userId = getUserId(applicationContext)

            val result = VacancyApi.getVacancies()

            result.fold(
                onSuccess = { vacancies ->
                    if (vacancies.isEmpty()) {
                        return@fold Result.success()
                    }

                    val store = NotifiedVacancyStore(applicationContext)
                    val newVacancies = store.filterNewVacancies(vacancies)

                    if (newVacancies.isEmpty()) {
                        return@fold Result.success()
                    }

                    val notificationHelper = NotificationHelper(applicationContext)

                    val maxIndividual = minOf(newVacancies.size, 3)
                    for (i in 0 until maxIndividual) {
                        val vacancy = newVacancies[i]
                        notificationHelper.showNewVacancyNotification(
                            companyName = vacancy.companyName,
                            title = vacancy.title
                        )
                        store.markAsNotified(vacancy.id)

                        // Persistir notificaci�n en el backend si hay userId v�lido
                        if (userId > 0) {
                            NotificationApi.createNotification(
                                CreateNotificationRequest(
                                    userId = userId,
                                    title = "Nueva vacante: ${vacancy.title}",
                                    message = "${vacancy.companyName} busca: ${vacancy.title} en ${vacancy.location}",
                                    type = "VACANCY_NEW",
                                    relatedId = vacancy.id
                                )
                            )
                        }
                    }

                    if (newVacancies.size > 3) {
                        notificationHelper.showMultipleVacanciesNotification(
                            count = newVacancies.size - 3
                        )
                        if (userId > 0) {
                            NotificationApi.createNotification(
                                CreateNotificationRequest(
                                    userId = userId,
                                    title = "${newVacancies.size - 3} vacantes m�s disponibles",
                                    message = "Hay ${newVacancies.size - 3} vacantes adicionales para ti.",
                                    type = "VACANCY_NEW"
                                )
                            )
                        }
                    }

                    store.markMultipleAsNotified(
                        newVacancies.map { it.id }
                    )

                    Result.success()
                },
                onFailure = { error ->
                    Result.retry()
                }
            )
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
