package aoc.year2026.day02

import aoc.year2026.day02.Day02a.mapping
import aoc.year2026.day02.Day02a.module

val example1 = "obbvb"
val example2 = "roygbv"
val example3 = "vbgyor"
val example4 = "vvvvvv"

fun steps(input: String): List<Int> {
    val path = listOf('r') + input.toList()
    val positions = path.map { mapping.getValue(it) }
    val steps = positions.windowed(2)
    return steps.map { (a, b) ->
        val step = Math.floorMod(b - a, module)
        if (step == 0) module else step
    }
}
