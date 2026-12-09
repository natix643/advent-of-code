package aoc.year2026.day09

import aoc.common.Matrix

val example1 = """
    ...#..
    ......
    F...F.
    L..7..
    ......
    ...#..
""".trimIndent().lines()

val example2 = """
    F-7
    |#|
    L-J
""".trimIndent().lines()

val example3 = """
    ..........
    .|.F..|...
    ..|....-..
    ...L.F-..J
    L...#...-.
    .....-...|
    ..7#L..|..
    |.........
    ..||..-.-.
    ..........
""".trimIndent().lines()


fun baseTime(char: Char): Long = when (char) {
    '|' -> 2
    '-' -> 3
    'F' -> 5
    '7' -> 7
    'L' -> 11
    'J' -> 13
    else -> 0
}

fun totalTime(matrix: Matrix<Char>): Long {
    var totalTime = 0L
    matrix.rows().forEachIndexed { y, row ->
        row.forEachIndexed { x, char ->
            val factor = 1L + y + 1000L * x
            totalTime += factor * baseTime(char)
        }
    }
    return totalTime
}
