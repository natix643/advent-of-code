package aoc.year2022.day12

import aoc.year2022.Input

testInput = '''
Sabqponm
abcryxxl
accszExk
acctuvwj
abdefghi
'''.readLines().findAll()

realInput = Input.day12
lines = realInput

Square findTarget(Matrix matrix) {
    def start = matrix[0, 0]

    def visited = [start].toSet()
    def queue = new ArrayDeque<Square>([start])

    while (!queue.empty) {
        def square = queue.remove()

        if (square.letter == ('E' as char)) {
            return square
        }

        matrix.getNeighbors(square).findAll {
            !(it in visited)
        }.each {
            it.previous = square
            queue << it
            visited << it
        }
    }
    return null
}

List<Square> buildPath(Square target) {
    def current = target
    def path = [] as List<Square>

    while (current != null) {
        path << current
        current = current.previous
    }
    return path.reverse()
}

matrix = Matrix.parse(lines)

target = findTarget(matrix)
path = buildPath(target)

result = path.size() - 1
assert result == 423
println result
