package org.example.tutorial.fundamentos

/**
 * ==================================
 * |      01. VARIABLES Y TIPOS     |
 * ==================================
 *
 * En Kotlin, las variables se declaran usando 'val' y 'var'.
 */
fun main() {
    /**
     * -----------------
     * | 'val' - Inmutable |
     * -----------------
     *
     * 'val' se usa para declarar una variable de solo lectura (inmutable).
     * Una vez que se le asigna un valor, no se puede cambiar. Es similar a 'final' en Java.
     * Es la forma preferida de declarar variables en Kotlin para fomentar la inmutabilidad.
     */
    val nombre: String = "John Doe"
    // nombre = "Grace Hopper" // Esto daría un error de compilación: "Val cannot be reassigned"

    println("Nombre (val): $nombre")

    /**
     * ----------------
     * | 'var' - Mutable |
     * ----------------
     *
     * 'var' se usa para declarar una variable mutable, lo que significa que su valor puede cambiar.
     */
    var edad: Int = 30
    println("Edad inicial (var): $edad")
    edad = 31
    println("Edad modificada (var): $edad")

    /**
     * -------------------------
     * | Inferencia de Tipos |
     * -------------------------
     *
     * Kotlin puede inferir el tipo de dato de una variable a partir del valor asignado.
     * No siempre es necesario declarar explícitamente el tipo.
     */
    val lenguaje = "Kotlin" // El compilador infiere que 'lenguaje' es de tipo String
    var version = 1.9      // El compilador infiere que 'version' es de tipo Double

    println("Lenguaje: $lenguaje, Versión: $version")

    /**
     * -----------------
     * | Tipos de Datos Primitivos |
     * -----------------
     *
     * En Kotlin, todo es un objeto. No existen los tipos primitivos como en Java (int, double, boolean).
     * Sin embargo, en tiempo de compilación, el compilador de Kotlin los optimiza a tipos primitivos de la JVM
     * para un mejor rendimiento.
     *
     * Principales tipos de datos:
     * - Números:
     *   - Enteros: Byte, Short, Int, Long
     *   - Flotantes: Float, Double
     * - Caracteres: Char
     * - Booleanos: Boolean
     * - Cadenas: String
     */

    // Ejemplos de declaración de tipos
    val numeroInt: Int = 100
    val numeroLong: Long = 1000L // Se usa 'L' para indicar que es un Long
    val numeroFloat: Float = 3.14F // Se usa 'F' para indicar que es un Float
    val numeroDouble: Double = 2.71828
    val esKotlinDivertido: Boolean = true
    val primerCaracter: Char = 'K'

    println("\n--- Tipos de Datos ---")
    println("Int: $numeroInt")
    println("Long: $numeroLong")
    println("Float: $numeroFloat")
    println("Double: $numeroDouble")
    println("Boolean: $esKotlinDivertido")
    println("Char: $primerCaracter")

    /**
     * -----------------
     * | Plantillas de String (String Templates) |
     * -----------------
     *
     * Kotlin permite incrustar variables y expresiones directamente en una cadena de texto
     * usando el símbolo '$'.
     */
    val tecnologia = "programación"
    println("\n--- Plantillas de String ---")
    println("Estoy aprendiendo sobre $tecnologia en $lenguaje.")
    println("La suma de 10 + 5 es: ${10 + 5}") // Se usan llaves {} para expresiones complejas
}
