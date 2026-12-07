package aoc.year2026.day07

import aoc.common.Point

val example = """
    A is at 10606,13707
    B is +17,-161 from A
    C is -91,+60 from D
    E is at 10379,13888
    G is +0,-0 from H
    SHOVEL is between F and C
    F is at 9960,13817
    D is between E and B
""".trimIndent().lines()

typealias Bindings = Map<String, Location>

fun Int.withPlus() = if (this > 0) "+$this" else "$this"

abstract class Location(
    val bindings: Bindings
) {
    val coords: Point by lazy { eval() }

    abstract fun eval(): Point
}

class At(
    bindings: Bindings,
    val point: Point
) : Location(bindings) {

    override fun eval() = point

    override fun toString() = "at ${point.x},${point.y}"

    companion object {
        val REGEX = Regex("""(\w+) is at (\d+),(\d+)""")
    }
}

class From(
    bindings: Bindings,
    val other: String,
    val distance: Point
) : Location(bindings) {

    override fun eval() = bindings.getValue(other).coords + distance

    override fun toString(): String {
        return "${distance.x.withPlus()},${distance.y.withPlus()} from $other"
    }

    companion object {
        val REGEX = Regex("""(\w+) is ([+-]\d+),([+-]\d+) from (\w+)""")
    }
}

class Between(
    bindings: Bindings,
    val point1: String,
    val point2: String
) : Location(bindings) {

    override fun eval(): Point {
        val p1 = bindings.getValue(point1).coords
        val p2 = bindings.getValue(point2).coords
        return Point(
            x = (p1.x + p2.x) / 2,
            y = (p1.y + p2.y) / 2
        )
    }

    override fun toString(): String {
        return "between $point1 and $point2"
    }

    companion object {
        val REGEX = Regex("""(\w+) is between (\w+) and (\w+)""")
    }
}

fun parse(lines: List<String>): Bindings {
    val bindings = mutableMapOf<String, Location>()
    for (line in lines) {
        when {
            At.REGEX.matches(line) -> {
                val (id, x, y) = At.REGEX.matchEntire(line)!!.destructured
                bindings[id] = At(bindings, Point(x.toInt(), y.toInt()))
            }

            From.REGEX.matches(line) -> {
                val (id, x, y, other) = From.REGEX.matchEntire(line)!!.destructured
                bindings[id] = From(bindings, other, Point(x.toInt(), y.toInt()))
            }

            Between.REGEX.matches(line) -> {
                val (id, point1, point2) = Between.REGEX.matchEntire(line)!!.destructured
                bindings[id] = Between(bindings, point1, point2)
            }
        }
    }
    return bindings
}
