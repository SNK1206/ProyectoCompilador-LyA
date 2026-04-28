public enum TipoToken {
    // Palabras Reservadas (Estructura y Declaración)
    PR_INICIO, PR_FIN, PR_ESTACIONAMIENTO, PR_ESPACIO,
    PR_CLIENTE, PR_AUTO, PR_SENSOR, PR_ZONA,

    // Palabras Reservadas (Acciones)
    PR_RESERVAR, PR_RESERVA_VIP, PR_PARA, PR_ENTRADA, PR_SALIDA,

    // Palabras Reservadas (Finanzas y Estados)
    PR_PAGO_ANUAL, PR_PAGO_MENSUAL, PR_MONTO, PR_MULTA,
    PR_OCUPADO, PR_LIBRE,

    // Palabras Reservadas (Auditoría)
    PR_REPORTE_AUTOMATICO, PR_HISTORIAL,

    // Identificadores y Valores definidos por el usuario
    IDENTIFICADOR, // Ej: A12, VIP01
    NUMERO,        // Ej: 12000, 500
    CADENA,        // Ej: "Luis", "ABC-123"

    // Símbolos de puntuación
    PUNTO_COMA,    // ;

    // Fin de archivo (End Of File)
    EOF
}
