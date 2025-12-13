package aoc.year2022.day06

import aoc.year2022.Input

testInput = 'mjqjpqmgbljsphdztnvjfqwrcgsmlb'
realInput = Input.day06[0]
input = realInput.toList()

windowSize = 4

result = input.collate(windowSize, 1, false).findIndexOf {
    it.toSet().size() == windowSize
} + windowSize

assert result == 1140
println result
