package org.example.tutorial.solid.dip.bad

/**
 * =======================================================
 * | DIP - Principio de Inversión de Dependencia (Mal Ejemplo) |
 * =======================================================
 *
 * VIOLACIÓN: Los módulos de alto nivel dependen directamente de los módulos de bajo nivel.
 *
 * El principio de inversión de dependencia establece dos cosas:
 * A. Los módulos de alto nivel no deberían depender de los módulos de bajo nivel. Ambos deberían depender de abstracciones.
 * B. Las abstracciones no deberían depender de los detalles. Los detalles deberían depender de las abstracciones.
 *
 * En este ejemplo:
 * - **Módulo de Alto Nivel:** La clase 'Notificador'. Su trabajo es notificar a los usuarios.
 * - **Módulo de Bajo Nivel:** La clase 'EmailSender'. Es un detalle de implementación, una forma concreta de enviar notificaciones.
 *
 * El problema es que 'Notificador' está **fuertemente acoplado** a 'EmailSender'.
 * Crea directamente una instancia de 'EmailSender' en su constructor.
 *
 * ¿Qué pasa si mañana queremos notificar por SMS o por notificaciones Push?
 * Tendríamos que **modificar** la clase 'Notificador' para que use 'SMSSender' o 'PushNotifier'.
 * Esto viola el principio Abierto/Cerrado.
 *
 * La clase de alto nivel ('Notificador') depende de un detalle concreto ('EmailSender'),
 * en lugar de depender de una abstracción.
 */

// --- Módulo de Bajo Nivel (Detalle de implementación) ---
class EmailSender {
    fun enviarEmail(usuario: String, mensaje: String) {
        println("Enviando email a '$usuario': '$mensaje'")
    }
}

// --- Módulo de Alto Nivel ---
// Depende directamente de la clase concreta 'EmailSender'.
class Notificador {
    // Fuerte acoplamiento: 'Notificador' crea su propia dependencia.
    private val emailSender = EmailSender()

    fun notificarUsuario(usuario: String, mensaje: String) {
        // Llama directamente al método de la clase de bajo nivel.
        emailSender.enviarEmail(usuario, mensaje)
    }
}

fun main() {
    val notificador = Notificador()

    println("--- Sistema de Notificaciones (Mal Ejemplo) ---")
    notificador.notificarUsuario("usuario@example.com", "Tu pedido ha sido enviado.")

    println("\nEl problema: Si queremos añadir notificaciones por SMS,")
    println("tenemos que cambiar el código de la clase 'Notificador'.")
}
