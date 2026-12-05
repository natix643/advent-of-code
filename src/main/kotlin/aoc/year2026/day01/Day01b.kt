package aoc.year2026.day01

import aoc.common.expecting
import aoc.common.product
import aoc.year2026.Input

private object Day01b {

    fun solve(lines: List<String>) = lines
        .map { it.toInt() }
        .groupBy { it }
        .entries
        .sortedBy { it.value.size }
        .take(3)
        .map { it.key }
        .product()

    val result = solve(Input.day01)
}

fun main() {
    println(Day01b.result.expecting(201179790))
}
