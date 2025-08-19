package org.example.tutorial.solid.lsp.bad

/**
 * =======================================================
 * | LSP - Principio de Sustitución de Liskov (Mal Ejemplo) |
 * =======================================================
 *
 * VIOLACIÓN: La subclase 'Pinguino' no es un sustituto adecuado de su superclase 'Ave'.
 *
 * El principio de Liskov establece que los objetos de una superclase deberían ser
 * reemplazables por objetos de sus subclases sin alterar el correcto funcionamiento
 * del programa.
 *
 * En este caso, la superclase 'Ave' tiene un método 'volar()'. Sin embargo, un 'Pinguino'
 * es un ave que no vuela. Para "solucionar" esto en la subclase, tenemos dos malas opciones:
 *
 * 1.  Dejar el método 'volar()' vacío.
 * 2.  Lanzar una excepción, como 'UnsupportedOperationException'.
 *
 * Ambas opciones violan el LSP. Si una función espera recibir un 'Ave' y le pasamos un
 * 'Pinguino', el programa puede fallar o comportarse de forma inesperada cuando intente
 * llamar a 'volar()'. La subclase 'Pinguino' cambia el comportamiento esperado de la
 * superclase 'Ave', rompiendo el "contrato".
 */

// --- Superclase ---
open class Ave {
    open fun volar() {
        println("Esta ave está volando.")
    }

    open fun comer() {
        println("Esta ave está comiendo.")
    }
}

// --- Subclases ---
class Aguila : Ave() {
    // El Águila es un sustituto perfecto de Ave.
}

class Pinguino : Ave() {
    // ¡VIOLACIÓN! Un pingüino no puede volar.
    // Lanzar una excepción aquí rompe el contrato de la superclase.
    override fun volar() {
        throw UnsupportedOperationException("Un pingüino no puede volar.")
    }

    fun nadar() {
        println("El pingüino está nadando.")
    }
}

// --- Función que usa la superclase ---
// Esta función espera que cualquier 'Ave' que reciba pueda volar.
fun hacerVolar(ave: Ave) {
    try {
        println("\nIntentando hacer volar a un ${ave.javaClass.simpleName}...")
        ave.volar()
    } catch (e: UnsupportedOperationException) {
        println("¡ERROR! ${e.message}")
    }
}

fun main() {
    val aguila = Aguila()
    val pinguino = Pinguino()

    println("--- Demostración de Violación de LSP ---")

    // Con el Águila, todo funciona como se espera.
    hacerVolar(aguila)

    // Con el Pingüino, el programa falla.
    // La subclase 'Pinguino' no puede sustituir a 'Ave' sin causar problemas.
    hacerVolar(pinguino)
}
