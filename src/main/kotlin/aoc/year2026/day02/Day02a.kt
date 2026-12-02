package aoc.year2026.day02

import aoc.common.expecting
import aoc.year2026.Input

object Day02a {

    val colors = "roygbv".toList()
    val distances = colors.indices.toList()
    val module = colors.size

    val mapping = colors.zip(distances).toMap()

    val input = Input.day02.first()
    val result = steps(input).sum()
}

fun main() {
    println(Day02a.result.expecting(3960))
}
