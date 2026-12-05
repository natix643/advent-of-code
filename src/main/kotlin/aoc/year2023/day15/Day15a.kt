package aoc.year2023.day15

import aoc.common.expecting
import aoc.year2023.Input

private object Day15a {

    val steps = Input.day15.first().split(',')

    val result = steps.sumOf {
        hash(it)
    }
}

fun main() {
    println(Day15a.result.expecting(517965))
}
