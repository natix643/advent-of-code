package aoc.year2022.day01

import aoc.year2022.Input

testInput = """1000
2000
3000

4000

5000
6000

7000
8000
9000

10000
""".readLines().findAll()

realInput = Input.day01.drop(1).join('\n')
input = realInput

blocks = input.split('\n\n')
subSums = blocks.collect { block ->
    def lines = block.readLines().findAll()
    def numbers = lines.collect { it.toInteger() }
    numbers.sum()
}

max = subSums.max()
assert max == 70374
println '# A #'
println max
println()

top3 = subSums.toSorted(Comparator.reverseOrder()).take(3).sum()
assert top3 == 204610
println '# B #'
println top3
