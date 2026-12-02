package aoc.year2026.day02

val example1 = "obbvb"
val example2 = "roygbv"
val example3 = "vbgyor"
val example4 = "vvvvvv"

private val colors = "roygbv".toList()
private val distances = colors.indices.toList()
private val module = colors.size
private val mapping = colors.zip(distances).toMap()

fun steps(input: String): List<Int> {
    val path = listOf('r') + input.toList()
    val positions = path.map { mapping.getValue(it) }
    val steps = positions.windowed(2)
    return steps.map { (a, b) ->
        val step = Math.floorMod(b - a, module)
        if (step == 0) module else step
    }
}
