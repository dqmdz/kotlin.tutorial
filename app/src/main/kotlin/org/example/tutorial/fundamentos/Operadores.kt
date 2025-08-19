package org.example.tutorial.fundamentos

/**
 * ==================================
 * |      02. OPERADORES            |
 * ==================================
 *
 * Kotlin soporta los operadores aritméticos, de comparación, lógicos, etc.
 */
fun main() {
    /**
     * -------------------------
     * | Operadores Aritméticos |
     * -------------------------
     */
    println("--- Operadores Aritméticos ---")
    val a = 10
    val b = 5
    println("Suma: a + b = ${a + b}")
    println("Resta: a - b = ${a - b}")
    println("Multiplicación: a * b = ${a * b}")
    println("División: a / b = ${a / b}")
    println("Módulo: a % b = ${a % b}")

    /**
     * ---------------------------
     * | Operadores de Comparación |
     * ---------------------------
     * Devuelven un valor Booleano (true o false)
     */
    println("\n--- Operadores de Comparación ---")
    val x = 10
    val y = 10
    val z = 20
    println("x == y: ${x == y}") // Igual a
    println("x != z: ${x != z}") // No igual a
    println("z > x: ${z > x}")   // Mayor que
    println("x < z: ${x < z}")   // Menor que
    println("y >= x: ${y >= x}") // Mayor o igual que
    println("y <= z: ${y <= z}") // Menor o igual que

    /**
     * ---------------------
     * | Operadores Lógicos |
     * ---------------------
     */
    println("\n--- Operadores Lógicos ---")
    val esVerdadero = true
    val esFalso = false
    println("esVerdadero && esFalso: ${esVerdadero && esFalso}") // AND Lógico
    println("esVerdadero || esFalso: ${esVerdadero || esFalso}") // OR Lógico
    println("!esVerdadero: ${!esVerdadero}")                     // NOT Lógico

    /**
     * ---------------------------
     * | Operadores de Asignación |
     * ---------------------------
     */
    println("\n--- Operadores de Asignación ---")
    var numero = 100
    println("Número inicial: $numero")
    numero += 10 // numero = numero + 10
    println("Después de += 10: $numero")
    numero -= 5  // numero = numero - 5
    println("Después de -= 5: $numero")
    numero *= 2  // numero = numero * 2
    println("Después de *= 2: $numero")
    numero /= 4  // numero = numero / 4
    println("Después de /= 4: $numero")

    /**
     * ------------------------------------
     * | Operadores de Incremento y Decremento |
     * ------------------------------------
     */
    println("\n--- Operadores de Incremento y Decremento ---")
    var contador = 0
    println("Contador inicial: $contador")
    contador++ // Incrementa en 1
    println("Después de contador++: $contador")
    contador-- // Decrementa en 1
    println("Después de contador--: $contador")

    // Diferencia entre pre-incremento y post-incremento
    var i = 5
    println("El valor de i es $i")
    println("Post-incremento (i++): ${i++}") // Usa el valor y LUEGO lo incrementa
    println("Valor de i después: $i")

    var j = 5
    println("El valor de j es $j")
    println("Pre-incremento (++j): ${++j}") // Incrementa el valor y LUEGO lo usa
    println("Valor de j después: $j")
}
