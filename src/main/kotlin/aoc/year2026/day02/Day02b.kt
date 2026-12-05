package aoc.year2026.day02

import aoc.common.expecting
import aoc.year2026.Input

private object Day02b {

    val colors = "roygbv".toList()
    val distances = "612345".toList().map { it.digitToInt() }

    val mapping = colors.zip(distances).toMap()

    fun rearrange(input: String): String {
        val path = input.toList()
        return path.sortedByDescending { mapping.getValue(it) }.joinToString("")
    }

    val input = Input.day02.first()
    val rearranged = rearrange(input)
    val result = steps(rearranged).sum()
}

fun main() {
    println(Day02b.result.expecting(6445))
}
