package org.example.tutorial.poo

/**
 * =================================================================
 * | 03. POLIMORFISMO, CLASES ABSTRACTAS E INTERFACES |
 * =================================================================
 *
 * Polimorfismo: Permite que objetos de diferentes clases respondan al mismo mensaje (llamada de método).
 * Clase Abstracta: Una clase que no puede ser instanciada. Sirve como un plano base para otras clases.
 *                  Puede contener métodos abstractos (sin implementación) y métodos normales.
 * Interfaz: Un contrato que define un conjunto de métodos y propiedades que una clase debe implementar.
 *           No puede tener estado (propiedades con 'backing fields').
 */

// --- 1. Interfaz ---
// Define un "contrato". Cualquier clase que implemente 'Volador' DEBE implementar el método 'volar()'.
interface Volador {
    val velocidadVuelo: Int // Propiedad abstracta que debe ser implementada

    fun volar() // Método abstracto (sin cuerpo)

    // Una interfaz puede tener métodos con implementación por defecto.
    fun aterrizar() {
        println("Aterrizando suavemente.")
    }
}

// --- 2. Clase Abstracta ---
// Define un concepto base. No se pueden crear objetos de 'Animal'.
// Puede tener propiedades y métodos abstractos y no abstractos.
abstract class Animal(val nombre: String) {
    // Método abstracto: las subclases DEBEN implementarlo.
    abstract fun hacerSonido()

    // Método concreto: las subclases lo heredan tal cual.
    fun comer() {
        println("$nombre está comiendo.")
    }
}

// --- 3. Implementación y Herencia ---

// 'Perro' hereda de 'Animal'. Debe implementar 'hacerSonido'.
class Perro(nombre: String) : Animal(nombre) {
    override fun hacerSonido() {
        println("$nombre dice: Guau!")
    }
}

// 'Pajaro' hereda de 'Animal' e implementa la interfaz 'Volador'.
// Debe implementar los miembros abstractos de AMBOS.
class Pajaro(nombre: String, override val velocidadVuelo: Int) : Animal(nombre), Volador {
    override fun hacerSonido() {
        println("$nombre dice: Pío pío!")
    }

    override fun volar() {
        println("$nombre está volando a $velocidadVuelo km/h.")
    }
}

// 'Avion' no es un animal, pero también puede volar. Implementa la interfaz 'Volador'.
class Avion(val modelo: String, override val velocidadVuelo: Int) : Volador {
    override fun volar() {
        println("El avión modelo $modelo está despegando y volando a $velocidadVuelo km/h.")
    }

    // Puede sobrescribir un método con implementación por defecto si es necesario.
    override fun aterrizar() {
        println("El avión $modelo ha aterrizado en la pista.")
    }
}


fun main() {
    // No se puede crear una instancia de una clase abstracta o una interfaz.
    // val animal = Animal("algo") // Error de compilación
    // val volador = Volador()     // Error de compilación

    val miPerro = Perro("Fido")
    val miPajaro = Pajaro("Piolín", 30)

    println("--- Demostración de Polimorfismo con Herencia ---")
    // 'animales' es una lista de 'Animal', pero puede contener objetos de sus subclases (Perro, Pajaro).
    val animales: List<Animal> = listOf(miPerro, miPajaro)

    // Polimorfismo en acción:
    // Se llama al mismo método 'hacerSonido()', pero se ejecuta la implementación
    // específica de cada objeto (la de Perro o la de Pajaro).
    for (animal in animales) {
        print("${animal.nombre}: ")
        animal.hacerSonido()
        animal.comer() // Este método es heredado de la clase base.
        println()
    }


    println("\n--- Demostración de Polimorfismo con Interfaces ---")
    val miAvion = Avion("Boeing 747", 900)

    // 'cosasQueVuelan' es una lista de 'Volador', y puede contener cualquier objeto
    // que implemente esa interfaz (Pajaro, Avion).
    val cosasQueVuelan: List<Volador> = listOf(miPajaro, miAvion)

    // Polimorfismo en acción:
    // Se llama a los mismos métodos 'volar()' y 'aterrizar()', y cada objeto
    // ejecuta su propia versión.
    for (cosa in cosasQueVuelan) {
        cosa.volar()
        cosa.aterrizar()
        println()
    }
}
