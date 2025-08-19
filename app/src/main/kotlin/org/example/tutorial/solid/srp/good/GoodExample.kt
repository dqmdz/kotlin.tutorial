package org.example.tutorial.solid.srp.good

import java.io.File
import java.net.URL

/**
 * ==================================
 * |  SRP - Principio de Responsabilidad Única (Buen Ejemplo) |
 * ==================================
 *
 * SOLUCIÓN: Separamos las responsabilidades en clases distintas. Cada clase
 * tiene ahora una única razón para cambiar.
 *
 * 1.  **Report:** Se encarga únicamente de gestionar el contenido del reporte (añadir/eliminar entradas).
 *     Su única responsabilidad es el contenido en sí.
 *
 * 2.  **ReportFormatter:** Se encarga de formatear el reporte. Si queremos cambiar el formato
 *     (a JSON, XML, etc.), solo modificamos esta clase.
 *
 * 3.  **PersistenceManager:** Se encarga de la persistencia (guardar/cargar). Si queremos cambiar
 *     el medio de almacenamiento (a una base de datos, a la nube), solo modificamos esta clase.
 *
 * Esto hace que el sistema sea más robusto, mantenible y fácil de probar.
 */

// --- Responsabilidad 1: Gestión del Contenido ---
class Report {
    private val entries = mutableListOf<String>()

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

    // Proporciona acceso a las entradas para que otras clases puedan usarlas
    fun getEntries(): List<String> = entries.toList()
}

// --- Responsabilidad 2: Formateo de Datos ---
class ReportFormatter {
    fun format(report: Report): String {
        return report.getEntries().joinToString(System.lineSeparator())
    }
}

// --- Responsabilidad 3: Persistencia y Comunicación ---
class PersistenceManager {
    fun saveToFile(report: Report, formatter: ReportFormatter, filename: String) {
        try {
            File(filename).writeText(formatter.format(report))
            println("Reporte guardado en '$filename'")
        } catch (e: Exception) {
            println("Error al guardar el archivo: ${e.message}")
        }
    }

    // La carga podría estar en esta clase o en otra si la lógica se vuelve compleja
    fun loadFromFile(filename: String): List<String> {
        return try {
            val content = File(filename).readText()
            println("Reporte cargado desde '$filename'")
            content.lines()
        } catch (e: Exception) {
            println("Error al cargar el archivo: ${e.message}")
            emptyList()
        }
    }

    fun loadFromUrl(url: String): List<String> {
        return try {
            val content = URL(url).readText()
            println("Reporte cargado desde la URL '$url'")
            content.lines()
        } catch (e: Exception) {
            println("Error al cargar desde la URL: ${e.message}")
            emptyList()
        }
    }
}

fun main() {
    // Creamos instancias de nuestras clases especializadas
    val report = Report()
    val formatter = ReportFormatter()
    val persistence = PersistenceManager()
    val filename = "report_good.txt"

    report.addEntry("Primera línea del reporte (SRP).")
    report.addEntry("Segunda línea del reporte (SRP).")

    println("\n--- Contenido del Reporte (formateado) ---")
    val formattedReport = formatter.format(report)
    println(formattedReport)

    // Guardamos el reporte usando el gestor de persistencia
    persistence.saveToFile(report, formatter, filename)

    // Para cargar, podríamos tener un método en Report que acepte una lista
    // o manejarlo externamente. Por simplicidad, lo mostramos aquí.
    val loadedEntries = persistence.loadFromFile(filename)
    val newReport = Report()
    loadedEntries.forEach { newReport.addEntry(it) }

    println("\n--- Contenido del Reporte (cargado) ---")
    println(formatter.format(newReport))

    // Limpiamos el archivo
    File(filename).delete()
}
