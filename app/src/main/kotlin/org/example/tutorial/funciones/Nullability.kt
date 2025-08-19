package org.example.tutorial.funciones

/**
 * ==================================
 * |      02. NULLABILITY           |
 * ==================================
 *
 * Uno de los pilares de Kotlin es su sistema de tipos diseñado para eliminar el peligro
 * de las NullPointerExceptions (NPE). Kotlin distingue entre tipos que pueden contener nulos
 * (nullable) y tipos que no (non-null).
 */
fun main() {
    /**
     * -------------------------
     * | Tipos Non-Null (No Nulos) |
     * -------------------------
     *
     * Por defecto, los tipos en Kotlin no pueden contener 'null'.
     * El compilador fuerza esta regla.
     */
    var textoNoNulo: String = "Este texto no puede ser nulo"
    // textoNoNulo = null // Error de compilación: Null can not be a value of a non-null type String

    println("Texto no nulo: $textoNoNulo")


    /**
     * -----------------------
     * | Tipos Nullable (Nulables) |
     * -----------------------
     *
     * Para permitir que una variable contenga 'null', debes declararla explícitamente
     * como nullable añadiendo un '?' al final del tipo.
     */
    var textoNulable: String? = "Este texto puede ser nulo"
    println("Texto nulable (inicial): $textoNulable")
    textoNulable = null
    println("Texto nulable (después de asignar null): $textoNulable")


    /**
     * ---------------------------------
     * | Manejo Seguro de Tipos Nullable |
     * ---------------------------------
     *
     * Kotlin no te permite acceder a propiedades o llamar a métodos en una variable nullable
     * sin una comprobación de nulidad.
     */

    // --- 1. Safe Call Operator (?.) ---
    // El operador de llamada segura ejecuta la operación solo si la variable no es nula.
    // Si es nula, toda la expresión devuelve 'null'.
    println("\n--- 1. Operador de Llamada Segura (?.) ---")
    var nombre: String? = "Kotlin"
    println("Longitud del nombre: ${nombre?.length}") // Imprime 6

    nombre = null
    println("Longitud del nombre (cuando es nulo): ${nombre?.length}") // Imprime null


    // --- 2. Elvis Operator (?:) ---
    // El operador Elvis se usa para proporcionar un valor por defecto cuando una expresión es nula.
    // "Si lo de la izquierda no es nulo, úsalo; si no, usa lo de la derecha".
    println("\n--- 2. Operador Elvis (?:) ---")
    var apellido: String? = null
    val longitudApellido = apellido?.length ?: 0 // Si es nulo, devuelve 0
    println("Longitud del apellido: $longitudApellido")

    val nombreCompleto = nombre ?: "Invitado"
    println("Nombre de usuario: $nombreCompleto")


    // --- 3. Not-Null Assertion Operator (!!) ---
    // El operador de aserción no nula convierte cualquier valor a un tipo no nulo.
    // Si el valor es 'null', lanza una NullPointerException.
    // ¡ÚSALO CON PRECAUCIÓN! Solo cuando estés 100% seguro de que el valor no es nulo.
    println("\n--- 3. Operador de Aserción no Nula (!!) ---")
    var lenguaje: String? = "Kotlin"
    // println(lenguaje!!.length) // Funciona, imprime 6

    lenguaje = null
    try {
        // Esta línea lanzará una NullPointerException
        println(lenguaje!!.length)
    } catch (e: NullPointerException) {
        println("¡Error! Se intentó forzar un valor nulo con '!!'. Excepción: $e")
    }


    // --- 4. Smart Casts (Conversiones Inteligentes) ---
    // El compilador de Kotlin es lo suficientemente inteligente como para saber si has
    // comprobado la nulidad de una variable.
    println("\n--- 4. Smart Casts ---")
    var ciudad: String? = "Madrid"
    if (ciudad != null) {
        // Dentro de este bloque, 'ciudad' es tratado como un String no nulo.
        println("La ciudad es $ciudad y su longitud es ${ciudad.length}")
    } else {
        println("No se proporcionó ninguna ciudad.")
    }
}
