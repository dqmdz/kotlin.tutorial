package org.example.tutorial.solid.dip.good

/**
 * =======================================================
 * | DIP - Principio de Inversión de Dependencia (Buen Ejemplo) |
 * =======================================================
 *
 * SOLUCIÓN: Invertimos la dependencia. Hacemos que tanto el módulo de alto nivel como
 * el de bajo nivel dependan de una abstracción.
 *
 * 1.  **Abstracción:** Creamos una interfaz 'ServicioDeMensajeria' que define un contrato
 *     común para cualquier tipo de notificador: un método 'enviarMensaje()'.
 *
 * 2.  **Módulos de Bajo Nivel (Detalles):** Las clases 'EmailSender' y 'SMSSender' ahora
 *     implementan la interfaz 'ServicioDeMensajeria'. Dependen de la abstracción.
 *
 * 3.  **Módulo de Alto Nivel:** La clase 'Notificador' ya no crea sus propias dependencias. 
 *     Ahora depende de la interfaz 'ServicioDeMensajeria'. Recibe un objeto que cumple
 *     con ese contrato a través de su constructor (esto se llama **Inyección de Dependencias**).
 *
 * Con este diseño:
 * - El 'Notificador' (alto nivel) no sabe nada sobre 'EmailSender' o 'SMSSender' (bajo nivel).
 *   Solo conoce la abstracción 'ServicioDeMensajeria'.
 * - Podemos añadir nuevos métodos de notificación (Push, Slack, etc.) creando nuevas clases
 *   que implementen la interfaz, sin tener que modificar NUNCA la clase 'Notificador'.
 * - El control sobre qué implementación usar se "invierte": ya no lo tiene el 'Notificador', 
 *   sino el código que crea al 'Notificador' (el 'main' en este caso).
 */

// --- 1. Abstracción ---
interface ServicioDeMensajeria {
    fun enviarMensaje(destinatario: String, mensaje: String)
}

// --- 2. Módulos de Bajo Nivel (dependen de la abstracción) ---
class EmailSender : ServicioDeMensajeria {
    override fun enviarMensaje(destinatario: String, mensaje: String) {
        println("Enviando email a '$destinatario': '$mensaje'")
    }
}

class SMSSender : ServicioDeMensajeria {
    override fun enviarMensaje(destinatario: String, mensaje: String) {
        println("Enviando SMS al número '$destinatario': '$mensaje'")
    }
}

// --- 3. Módulo de Alto Nivel (depende de la abstracción) ---
class Notificador(private val servicio: ServicioDeMensajeria) {
    // La dependencia se "inyecta" a través del constructor.

    fun notificarUsuario(destinatario: String, mensaje: String) {
        // Llama al método de la abstracción, sin saber la implementación concreta.
        servicio.enviarMensaje(destinatario, mensaje)
    }
}

fun main() {
    println("--- Sistema de Notificaciones (Buen Ejemplo) ---")

    // --- Escenario 1: Notificar por Email ---
    val servicioEmail: ServicioDeMensajeria = EmailSender()
    // Inyectamos la dependencia de Email al notificador.
    val notificadorEmail = Notificador(servicioEmail)
    notificadorEmail.notificarUsuario("usuario@example.com", "Tu pedido ha sido enviado.")

    println()

    // --- Escenario 2: Notificar por SMS ---
    val servicioSMS: ServicioDeMensajeria = SMSSender()
    // Inyectamos la dependencia de SMS al notificador.
    val notificadorSMS = Notificador(servicioSMS)
    notificadorSMS.notificarUsuario("+123456789", "Tu paquete llegará mañana.")

    println("\nAhora podemos cambiar o añadir métodos de notificación sin modificar la clase 'Notificador'.")
}
