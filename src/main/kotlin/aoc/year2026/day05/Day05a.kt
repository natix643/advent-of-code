package aoc.year2026.day05

import aoc.common.expecting
import aoc.year2026.Input
import java.util.SortedSet

private object Day05a {

    const val MAX_DEPTH = 3

    class Node(
        val number: Int,
        val depth: Int = 0
    )

    fun bfs(buttons: List<Button>): SortedSet<Int> {
        val numbers = sortedSetOf(0)

        val queue = ArrayDeque<Node>()
        queue.add(Node(0))

        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            numbers.add(node.number)

            if (node.depth < MAX_DEPTH) {
                for (button in buttons) {
                    queue.add(
                        Node(
                            number = button(node.number),
                            depth = node.depth + 1
                        )
                    )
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
    println(Day05a.result.expecting(18787))
}
