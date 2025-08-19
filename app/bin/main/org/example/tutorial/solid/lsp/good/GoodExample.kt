package org.example.tutorial.solid.lsp.good

/**
 * =======================================================
 * | LSP - Principio de Sustitución de Liskov (Buen Ejemplo) |
 * =======================================================
 *
 * SOLUCIÓN: Reestructuramos la jerarquía de clases para que sea más lógica y cumpla con el LSP.
 *
 * En lugar de una superclase 'Ave' con un método 'volar()', creamos una jerarquía más granular.
 *
 * 1.  **Clase Base 'Ave':** Contiene las propiedades y comportamientos comunes a TODAS las aves,
 *     como 'comer()'. No incluye 'volar()'.
 *
 * 2.  **Interfaz 'Volador':** Creamos una interfaz separada para el comportamiento de 'volar'.
 *     Solo las aves que realmente pueden volar implementarán esta interfaz.
 *
 * Con este diseño:
 * - La clase 'Pinguino' hereda de 'Ave' y no tiene ninguna relación con 'Volador', lo cual es correcto.
 * - La clase 'Aguila' hereda de 'Ave' e implementa 'Volador', lo cual también es correcto.
 *
 * Ahora, una función puede esperar un 'Ave' si solo necesita que coma, o puede esperar un
 * 'Volador' si específicamente necesita que vuele. No hay sorpresas ni comportamiento inesperado.
 * Cualquier 'Volador' es realmente un 'Volador', y cualquier 'Ave' es realmente un 'Ave'.
 * Las subclases son sustitutos perfectos y lógicos de sus superclases/interfaces.
 */

// --- 1. Clase Base ---
// Contiene solo lo común a todas las aves.
open class Ave {
    fun comer() {
        println("Esta ave está comiendo.")
    }
}

// --- 2. Interfaz para el comportamiento específico ---
interface Volador {
    fun volar()
}

// --- Subclases ---

// El Águila es un Ave y también un Volador.
class Aguila : Ave(), Volador {
    override fun volar() {
        println("El águila surca los cielos.")
    }
}

// El Pingüino es un Ave, pero no un Volador.
class Pinguino : Ave() {
    fun nadar() {
        println("El pingüino nada ágilmente.")
    }
}

// --- Funciones que usan las abstracciones ---

// Esta función ahora espera específicamente un 'Volador'.
// Sabe con certeza que cualquier objeto que reciba tendrá el método 'volar()'.
fun hacerVolar(volador: Volador) {
    println("\nHaciendo volar a un ${volador.javaClass.simpleName}...")
    volador.volar()
}

// Esta función solo necesita un 'Ave' para alimentarla.
fun alimentarAve(ave: Ave) {
    print("Alimentando a un ${ave.javaClass.simpleName}: ")
    ave.comer()
}


fun main() {
    val aguila = Aguila()
    val pinguino = Pinguino()

    println("--- Demostración de Cumplimiento de LSP ---")

    // El águila puede ser tratada como un Volador y como un Ave.
    hacerVolar(aguila)
    alimentarAve(aguila)

    println("-------------------------------------------")

    // El pingüino solo puede ser tratado como un Ave.
    // La siguiente línea daría un error de compilación, lo cual es bueno.
    // Previene el error en tiempo de ejecución.
    // hacerVolar(pinguino) // Error: Type mismatch. Required: Volador, Found: Pinguino
    println("\nEl código 'hacerVolar(pinguino)' no compila, ¡lo cual es correcto!")
    alimentarAve(pinguino)
}
