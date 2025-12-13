package aoc.year2022.day02

import aoc.year2022.Input

import static aoc.year2022.day02.Day02b_.Outcome
import static aoc.year2022.day02.Day02b_.Shape

testInput = '''
A Y
B X
C Z
'''.readLines().findAll()

realInput = Input.day02
lines = realInput

class Day02b_ {

    enum Shape {
        ROCK,
        PAPER,
        SCISSORS

        static BY_CODE = [
            'A': ROCK,
            'B': PAPER,
            'C': SCISSORS
        ]

        def getScore() {
            switch (this) {
                case ROCK: return 1
                case PAPER: return 2
                case SCISSORS: return 3
            }
        }
    }

    enum Outcome {
        LOSE,
        DRAW,
        WIN

        static BY_CODE = [
            'X': LOSE,
            'Y': DRAW,
            'Z': WIN
        ]

        def getScore() {
            switch (this) {
                case LOSE: return 0
                case DRAW: return 3
                case WIN: return 6
            }
        }
    }
}

Shape selectShape(Shape opponent, Outcome outcome) {
    def ordinal = opponent.ordinal()
    if (outcome == Outcome.LOSE) {
        ordinal--
    } else if (outcome == Outcome.WIN) {
        ordinal++
    }
    return Shape.values()[ordinal % Shape.values().size()]
}

result = lines.collect { line ->
    def (opponentCode, outcomeCode) = line.split()
    def opponentShape = Shape.BY_CODE[opponentCode]
    def outcome = Outcome.BY_CODE[outcomeCode]
    def myShape = selectShape(opponentShape, outcome)

    myShape.score + outcome.score
}.sum()

assert result == 13490
println result
