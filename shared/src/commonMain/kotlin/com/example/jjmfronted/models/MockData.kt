package com.example.jjmfronted.models

enum class UserRole(val displayName: String, val backendRole: String) {
    STUDENT("Estudiante", "ESTUDIANTE"),
    COMPANY("Empresa", "EMPRESA"),
    ADMIN("Vinculaci\u00f3n", "ADMINISTRADOR");

    companion object {
        fun fromBackendRole(role: String): UserRole {
            return entries.find { it.backendRole == role } ?: STUDENT
        }
    }
}

data class MockCompany(
    val id: Int,
    val name: String,
    val industry: String,
    val location: String,
    val latitude: Double,
    val longitude: Double,
    val description: String,
    val logoUrl: String = ""
)

data class MockVacancy(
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
    val isActive: Boolean = true
)

data class MockApplication(
    val id: Int,
    val vacancyId: Int,
    val vacancyTitle: String,
    val companyName: String,
    val studentName: String,
    val status: ApplicationStatus,
    val appliedDate: String
)

enum class ApplicationStatus { PENDING, ACCEPTED, REJECTED }

data class MockAttendance(
    val date: String,
    val status: AttendanceStatus,
    val justification: String = ""
)

enum class AttendanceStatus { PRESENT, ABSENT, JUSTIFIED }

data class MockDocument(
    val id: Int,
    val name: String,
    val type: String,
    val uploadedBy: String,
    val uploadDate: String,
    val studentName: String = ""
)

object MockData {

    val companies = listOf(
        MockCompany(1, "TechSolutions MX", "Tecnolog\u00eda", "Blvd. Felipe \u00c1ngeles 101, Tulancingo", 20.0833, -98.3667,
            "Empresa l\u00edder en desarrollo de software en Hidalgo."),
        MockCompany(2, "Hospital General", "Salud", "Av. Ju\u00e1rez 500, Tulancingo", 20.0790, -98.3690,
            "Hospital p\u00fablico con programas de servicio social en la regi\u00f3n."),
        MockCompany(3, "Despacho Contable RG", "Finanzas", "Calle Hidalgo 200, Tulancingo", 20.0850, -98.3640,
            "Despacho contable con m\u00e1s de 15 a\u00f1os de experiencia en Tulancingo."),
        MockCompany(4, "Constructora del Noreste", "Construcci\u00f3n", "Carretera M\u00e9xico-Tuxpan Km 2, Tulancingo", 20.0900, -98.3580,
            "Empresa constructora con proyectos en todo el estado de Hidalgo."),
        MockCompany(5, "Laboratorios Farma", "Farmac\u00e9utica", "Av. Universidad 800, Tulancingo", 20.0760, -98.3720,
            "Laboratorio farmac\u00e9utico con programas de pr\u00e1cticas profesionales."),
        MockCompany(6, "Bufete Jur\u00eddico AS", "Legal", "Calle Allende 150, Tulancingo", 20.0815, -98.3625,
            "Bufete jur\u00eddico especializado en derecho corporativo en Hidalgo.")
    )

    val vacancies = listOf(
        MockVacancy(1, 1, "TechSolutions MX", "Desarrollador Web Jr.", "Apoyo en desarrollo de aplicaciones web con tecnolog\u00edas modernas.",
            "Conocimientos b\u00e1sicos en HTML, CSS, JavaScript. (No excluyente)", "Inform\u00e1tica", "Tulancingo, Hgo.", "6 meses", "L-V 8:00-13:00", 3, 5),
        MockVacancy(2, 1, "TechSolutions MX", "Soporte T\u00e9cnico", "Mantenimiento y soporte a equipos de c\u00f3mputo.",
            "Inter\u00e9s en soporte t\u00e9cnico y redes.", "Inform\u00e1tica", "Tulancingo, Hgo.", "4 meses", "L-V 14:00-18:00", 2, 2),
        MockVacancy(3, 2, "Hospital General", "Auxiliar Administrativo", "Apoyo en el \u00e1rea de administraci\u00f3n del hospital.",
            "Conocimientos b\u00e1sicos de office.", "Administraci\u00f3n", "Tulancingo, Hgo.", "6 meses", "L-V 7:00-13:00", 4, 8),
        MockVacancy(4, 2, "Hospital General", "Asistente de Enfermer\u00eda", "Apoyo en \u00e1reas de enfermer\u00eda y consulta externa.",
            "Estudios en enfermer\u00eda o af\u00edn.", "Salud", "Tulancingo, Hgo.", "6 meses", "L-V 8:00-14:00", 5, 3),
        MockVacancy(5, 3, "Despacho Contable RG", "Auxiliar Contable", "Captura de facturas, organizaci\u00f3n de documentaci\u00f3n contable.",
            "Conocimientos b\u00e1sicos de contabilidad.", "Contabilidad", "Tulancingo, Hgo.", "6 meses", "L-V 9:00-14:00", 2, 1),
        MockVacancy(6, 4, "Constructora del Noreste", "Auxiliar de Obra", "Apoyo en supervisi\u00f3n de obra y elaboraci\u00f3n de planos.",
            "Inter\u00e9s en construcci\u00f3n y dibujo t\u00e9cnico.", "Construcci\u00f3n", "Tulancingo, Hgo.", "6 meses", "L-V 7:00-15:00", 3, 0),
        MockVacancy(7, 5, "Laboratorios Farma", "Asistente de Laboratorio", "Apoyo en an\u00e1lisis y control de calidad.",
            "Estudios en qu\u00edmica o af\u00edn.", "Qu\u00edmica", "Tulancingo, Hgo.", "4 meses", "L-V 8:00-13:00", 2, 4),
        MockVacancy(8, 6, "Bufete Jur\u00eddico AS", "Auxiliar Jur\u00eddico", "Apoyo en elaboraci\u00f3n de documentos legales y archivo.",
            "Inter\u00e9s en derecho y administraci\u00f3n.", "Derecho", "Tulancingo, Hgo.", "6 meses", "L-V 9:00-15:00", 2, 0)
    )

    val applications = listOf(
        MockApplication(1, 1, "Desarrollador Web Jr.", "TechSolutions MX", "Mario Su\u00e1rez", ApplicationStatus.ACCEPTED, "15/06/2026"),
        MockApplication(2, 3, "Auxiliar Administrativo", "Hospital General", "Mario Su\u00e1rez", ApplicationStatus.PENDING, "18/06/2026"),
        MockApplication(3, 5, "Auxiliar Contable", "Despacho Contable RG", "Mario Su\u00e1rez", ApplicationStatus.REJECTED, "10/06/2026")
    )

    val attendance = listOf(
        MockAttendance("24/06/2026", AttendanceStatus.PRESENT),
        MockAttendance("25/06/2026", AttendanceStatus.PRESENT),
        MockAttendance("26/06/2026", AttendanceStatus.ABSENT, "Problema de transporte"),
        MockAttendance("27/06/2026", AttendanceStatus.JUSTIFIED, "Cita m\u00e9dica"),
        MockAttendance("28/06/2026", AttendanceStatus.PRESENT)
    )

    val documents = listOf(
        MockDocument(1, "Formato de Servicio Social", "PDF", "Vinculaci\u00f3n", "01/06/2026"),
        MockDocument(2, "Carta de Presentaci\u00f3n", "PDF", "Vinculaci\u00f3n", "01/06/2026"),
        MockDocument(3, "Formato de Evaluaci\u00f3n", "PDF", "Vinculaci\u00f3n", "15/06/2026"),
        MockDocument(4, "Reporte Parcial - Mario Su\u00e1rez", "PDF", "Mario Su\u00e1rez", "20/06/2026"),
        MockDocument(5, "Reporte Final - Mario Su\u00e1rez", "PDF", "Mario Su\u00e1rez", "28/06/2026")
    )

    val deliveries = listOf(
        MockDocument(6, "Reporte Parcial", "PDF", "Juan L\u00f3pez", "22/06/2026"),
        MockDocument(7, "Reporte Final", "PDF", "Mar\u00eda Garc\u00eda", "27/06/2026"),
        MockDocument(8, "Carta T\u00e9rmino", "PDF", "Ana Mart\u00ednez", "25/06/2026")
    )

    /**
     * Historial de notificaciones de ejemplo para todos los roles.
     * Cada notificaci�n representa un evento que el usuario puede
     * consultar en el apartado de Notificaciones.
     */
    val notifications = listOf(
        AppNotification(1, "Nueva vacante: Desarrollador Web Jr.",
            "TechSolutions MX ha publicado una nueva vacante de Desarrollador Web Jr. en Tulancingo.",
            NotificationType.VACANCY_NEW, "2026-06-28T10:00:00"),
        AppNotification(2, "Solicitud aceptada",
            "Tu postulaci\u00f3n para Desarrollador Web Jr. en TechSolutions MX ha sido aceptada.",
            NotificationType.APPLICATION_UPDATE, "2026-06-25T14:30:00"),
        AppNotification(3, "Nuevo documento disponible",
            "La coordinaci\u00f3n ha publicado un nuevo Formato de Evaluaci\u00f3n.",
            NotificationType.DOCUMENT, "2026-06-22T09:00:00"),
        AppNotification(4, "Recordatorio: entrega de reporte",
            "Recuerda entregar tu reporte parcial antes del 30 de junio.",
            NotificationType.REMINDER, "2026-06-20T08:00:00", false, 4),
        AppNotification(5, "Mensaje de Vinculaci\u00f3n",
            "La coordinaci\u00f3n te ha enviado un mensaje sobre tu documentaci\u00f3n.",
            NotificationType.MESSAGE, "2026-06-18T11:00:00"),
        AppNotification(6, "Vacante cerrada",
            "La vacante de Soporte T\u00e9cnico en TechSolutions MX ha alcanzado su cupo m\u00e1ximo.",
            NotificationType.SYSTEM, "2026-06-15T16:00:00", true, 2),
        AppNotification(7, "Nueva vacante: Auxiliar Contable",
            "Despacho Contable RG busca Auxiliar Contable para el \u00e1rea de contabilidad.",
            NotificationType.VACANCY_NEW, "2026-06-14T10:00:00", true),
        AppNotification(8, "Solicitud rechazada",
            "Tu postulaci\u00f3n para Auxiliar Contable en Despacho Contable RG no fue seleccionada.",
            NotificationType.APPLICATION_UPDATE, "2026-06-10T10:00:00", true)
    )
}
