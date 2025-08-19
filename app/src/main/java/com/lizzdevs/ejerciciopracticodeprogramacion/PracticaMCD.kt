package com.lizzdevs.ejerciciopracticodeprogramacion

/**
 * Proyecto: EjercicioPracticoDeProgramacion
 * Creado por: lizzet
 * Fecha: mar
 */

fun main() {

    println(getHCF(12, 18))
    println(getHCF(7, 13))
    println(getHCF(100, 25))

}

fun getHCF(numberA: Int, numberB: Int): Int {
    var a = kotlin.math.abs(numberA)
    var b = kotlin.math.abs(numberB)

    while (b != 0) {
        val temp = b
        b = a % b
        a = temp
    }
    return a
}

