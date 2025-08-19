package org.example.tutorial.solid.srp.bad

import java.io.File
import java.net.URL

/**
 * ==================================
 * |  SRP - Principio de Responsabilidad Única (Mal Ejemplo) |
 * ==================================
 *
 * VIOLACIÓN: La clase 'Report' tiene demasiadas responsabilidades.
 *
 * 1.  **Gestión de Contenido:** Se encarga de añadir y eliminar entradas del reporte.
 * 2.  **Formateo de Datos:** Se encarga de dar formato al reporte (toString).
 * 3.  **Persistencia (Guardar/Cargar):** Se encarga de guardar y cargar el reporte a un fichero.
 * 4.  **Comunicación de Red:** Se encarga de descargar datos de una URL.
 *
 * Si necesitamos cambiar la forma en que se guardan los datos (por ejemplo, a una base de datos),
 * o cómo se descargan los datos, o cómo se formatea el reporte, tendríamos que modificar
 * esta única clase. Esto la hace frágil, difícil de mantener y de probar.
 */
class Report {
    private val entries = mutableListOf<String>()

    // Responsabilidad 1: Gestión de Contenido
    fun addEntry(text: String) {
        entries.add(text)
        println("Entrada añadida: '$text'")
    }

    fun removeEntryAt(index: Int) {
        if (index in 0 until entries.size) {
            val removed = entries.removeAt(index)
            println("Entrada eliminada: '$removed'")
        }
    }

    // Responsabilidad 2: Formateo de Datos
    override fun toString(): String {
        return entries.joinToString(System.lineSeparator())
    }

    // Responsabilidad 3: Persistencia
    fun saveToFile(filename: String) {
        try {
            File(filename).writeText(toString())
            println("Reporte guardado en '$filename'")
        } catch (e: Exception) {
            println("Error al guardar el archivo: ${e.message}")
        }
    }

    fun loadFromFile(filename: String) {
        try {
            val content = File(filename).readText()
            entries.clear()
            entries.addAll(content.split(System.lineSeparator()))
            println("Reporte cargado desde '$filename'")
        } catch (e: Exception) {
            println("Error al cargar el archivo: ${e.message}")
        }
    }

    // Responsabilidad 4: Comunicación de Red
    fun loadFromUrl(url: String) {
        try {
            val content = URL(url).readText()
            entries.clear()
            entries.addAll(content.lines())
            println("Reporte cargado desde la URL '$url'")
        } catch (e: Exception) {
            println("Error al cargar desde la URL: ${e.message}")
        }
    }
}

fun main() {
    val report = Report()
    val filename = "report.txt"

    report.addEntry("Primera línea del reporte.")
    report.addEntry("Segunda línea del reporte.")
    println("\n--- Contenido del Reporte ---")
    println(report)

    // Guardamos el reporte
    report.saveToFile(filename)

    // Eliminamos una entrada
    report.removeEntryAt(0)
    println("\n--- Contenido del Reporte (modificado) ---")
    println(report)

    // Cargamos el reporte guardado previamente
    report.loadFromFile(filename)
    println("\n--- Contenido del Reporte (cargado) ---")
    println(report)

    // Limpiamos el archivo para el próximo ejemplo
    File(filename).delete()
}
