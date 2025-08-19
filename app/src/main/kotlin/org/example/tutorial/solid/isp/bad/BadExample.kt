package org.example.tutorial.solid.isp.bad

/**
 * ============================================================
 * | ISP - Principio de Segregación de Interfaces (Mal Ejemplo) |
 * ============================================================
 *
 * VIOLACIÓN: La interfaz 'Trabajador' es demasiado "gorda" o "inflada".
 *
 * El principio de segregación de interfaces establece que los clientes (clases que
 * implementan una interfaz) no deberían ser forzados a depender de métodos que no usan.
 *
 * En este caso, tenemos una única interfaz 'Trabajador' con métodos para 'trabajar()' y
 * 'tomarDescanso()'.
 *
 * - Para la clase 'Humano', esto tiene sentido. Un humano trabaja y descansa.
 * - Para la clase 'Robot', la cosa cambia. Un robot trabaja, pero el concepto de
 *   'tomarDescanso()' no se aplica a él.
 *
 * La clase 'Robot' se ve forzada a implementar el método 'tomarDescanso()' aunque no lo
 * necesite. Esto lleva a implementaciones vacías o que lanzan excepciones, lo cual es
 * un "code smell" (un indicio de problemas en el diseño).
 *
 * Esto viola el ISP porque 'Robot' depende de un método ('tomarDescanso') que no utiliza.
 */

// --- Interfaz "Gorda" ---
interface Trabajador {
    fun trabajar()
    fun tomarDescanso()
}

// --- Clases que implementan la interfaz ---

class Humano : Trabajador {
    override fun trabajar() {
        println("El humano está trabajando duro.")
    }

    override fun tomarDescanso() {
        println("El humano está tomando un descanso para tomar café.")
    }
}

class Robot : Trabajador {
    override fun trabajar() {
        println("El robot está ensamblando piezas en la línea de producción.")
    }

    // ¡VIOLACIÓN! El robot es forzado a implementar este método.
    // No tiene sentido para un robot "tomar un descanso".
    override fun tomarDescanso() {
        // ¿Qué hacemos aquí? ¿Dejarlo vacío? ¿Lanzar una excepción?
        // Ambas son malas soluciones.
        println("El robot no necesita descansos.")
    }
}

fun main() {
    val humano = Humano()
    val robot = Robot()

    println("--- Trabajador Humano ---")
    humano.trabajar()
    humano.tomarDescanso()

    println("\n--- Trabajador Robot ---")
    robot.trabajar()
    robot.tomarDescanso() // Esta llamada al método es extraña y no tiene un propósito claro.
}
