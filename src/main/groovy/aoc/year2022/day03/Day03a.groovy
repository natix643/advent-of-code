package aoc.year2022.day03

import aoc.year2022.Input

testInput = '''
vJrwpWtwJgWrhcsFMMfFFhFp
jqHRNqRjqzjGDLGLrsFMfFZSrLrFZsSL
PmmdzqPrVvPwwTWBwg
wMqvLMZHhHMvwLHjbvcjnnSBnvTQFn
ttgJtRGJQctTZtZT
CrZsJsPPZsGzwwsLwLmpwMDw
'''.readLines().findAll()

lines = Input.day03

alphabet = ('a'..'z') + ('A'..'Z')

def priority(letter) {
    return alphabet.indexOf(letter) + 1
}

result = lines.collect { line ->
    def middle = line.size() / 2
    def left = line[0..<middle]
    def right = line[middle..<line.size()]
    def item = left.toSet().intersect(right.toSet()).first()
    priority(item)
}.sum()

assert result == 7716
println result
