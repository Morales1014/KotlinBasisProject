package edu.unicatolica.kotlin

import kotlin.math.pow
import kotlin.random.Random
import kotlin.math.max

fun section(tittle: String) {
    println("\n" + "=".repeat(75))
    println(tittle)
    println("=".repeat(75))
}

fun variablesAndTypes() {
    section("1) Variables and Types")
    val lang: String = "Kotlin"
    var counter = 0

    println("val lang = $lang")
    println("var counter = $counter")
    counter += 3
    println("counter after += 3 => $counter")
}

fun conditionalsASExpressions(n: Int) {
    section("2) Conditionals as Expressions y When")
    val parity = if (n % 2 == 0) "even" else "odd"
    println("n=$n is $parity")
    val description = when {
        n == 0 -> "Zero"
        n in 1..9 -> "one digit positive"
        n < 0 -> "negative"
        else -> "positive (>= 10)"
    }
    println("Description: $description")
}

fun loopsDemo() {
    section("3) Loops: for / while / do-while")

    // Always use when you know the range of the elements
    print("for 1 to 5: ")
    for (i in 1..5) print("$i ")
    println()

    val list = listOf("a", "b", "c")
    print("for over list: ")
    for (x in list) print("$x ")
    println()

    // Use when you don't know the range of elements, but you know a stop condition
    var x = 3
    print("While x>0: ")
    while (x > 0) {
        print("$x ")
        x--
    }
    println()

    // runs AT LEAST ONCE
    var y = 0
    print("do-while y<1: ")
    do {
        print("$y ")
        y++
    } while (y < 1)
    println()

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
    fun promedioDemo() {
        section("4) Promedio de 3 asignaturas (rango 1..5)")

        val n1 = 4.5
        val n2 = 3.2
        val n3 = 5.0

        val promedio = promedioTresAsignaturas(n1, n2, n3)
        val estado = if (promedio >= 3.0) "APROBADO" else "REPROBADO"

        println("Notas: n1=$n1, n2=$n2, n3=$n3")
        println("Promedio: ${"%.2f".format(promedio)}")
        println("Estado: $estado")
    }
}
    fun main() {
        variablesAndTypes()
        conditionalsASExpressions(15)
        loopsDemo()
        promedioDemo()
    }


