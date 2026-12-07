package aoc.year2026.day07

import aoc.common.expecting
import aoc.year2026.Input

private object Day07a {

    val input = Input.day07
    val bindings = parse(input)

    val shovel = bindings.getValue("SHOVEL")
    val result = shovel.coords.run { "${x},${y}" }
}

fun main() {
    println(Day07a.result.expecting("11866,13526"))
}
