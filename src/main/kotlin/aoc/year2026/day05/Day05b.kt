package aoc.year2026.day05

import aoc.common.expecting
import aoc.year2026.Input
import java.util.SortedSet

private object Day05b {

    const val MAX_LENGTH = 4

    fun bfs(buttons: List<Button>): SortedSet<Int> {
        val numbers = sortedSetOf(0)

        val queue = ArrayDeque<Int>()
        queue.add(0)

        while (queue.isNotEmpty()) {
            val current = queue.removeFirst()
            numbers.add(current)

            for (button in buttons) {
                val next = button(current)
                if (next.toString().length <= MAX_LENGTH && !numbers.contains(next)) {
                    queue.add(next)
                }
            }
        }
        return numbers
    }

    val input = Input.day05.first()
    val buttons = parseButtons(input)

    val numbers = bfs(buttons)
    val result = numbers.sum()
}

fun main() {
    println(Day05b.result.expecting(41068008))
}
