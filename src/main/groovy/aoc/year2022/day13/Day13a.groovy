package aoc.year2022.day13

import aoc.year2022.Input
import groovy.json.JsonSlurper

def testInput = '''
[1,1,3,1,1]
[1,1,5,1,1]

[[1],[2,3,4]]
[[1],4]

[9]
[[8,7,6]]

[[4,4],4,4]
[[4,4],4,4,4]

[7,7,7,7]
[7,7,7]

[]
[3]

[[[]]]
[[]]

[1,[2,[3,[4,[5,6,7]]]],8,9]
[1,[2,[3,[4,[5,6,0]]]],8,9]
'''

realInput = Input.day13.join('\n')

def compare(List left, List right) {
    if (left == right) {
        return 0
    }
    if (left.empty) {
        return -1
    }
    if (right.empty) {
        return 1
    }

    def headCompare = compare(left.head(), right.head())
    if (headCompare != 0) {
        return headCompare
    } else {
        return compare(left.tail(), right.tail())
    }
}

def compare(int left, int right) {
    return left <=> right
}

def compare(List left, int right) {
    return compare(left, [right])
}

def compare(int left, List right) {
    return compare([left], right)
}

pairs = realInput.split('\n\n').collect { pair ->
    pair.readLines().findAll().collect { line ->
        new JsonSlurper().parse(new StringReader((line))) as List
    }
}

result = pairs.indexed().collect { int index, pair ->
    def (left, right) = pair
    def comparison = compare(left, right)
    return comparison < 0 ? (index + 1) : 0
}.sum()

assert result == 6395
println result
