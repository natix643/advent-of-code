package aoc.year2026.day08

import aoc.common.expecting
import aoc.year2026.Input

private object Day08a {

    fun generatePassword(params: Params): String {
        val (seed, start, length) = params

        val buffer = seed.toMutableList()

        var i = 1
        while (buffer.size < start + length) {
            val newChars = buffer.subList(i - 1, 2 * i - 1).reversed()
            buffer.addAll(newChars)
            i++
        }

        return buffer.subList(start - 1, start + length - 1).joinToString("")
    }

    val input = Input.day08
    val params = parseParams(input)

    val result = generatePassword(params)
}

fun main() {
    println(Day08a.result.expecting("qrchgnvjnqjhgnqr"))
}
