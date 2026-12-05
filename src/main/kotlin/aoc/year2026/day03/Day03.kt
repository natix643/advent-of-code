package aoc.year2026.day03

import aoc.common.Point
import java.util.NavigableSet
import java.util.TreeSet

const val TREE = '#'

data class Forest(
    val height: Int,
    val width: Int,
    val trees: NavigableSet<Point>
)

data class Square(
    val corner1: Point,
    val corner2: Point,
    val corner3: Point,
    val corner4: Point
) {
    override fun toString() = listOf(corner1, corner2, corner3, corner4).toString()
}

fun parseForest(lines: List<String>): Forest {
    val trees = TreeSet<Point>()
    for (y in lines.indices) {
        for (x in lines[y].indices) {
            if (lines[y][x] == TREE) {
                trees.add(Point(x, y))
            }
        }
    }
    return Forest(
        height = lines.size,
        width = lines[0].length,
        trees = trees
    )
}
