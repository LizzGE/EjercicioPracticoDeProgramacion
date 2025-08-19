package com.lizzdevs.ejerciciopracticodeprogramacion

/**
 * Proyecto: EjercicioPracticoDeProgramacion
 * Creado por: lizzet
 * Fecha: mar
 */

fun main() {
    val nums = arrayOf(2, 3, 5)
    println(getAddition(nums))

}


fun getAddition(numbers: Array<Int>): Int {
    var sum = 0
    for (num in numbers) {
        sum += num
    }
    return sum
}