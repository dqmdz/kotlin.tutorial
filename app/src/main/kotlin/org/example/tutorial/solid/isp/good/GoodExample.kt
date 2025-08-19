package org.example.tutorial.solid.isp.good

/**
 * ============================================================
 * | ISP - Principio de Segregación de Interfaces (Buen Ejemplo) |
 * ============================================================
 *
 * SOLUCIÓN: Segregamos (dividimos) la interfaz "gorda" en interfaces más pequeñas y cohesivas.
 *
 * En lugar de una única interfaz 'Trabajador', creamos dos interfaces más específicas:
 *
 * 1.  **Interfaz 'Laborable':** Define únicamente el contrato para 'trabajar()'.
 *     Cualquier entidad que pueda realizar trabajo la implementará.
 *
 * 2.  **Interfaz 'Descansable':** Define únicamente el contrato para 'tomarDescanso()'.
 *     Solo las entidades que necesiten descansos la implementarán.
 *
 * Con este diseño:
 * - La clase 'Humano' puede implementar ambas interfaces ('Laborable' y 'Descansable'),
 *   ya que ambos comportamientos se aplican a él.
 * - La clase 'Robot' solo necesita implementar 'Laborable', ya que no necesita descansos.
 *   Ya no se ve forzada a depender de un método que no usa.
 *
 * El código es más limpio, más lógico y cumple con el ISP. Cada clase implementa solo
 * las interfaces que realmente necesita.
 */

// --- 1. Interfaces Segregadas ---
interface Laborable {
    fun trabajar()
}

interface Descansable {
    fun tomarDescanso()
}

// --- Clases que implementan las interfaces específicas ---

// Un humano puede trabajar y descansar.
class Humano : Laborable, Descansable {
    override fun trabajar() {
        println("El humano está trabajando duro.")
    }

    override fun tomarDescanso() {
        println("El humano está tomando un descanso para tomar café.")
    }
}

// Un robot solo puede trabajar.
class Robot : Laborable {
    override fun trabajar() {
        println("El robot está ensamblando piezas en la línea de producción.")
    }
}

// --- Funciones que operan sobre las abstracciones ---

// Esta función solo se preocupa por el trabajo.
fun realizarJornadaLaboral(trabajadores: List<Laborable>) {
    for (trabajador in trabajadores) {
        trabajador.trabajar()
    }
}

fun main() {
    val humano = Humano()
    val robot = Robot()

    println("--- Realizando la jornada laboral ---")
    // La función 'realizarJornadaLaboral' puede aceptar tanto a humanos como a robots,
    // porque ambos son 'Laborable'.
    val listaDeTrabajadores: List<Laborable> = listOf(humano, robot)
    realizarJornadaLaboral(listaDeTrabajadores)

    println("\n--- Tomando un descanso ---")
    // Solo el humano puede tomar un descanso.
    // La siguiente línea no compilaría, lo cual es correcto.
    // robot.tomarDescanso()
    humano.tomarDescanso()
}
