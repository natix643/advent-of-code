package aoc.year2022.day04

import aoc.year2022.Input

testInput = '''
2-4,6-8
2-3,4-5
5-7,7-9
2-8,3-7
6-6,4-6
2-6,4-8
'''.readLines().findAll()

lines = Input.day04

result = lines.count { line ->
    def (left, right) = line.split(',').collect { assignment ->
        def (from, to) = assignment.split('-')*.toInteger()
        from..to
    }
    left.containsAll(right) || right.containsAll(left)
}

assert result == 532
println result
