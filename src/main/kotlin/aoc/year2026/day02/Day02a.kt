package aoc.year2026.day02

import aoc.common.expecting
import aoc.year2026.Input

private object Day02a {

    val input = Input.day02.first()
    val result = steps(input).sum()
}

fun main() {
    println(Day02a.result.expecting(3960))
}
