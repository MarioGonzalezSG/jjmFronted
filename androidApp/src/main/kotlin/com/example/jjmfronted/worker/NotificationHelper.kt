package com.example.jjmfronted.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

/**
 * Clase auxiliar para la creaci�n y env�o de notificaciones
 * locales relacionadas con nuevas vacantes.
 *
 * Gestiona:
 * - Creaci�n del canal de notificaciones (requerido en Android 8+)
 * - Construcci�n de la notificaci�n con la informaci�n de la vacante
 * - Validaci�n de permisos en Android 13+
 *
 * @param context Contexto de la aplicaci�n
 */
class NotificationHelper(private val context: Context) {

    companion object {
        /** ID del canal de notificaciones para nuevas vacantes */
        private const val CHANNEL_ID = "new_vacancies_channel"

        /** Nombre visible del canal en la configuraci�n del sistema */
        private const val CHANNEL_NAME = "Nuevas vacantes"

        /** Descripci�n del canal */
        private const val CHANNEL_DESC = "Notificaciones cuando aparecen nuevas vacantes"

        /** ID incremental para cada notificaci�n */
        private var notificationId = 1000
    }

    /**
     * Inicializa el canal de notificaciones.
     * Debe llamarse antes de mostrar cualquier notificaci�n.
     * Es seguro llamarlo m�ltiples veces.
     */
    fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = CHANNEL_DESC
            }
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    /**
     * Muestra una notificaci�n local con la informaci�n de la vacante.
     *
     * @param companyName Nombre de la empresa que publica la vacante
     * @param title T�tulo o puesto de la vacante
     */
    fun showNewVacancyNotification(companyName: String, title: String) {
        // Crear el canal la primera vez
        createNotificationChannel()

        // Construir la notificaci�n
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("\uD83D\uDC4B \u00a1Nueva vacante disponible!")
            .setContentText("$companyName busca: $title")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("$companyName ha publicado una nueva vacante:\n\n$title\n\nRevisa las vacantes disponibles para m\u00e1s detalles.")
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        // Mostrar la notificaci�n (verifica permiso en Android 13+)
        try {
            NotificationManagerCompat.from(context).notify(notificationId++, notification)
        } catch (e: SecurityException) {
            // Si no se concedi� el permiso POST_NOTIFICATIONS en Android 13+,
            // la notificaci�n no se muestra silenciosamente.
            // El canal sigue existiendo para cuando el usuario conceda el permiso.
        }
    }

    /**
     * Muestra una notificaci�n resumen cuando hay m�ltiples
     * vacantes nuevas detectadas al mismo tiempo.
     *
     * @param count Cantidad de nuevas vacantes encontradas
     */
    fun showMultipleVacanciesNotification(count: Int) {
        createNotificationChannel()

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("\uD83D\uDCE2 $count nuevas vacantes disponibles")
            .setContentText("Hay $count nuevas oportunidades para ti.")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("Se detectaron $count nuevas vacantes.\n\nIngresa a la aplicaci\u00f3n para revisarlas.")
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(notificationId++, notification)
        } catch (_: SecurityException) { }
    }
}
