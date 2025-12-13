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

result = lines.collate(3).collect { triplet ->
    def item = triplet.collect { it.toSet() }
            .inject { accumulator, next -> accumulator.intersect(next) }
            .first()
    priority(item)
}.sum()

assert result == 2973
println result
