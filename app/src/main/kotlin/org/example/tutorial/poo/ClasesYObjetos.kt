package org.example.tutorial.poo

/**
 * ==================================
 * |    01. CLASES Y OBJETOS        |
 * ==================================
 *
 * Kotlin es un lenguaje orientado a objetos. La 'clase' es el plano para crear 'objetos'.
 * Un objeto es una instancia de una clase.
 */

// --- 1. Declaración de una Clase Simple ---
// Esta es la forma más básica de declarar una clase.
class Coche

// --- 2. Clase con Propiedades ---
// Las propiedades son variables que pertenecen a la clase. Se declaran en el cuerpo de la clase.
class Persona {
    var nombre: String = "Anónimo"
    var edad: Int = 0
}

// --- 3. Clase con Constructor Primario ---
// El constructor primario se declara en la cabecera de la clase.
// Es la forma más concisa y común de declarar una clase con propiedades.
// Las propiedades se pueden declarar directamente en el constructor.
class AnimalClase(val nombre: String, var edad: Int) { 
    // Las propiedades 'nombre' (val) y 'edad' (var) ya están declaradas.
}

// --- 4. Clase con Bloque 'init' y Métodos ---
// El bloque 'init' se ejecuta cuando se crea una instancia de la clase (un objeto).
// Los 'métodos' son funciones que pertenecen a la clase y definen su comportamiento.
class Rectangulo(val ancho: Double, val alto: Double) {
    var area: Double

    // El bloque init se usa para inicializar propiedades o ejecutar código en la creación.
    init {
        // 'area' se calcula una vez cuando se crea el objeto.
        area = ancho * alto
        println("Se ha creado un rectángulo de $ancho x $alto con un área de $area")
    }

    // Un método de la clase
    fun describir() {
        println("Este es un rectángulo.")
    }

    // Un método que realiza un cálculo
    fun calcularPerimetro(): Double {
        return 2 * (ancho + alto)
    }
}


fun main() {
    println("--- 1. Creando un objeto (instancia) de una clase simple ---")
    val miCoche = Coche()
    println("Objeto 'miCoche' creado de la clase Coche: $miCoche")


    println("\n--- 2. Creando y usando un objeto con propiedades ---")
    val persona1 = Persona()
    println("Persona 1 (antes): Nombre=${persona1.nombre}, Edad=${persona1.edad}")
    // Accediendo y modificando las propiedades
    persona1.nombre = "Grace"
    persona1.edad = 25
    println("Persona 1 (después): Nombre=${persona1.nombre}, Edad=${persona1.edad}")


    println("\n--- 3. Creando un objeto con constructor primario ---")
    val animal1 = AnimalClase("León", 5)
    // La propiedad 'nombre' es 'val', por lo que no se puede reasignar.
    // animal1.nombre = "Tigre" // Error de compilación
    animal1.edad = 6 // La propiedad 'edad' es 'var', se puede modificar.
    println("Animal: ${animal1.nombre}, Edad: ${animal1.edad}")


    println("\n--- 4. Creando un objeto con bloque 'init' y métodos ---")
    val rectangulo1 = Rectangulo(10.0, 5.0)
    // Accediendo a una propiedad calculada en 'init'
    println("El área del rectángulo es: ${rectangulo1.area}")
    // Llamando a los métodos del objeto
    rectangulo1.describir()
    val perimetro = rectangulo1.calcularPerimetro()
    println("El perímetro del rectángulo es: $perimetro")
}
