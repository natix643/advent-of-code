package aoc.year2026.day09

import aoc.common.Matrix
import aoc.common.Point
import aoc.common.beautify
import aoc.common.expecting
import aoc.year2026.Input

private object Day09a {

    fun repair(matrix: Matrix<Char>) {
        do {
            matrix.prettyPrint()
            val proceed = repairIteration(matrix)
        } while (proceed)
    }

    fun repairIteration(matrix: Matrix<Char>): Boolean {
        var repaired = false

        matrix.forEach { item, point ->
            if (item == '.') {
                when {
                    isF(matrix, point) -> {
                        matrix[point] = 'F'
                        repaired = true
                    }

                    is7(matrix, point) -> {
                        matrix[point] = '7'
                        repaired = true
                    }

                    isJ(matrix, point) -> {
                        matrix[point] = 'J'
                        repaired = true
                    }

                    isL(matrix, point) -> {
                        matrix[point] = 'L'
                        repaired = true
                    }

                    isHLine(matrix, point) -> {
                        matrix[point] = '-'
                        repaired = true
                    }

                    isVLine(matrix, point) -> {
                        matrix[point] = '|'
                        repaired = true
                    }
                }
            }
        }
        return repaired
    }

    fun isF(matrix: Matrix<Char>, point: Point): Boolean {
        return when {
            matrix.right(point) in setOf('-', 'J', '7')
                && matrix.down(point) in setOf('|', 'J', 'L') -> true

            matrix.left(point) in setOf(null, '#', '|', 'J', '7')
                && matrix.up(point) in setOf(null, '#', '-', 'J', 'L') -> true

            else -> false
        }
    }

    fun is7(matrix: Matrix<Char>, point: Point): Boolean {
        return when {
            matrix.left(point) in setOf('-', 'F', 'L')
                && matrix.down(point) in setOf('|', 'J', 'L') -> true

            matrix.right(point) in setOf(null, '#', '|', 'F', 'L')
                && matrix.up(point) in setOf(null, '#', '-', 'J', 'L') -> true

            else -> false
        }
    }

    fun isJ(matrix: Matrix<Char>, point: Point): Boolean {
        return when {
            matrix.left(point) in setOf('-', 'F', 'L')
                && matrix.up(point) in setOf('|', 'F', '7') -> true

            matrix.right(point) in setOf(null, '#', '|', 'F', 'L')
                && matrix.down(point) in setOf(null, '#', '-', 'F', '7') -> true

            else -> false
        }
    }

    fun isL(matrix: Matrix<Char>, point: Point): Boolean {
        return when {
            matrix.right(point) in setOf('-', 'J', '7')
                && matrix.up(point) in setOf('|', 'F', '7') -> true

            matrix.left(point) in setOf(null, '#', '|', 'J', '7')
                && matrix.down(point) in setOf(null, '#', '-', 'F', '7') -> true

            else -> false
        }
    }

    fun isHLine(matrix: Matrix<Char>, point: Point): Boolean {
        return when {
            matrix.left(point) in setOf('-', 'F', 'L')
                && matrix.right(point) in setOf('-', 'J', '7') -> true

            matrix.up(point) in setOf(null, '#', '-', 'J', 'L')
                && matrix.down(point) in setOf(null, '#', '-', 'F', '7') -> true

            else -> false
        }
    }

    fun isVLine(matrix: Matrix<Char>, point: Point): Boolean {
        return when {
            matrix.up(point) in setOf('|', 'F', '7')
                && matrix.down(point) in setOf('|', 'J', 'L') -> true

            matrix.left(point) in setOf(null, '#', '|', 'J', '7')
                && matrix.right(point) in setOf(null, '#', '|', 'F', 'L') -> true

            else -> false
        }
    }

    fun Matrix<Char>.left(point: Point): Char? {
        return leftOf(point)?.let { this[it] }
    }

    fun Matrix<Char>.right(point: Point): Char? {
        return rightOf(point)?.let { this[it] }
    }

    fun Matrix<Char>.up(point: Point): Char? {
        return above(point)?.let { this[it] }
    }

    fun Matrix<Char>.down(point: Point): Char? {
        return bellow(point)?.let { this[it] }
    }

    fun Matrix<Char>.prettyPrint() {
        println(format { _, item -> item.beautify() })
    }

    val input = Input.day09
    val matrix = Matrix.parse(input).also {
        repair(it)
    }

    val result = totalTime(matrix)

}

fun main() {
    println(Day09a.result.expecting(7991196083))
}
