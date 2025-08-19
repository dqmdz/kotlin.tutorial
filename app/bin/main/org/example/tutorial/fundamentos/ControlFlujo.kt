package org.example.tutorial.fundamentos

/**
 * ==================================
 * |   03. CONTROL DE FLUJO (IF/WHEN) | 
 * ==================================
 *
 * Kotlin usa 'if', 'if-else' y 'when' para controlar el flujo de ejecución
 * basado en condiciones.
 */
fun main() {
    /**
     * -----------------
     * |      'if'     |
     * -----------------
     *
     * La estructura 'if' ejecuta un bloque de código si una condición es verdadera.
     */
    println("--- Sentencia if ---")
    val temperatura = 25
    if (temperatura > 20) {
        println("Es un día cálido.")
    }

    /**
     * -----------------
     * |   'if-else'   |
     * -----------------
     *
     * 'if-else' permite ejecutar un bloque de código si la condición es verdadera,
     * y otro bloque si es falsa.
     */
    println("\n--- Sentencia if-else ---")
    val edad = 17
    if (edad >= 18) {
        println("Es mayor de edad.")
    } else {
        println("Es menor de edad.")
    }

    /**
     * -----------------
     * | 'if' como Expresión | 
     * -----------------
     *
     * En Kotlin, 'if' es una expresión, lo que significa que puede devolver un valor.
     * Esto permite un código más conciso y elimina la necesidad de operadores ternarios.
     */
    println("\n--- 'if' como Expresión ---")
    val edadParaVotar = 20
    val mensaje = if (edadParaVotar >= 18) {
        "Puede votar"
    } else {
        "No puede votar"
    }
    println("Estado: $mensaje")

    // Ejemplo en una sola línea
    val x = 10
    val y = 20
    val maximo = if (x > y) x else y
    println("El valor máximo entre $x y $y es $maximo")

    /**
     * -----------------
     * |     'when'    |
     * -----------------
     *
     * 'when' es el reemplazo de Kotlin para la estructura 'switch' de otros lenguajes.
     * Es mucho más potente y flexible.
     */
    println("\n--- Sentencia 'when' ---")
    val diaDeLaSemana = 3
    val nombreDelDia = when (diaDeLaSemana) {
        1 -> "Lunes"
        2 -> "Martes"
        3 -> "Miércoles"
        4 -> "Jueves"
        5 -> "Viernes"
        6 -> "Sábado"
        7 -> "Domingo"
        else -> "Día inválido"
    }
    println("El día $diaDeLaSemana es $nombreDelDia.")

    /**
     * -----------------
     * | 'when' avanzado | 
     * -----------------
     *
     * 'when' puede usarse con comas para agrupar condiciones, con rangos ('in'),
     * y para comprobar tipos ('is').
     */
    println("\n--- 'when' Avanzado ---")
    val valor: Any = 15

    when (valor) {
        1, 2, 3 -> println("El valor es 1, 2 o 3.")
        in 10..20 -> println("El valor está en el rango de 10 a 20.")
        is String -> println("El valor es una cadena de texto de longitud ${valor.length}")
        !is Int -> println("El valor no es un entero.")
        else -> println("Es otro tipo de valor.")
    }

    // 'when' sin argumento, actúa como una cadena de 'if-else if' más limpia
    val numero = -5
    when {
        numero > 0 -> println("El número es positivo.")
        numero < 0 -> println("El número es negativo.")
        else -> println("El número es cero.")
    }
}
