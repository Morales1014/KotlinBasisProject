package edu.unicatolica.kotlin

/**
 * Calcula el promedio de 3 notas verificando que cada una esté en [1.0, 5.0].
 * Lanza IllegalArgumentException si alguna está fuera de rango.
 */
fun promedioTresAsignaturas(n1: Double, n2: Double, n3: Double): Double {
    val notas = listOf(n1, n2, n3)
    require(notas.all { it in 1.0..5.0 }) {
        "Todas las notas deben estar entre 1.0 y 5.0. Recibido: $notas"
    }
    return (n1 + n2 + n3) / 3.0
}

/**
 * Demostración: imprime notas, promedio con 2 decimales y estado (APROBADO/REPROBADO).
 * Puedes cambiar n1, n2, n3 por las tuyas.
 */
fun promedioDemo() {
    section("4) Promedio de 3 asignaturas (rango 1..5)")

    // Ejemplo: cambia estos valores si quieres probar otros casos
    val n1 = 4.5
    val n2 = 3.2
    val n3 = 5.0

    val promedio = promedioTresAsignaturas(n1, n2, n3)
    val estado = if (promedio >= 3.0) "APROBADO" else "REPROBADO"

    println("Notas: n1=$n1, n2=$n2, n3=$n3")
    println("Promedio: ${"%.2f".format(promedio)}")
    println("Estado: $estado")
}

fun main() {
    variablesAndTypes()
    conditionalsASExpressions(15)
    loopsDemo()

    // Nueva sección con el cálculo del promedio
    promedioDemo()
}