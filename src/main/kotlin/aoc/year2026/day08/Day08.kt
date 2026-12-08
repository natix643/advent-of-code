package aoc.year2026.day08

val example = """
    Seed: abcde
    Password start: 60
    Password length: 8
""".trimIndent().lines()

data class Params(
    val seed: String,
    val start: Int,
    val length: Int
)

fun parseParams(lines: List<String>): Params {
    val vals = lines.map { line ->
        line.split(": ")[1]
    }
    return Params(
        seed = vals[0],
        start = vals[1].toInt(),
        length = vals[2].toInt()
    )
}
