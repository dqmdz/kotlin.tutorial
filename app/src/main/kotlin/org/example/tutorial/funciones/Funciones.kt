package org.example.tutorial.funciones

/**
 * ==================================
 * |        01. FUNCIONES           |
 * ==================================
 *
 * Las funciones son bloques de código que realizan una tarea específica.
 * Se declaran con la palabra clave 'fun'.
 */

// --- 1. Función Básica ---
// Define una función llamada 'saludar' que no recibe parámetros y no devuelve nada (Unit).
fun saludar() {
    println("¡Hola, Kotlin!")
}

// --- 2. Función con Parámetros ---
// Define una función que acepta un parámetro de tipo String.
fun saludarPersona(nombre: String) {
    println("Hola, $nombre. ¡Bienvenido!")
}

// --- 3. Función que Devuelve un Valor ---
// Define una función que acepta dos enteros y devuelve su suma (otro Entero).
// El tipo de retorno se especifica después de los paréntesis con ': Tipo'.
fun sumar(a: Int, b: Int): Int {
    return a + b
}

// --- 4. Función como Expresión (Sintaxis de una sola línea) ---
// Si una función tiene una sola expresión como cuerpo, se puede simplificar.
// El tipo de retorno se infiere y la palabra 'return' se omite.
fun multiplicar(a: Int, b: Int) = a * b

// --- 5. Función con Parámetros por Defecto ---
// Se puede asignar un valor por defecto a los parámetros.
// Si no se proporciona un valor al llamar a la función, se usará el valor por defecto.
fun crearSaludo(nombre: String, saludo: String = "Hola") {
    println("$saludo, $nombre.")
}

// --- 6. Función con Argumentos Nombrados ---
// Al llamar a una función, puedes nombrar los argumentos para mayor claridad,
// lo que también permite cambiar su orden.
fun describirPersona(nombre: String, edad: Int, ciudad: String) {
    println("$nombre tiene $edad años y vive en $ciudad.")
}


fun main() {
    println("--- 1. Llamada a función básica ---")
    saludar()

    println("\n--- 2. Llamada a función con parámetros ---")
    saludarPersona("Alex")

    println("\n--- 3. Llamada a función que devuelve un valor ---")
    val resultadoSuma = sumar(10, 5)
    println("La suma de 10 y 5 es: $resultadoSuma")

    println("\n--- 4. Llamada a función como expresión ---")
    val resultadoMultiplicacion = multiplicar(7, 3)
    println("La multiplicación de 7 y 3 es: $resultadoMultiplicacion")

    println("\n--- 5. Llamada a función con parámetros por defecto ---")
    crearSaludo("Maria") // Usa el saludo por defecto "Hola"
    crearSaludo("John", "Hey") // Proporciona un saludo personalizado

    println("\n--- 6. Llamada a función con argumentos nombrados ---")
    // Llamada normal
    describirPersona("Elena", 28, "Madrid")
    // Llamada con argumentos nombrados (el orden puede cambiar)
    describirPersona(ciudad = "Barcelona", nombre = "Carlos", edad = 35)
}
