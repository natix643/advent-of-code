package aoc.year2026.day03

import aoc.common.Point
import aoc.common.expecting
import aoc.year2026.Input

private object Day03a {

    val example1square = """
        #...#
        .....
        .....
        .....
        #...#
    """.trimIndent().lines()

    val example2squares = """
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
    """.trimIndent().lines()

    val example30squares = """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent().lines()

    fun findCorner2Candidates(forest: Forest, corner1: Point): List<Point> {
        val xs = (corner1.x + 1)..<forest.width
        return xs.map { x -> Point(x, corner1.y) }
            .filter { forest.trees.contains(it) }
    }

    fun distanceX(from: Point, to: Point): Int = to.x - from.x

    fun findSquares(forest: Forest): List<Square> {
        val squares = mutableListOf<Square>()

        for (corner1 in forest.trees) {
            for (corner2 in findCorner2Candidates(forest, corner1)) {
                val distance = distanceX(corner1, corner2)
                val corner3 = Point(corner1.x, corner1.y + distance)
                val corner4 = Point(corner1.x + distance, corner1.y + distance)

                if (forest.trees.containsAll(setOf(corner3, corner4))) {
                    squares.add(Square(corner1, corner2, corner3, corner4))
                }
            }
        }
        return squares
    }

    val input = Input.day03
    val forest = parseForest(input)
    val squares = findSquares(forest)

    val result = squares.size
}

fun main() {
    println(Day03a.result.expecting(281))
}
