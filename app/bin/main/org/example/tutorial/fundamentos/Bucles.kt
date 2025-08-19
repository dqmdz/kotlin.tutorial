package org.example.tutorial.fundamentos

/**
 * ==================================
 * |      04. BUCLES (FOR/WHILE)    |
 * ==================================
 *
 * Kotlin proporciona bucles 'for' y 'while' para ejecutar un bloque de código repetidamente.
 */
fun main() {
    /**
     * -----------------
     * |   Bucle 'for'   |
     * -----------------
     *
     * El bucle 'for' en Kotlin es muy versátil y se usa comúnmente para iterar sobre rangos,
     * colecciones, arrays, etc.
     */
    println("--- Bucle 'for' con Rangos ---")

    // Iterar sobre un rango inclusivo (del 1 al 5)
    print("Rango 1..5: ")
    for (i in 1..5) {
        print("$i ")
    }
    println()

    // Iterar con un paso ('step')
    print("Rango 1..10 con paso 2: ")
    for (i in 1..10 step 2) {
        print("$i ")
    }
    println()

    // Iterar en orden descendente ('downTo')
    print("Rango descendente 5 downTo 1: ")
    for (i in 5 downTo 1) {
        print("$i ")
    }
    println()

    // Iterar sobre un rango exclusivo al final ('until')
    print("Rango 1 until 5 (excluye el 5): ")
    for (i in 1 until 5) {
        print("$i ")
    }
    println()


    println("\n--- Bucle 'for' con Colecciones ---")
    val frutas = listOf("Manzana", "Banana", "Cereza")
    for (fruta in frutas) {
        println("Fruta: $fruta")
    }

    // Iterar con índice y valor
    println("\nIterando con índice:")
    for ((indice, fruta) in frutas.withIndex()) {
        println("Fruta en el índice $indice: $fruta")
    }


    /**
     * -------------------
     * |  Bucle 'while'  |
     * -------------------
     *
     * El bucle 'while' ejecuta un bloque de código mientras una condición sea verdadera.
     */
    println("\n--- Bucle 'while' ---")
    var contador = 5
    print("Cuenta regresiva (while): ")
    while (contador > 0) {
        print("$contador ")
        contador--
    }
    println("\n¡Despegue!")


    /**
     * ---------------------
     * | Bucle 'do-while'  |
     * ---------------------
     *
     * El bucle 'do-while' es similar al 'while', pero garantiza que el bloque de código
     * se ejecute al menos una vez, ya que la condición se evalúa al final.
     */
    println("\n--- Bucle 'do-while' ---")
    var numero = 0
    do {
        println("El valor de 'numero' es $numero. El bucle se ejecuta al menos una vez.")
        numero--
    } while (numero > 0)


    /**
     * -------------------------
     * | 'break' y 'continue'  |
     * -------------------------
     *
     * - 'break': Termina el bucle más cercano.
     * - 'continue': Salta a la siguiente iteración del bucle más cercano.
     */
    println("\n--- 'break' y 'continue' ---")
    print("Uso de 'continue' (salta el 5): ")
    for (i in 1..10) {
        if (i == 5) {
            continue // Salta esta iteración
        }
        print("$i ")
    }
    println()

    print("Uso de 'break' (termina en el 7): ")
    for (i in 1..10) {
        if (i == 7) {
            break // Termina el bucle
        }
        print("$i ")
    }
    println()
}
