package org.example.tutorial.solid.ocp.bad

/**
 * ==================================
 * | OCP - Principio Abierto/Cerrado (Mal Ejemplo) |
 * ==================================
 *
 * VIOLACIÓN: La clase 'CalculadoraDeArea' no está cerrada a la modificación.
 *
 * Cada vez que queremos añadir una nueva forma geométrica (por ejemplo, un Triángulo),
 * tenemos que MODIFICAR la clase 'CalculadoraDeArea' añadiendo un nuevo 'if' o una
 * nueva rama en el 'when'.
 *
 * Esto viola el principio Abierto/Cerrado, que dice que una entidad de software
 * (clase, módulo, función) debería estar abierta para su extensión, pero cerrada
 * para su modificación.
 *
 * El problema es que cada cambio en esta clase puede introducir errores en la lógica
 * existente y requiere volver a probar toda la clase.
 */

// --- Clases de Formas Geométricas ---
class Rectangulo(val ancho: Double, val alto: Double)
class Circulo(val radio: Double)
// Si quisiéramos añadir un Triángulo, tendríamos que crear la clase aquí...
// class Triangulo(val base: Double, val altura: Double)

// --- Clase que calcula el área ---
class CalculadoraDeArea {
    // Este método tiene que ser modificado por cada nueva forma
    fun calcularAreaTotal(formas: List<Any>): Double {
        var areaTotal = 0.0
        for (forma in formas) {
            when (forma) {
                is Rectangulo -> {
                    areaTotal += forma.ancho * forma.alto
                }
                is Circulo -> {
                    areaTotal += Math.PI * forma.radio * forma.radio
                }
                // Y aquí tendríamos que añadir el 'is Triangulo -> { ... }'
            }
        }
        return areaTotal
    }
}

fun main() {
    val rectangulo = Rectangulo(10.0, 5.0)
    val circulo = Circulo(7.0)

    val formas: List<Any> = listOf(rectangulo, circulo)

    val calculadora = CalculadoraDeArea()
    val areaTotal = calculadora.calcularAreaTotal(formas)

    println("--- Calculadora de Área (Mal Ejemplo) ---")
    println("El área total de las formas es: $areaTotal")
    println("\nPara añadir un Triángulo, necesitaríamos modificar la clase 'CalculadoraDeArea'.")
}
