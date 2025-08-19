package org.example.tutorial.poo

/**
 * ==================================
 * |        02. HERENCIA            |
 * ==================================
 *
 * La herencia permite que una clase (clase hija o subclase) adquiera las propiedades
 * y métodos de otra clase (clase padre o superclase).
 *
 * En Kotlin, todas las clases son 'final' por defecto, lo que significa que no se puede
 * heredar de ellas. Para permitir la herencia, la clase padre debe ser declarada con 'open'.
 *
 * Del mismo modo, los métodos y propiedades son 'final' por defecto. Para poder
 * sobrescribirlos en la clase hija, deben ser declarados como 'open' en la clase padre.
 */

// --- Clase Padre (Superclase) ---
// La declaramos como 'open' para permitir que otras clases hereden de ella.
open class Vehiculo(val marca: String) {
    // Esta propiedad es 'open', por lo que puede ser sobrescrita por las subclases.
    open val velocidadMaxima: Int = 120

    // Este método es 'open', así que puede ser sobrescrito.
    open fun arrancar() {
        println("El vehículo de marca $marca ha arrancado.")
    }

    // Este método no es 'open' (es 'final' por defecto), por lo que no se puede sobrescribir.
    fun detener() {
        println("El vehículo se ha detenido.")
    }
}

// --- Clase Hija (Subclase) ---
// La clase 'CocheElectrico' hereda de 'Vehiculo'.
// Llama al constructor de la clase padre usando ': Vehiculo(marca)'.
class CocheElectrico(marca: String, val autonomia: Int) : Vehiculo(marca) {

    // Sobrescribimos la propiedad 'velocidadMaxima'. Se usa la palabra clave 'override'.
    override val velocidadMaxima: Int = 180

    // Sobrescribimos el método 'arrancar'.
    override fun arrancar() {
        // Podemos llamar a la implementación del método padre usando 'super'.
        super.arrancar()
        println("¡El motor eléctrico del $marca es silencioso!")
    }

    // Método específico de la clase hija.
    fun cargarBateria() {
        println("Cargando la batería. Autonomía: $autonomia km.")
    }
}

class Camion(marca: String, val capacidadCarga: Double) : Vehiculo(marca) {
    override val velocidadMaxima: Int
        get() = 90 // También se puede sobrescribir el getter de una propiedad

    override fun arrancar() {
        println("Arrancando el motor diésel del camión $marca...")
    }
}


fun main() {
    println("--- Objeto de la Clase Padre ---")
    val vehiculoGenerico = Vehiculo("Genérico")
    println("Marca: ${vehiculoGenerico.marca}")
    println("Velocidad Máxima: ${vehiculoGenerico.velocidadMaxima} km/h")
    vehiculoGenerico.arrancar()
    vehiculoGenerico.detener()

    println("\n--- Objeto de la Clase Hija (CocheElectrico) ---")
    val tesla = CocheElectrico("Tesla", 500)
    println("Marca: ${tesla.marca}")
    println("Velocidad Máxima: ${tesla.velocidadMaxima} km/h") // Valor sobrescrito
    println("Autonomía: ${tesla.autonomia} km")
    tesla.arrancar()      // Método sobrescrito
    tesla.detener()       // Método heredado
    tesla.cargarBateria() // Método propio

    println("\n--- Objeto de la Clase Hija (Camion) ---")
    val volvo = Camion("Volvo", 25.5)
    println("Marca: ${volvo.marca}")
    println("Velocidad Máxima: ${volvo.velocidadMaxima} km/h")
    volvo.arrancar()
}
