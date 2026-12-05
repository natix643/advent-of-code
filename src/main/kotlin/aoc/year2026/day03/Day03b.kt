package aoc.year2026.day03

import aoc.common.Point
import aoc.common.expecting
import aoc.year2026.Input

private object Day03b {

    fun Point.rotate90Clockwise() = Point(x = -y, y = x)

    operator fun Point.plus(vector: Point) = Point(
        x = this.x + vector.x,
        y = this.y + vector.y
    )

    val example1square = """
        .#...
        ....#
        .....
        #....
        ...#.
    """.trimIndent().lines()

    val example6squares = """
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#
    """.trimIndent().lines()

    val example196squares = """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
    """.trimIndent().lines()

    fun findCorner2Candidates(forest: Forest, corner1: Point): List<Point> {
        val candidates = mutableListOf<Point>()

        for (y in (corner1.y)..<forest.height) {
            for (x in (corner1.x + 1)..<forest.width) {
                val candidate = Point(x, y)
                if (forest.trees.contains(candidate)) {
                    candidates.add(candidate)
                }
            }
        }
        return candidates
    }

    fun distanceVector(from: Point, to: Point) = Point(
        x = to.x - from.x,
        y = to.y - from.y
    )

    fun findSquares(forest: Forest): List<Square> {
        val squares = mutableListOf<Square>()

        for (corner1 in forest.trees) {
            for (corner2 in findCorner2Candidates(forest, corner1)) {
                val vector1 = distanceVector(corner1, corner2)
                val vector2 = vector1.rotate90Clockwise()

                val corner3 = corner1 + vector2
                val corner4 = corner1 + vector1 + vector2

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
    println(Day03b.result.expecting(944))
}
