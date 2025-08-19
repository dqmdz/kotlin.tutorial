package org.example.tutorial.solid.ocp.good

/**
 * ==================================
 * | OCP - Principio Abierto/Cerrado (Buen Ejemplo) |
 * ==================================
 *
 * SOLUCIÓN: Usamos una abstracción (una interfaz o clase abstracta) para permitir la extensión.
 *
 * 1.  **Interfaz 'Forma':** Creamos una interfaz 'Forma' que define un contrato: cualquier
 *     forma debe tener un método 'calcularArea()'.
 *
 * 2.  **Clases Concretas:** Cada forma ('Rectangulo', 'Circulo', 'Triangulo') implementa
 *     la interfaz 'Forma' y proporciona su propia lógica para calcular el área.
 *
 * 3.  **CalculadoraDeArea:** Esta clase ahora trabaja con la abstracción ('Forma'). No le
 *     importa qué tipo de forma concreta es, solo sabe que puede llamar a 'calcularArea()'.
 *
 * Con este diseño, la clase 'CalculadoraDeArea' está **CERRADA a la modificación** (no
 * necesitamos cambiar su código) pero **ABIERTA a la extensión** (podemos crear
 * infinitas nuevas clases de formas que implementen la interfaz 'Forma' y la calculadora
 * funcionará con ellas sin problemas).
 */

// --- 1. Abstracción ---
interface Forma {
    fun calcularArea(): Double
}

// --- 2. Clases Concretas que implementan la abstracción ---
class Rectangulo(val ancho: Double, val alto: Double) : Forma {
    override fun calcularArea(): Double {
        return ancho * alto
    }
}

class Circulo(val radio: Double) : Forma {
    override fun calcularArea(): Double {
        return Math.PI * radio * radio
    }
}

// ¡Podemos añadir una nueva forma sin tocar la calculadora!
class Triangulo(val base: Double, val altura: Double) : Forma {
    override fun calcularArea(): Double {
        return (base * altura) / 2
    }
}

// --- 3. La clase principal ahora depende de la abstracción ---
class CalculadoraDeArea {
    // Este método ya no necesita ser modificado.
    fun calcularAreaTotal(formas: List<Forma>): Double {
        var areaTotal = 0.0
        for (forma in formas) {
            // Simplemente llama al método del contrato.
            areaTotal += forma.calcularArea()
        }
        return areaTotal
    }
}

fun main() {
    val rectangulo = Rectangulo(10.0, 5.0)
    val circulo = Circulo(7.0)
    // Creamos una instancia de la nueva forma.
    val triangulo = Triangulo(8.0, 4.0)

    // La lista ahora es de tipo 'Forma'.
    val formas: List<Forma> = listOf(rectangulo, circulo, triangulo)

    val calculadora = CalculadoraDeArea()
    val areaTotal = calculadora.calcularAreaTotal(formas)

    println("--- Calculadora de Área (Buen Ejemplo) ---")
    println("El área total de las formas es: $areaTotal")
    println("\nSe añadió la clase 'Triangulo' sin modificar la 'CalculadoraDeArea'.")
}
