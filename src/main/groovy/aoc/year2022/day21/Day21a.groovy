package aoc.year2022.day21

import aoc.year2022.Input

import static aoc.year2022.day21.Day21a_.Inner
import static aoc.year2022.day21.Day21a_.Leaf

testInput = '''
root: pppw + sjmn
dbpl: 5
cczh: sllz + lgvd
zczc: 2
ptdq: humn - dvpt
dvpt: 3
lfqf: 4
humn: 5
ljgn: 2
sjmn: drzm * dbpl
sllz: 4
pppw: cczh / lfqf
lgvd: ljgn * ptdq
drzm: hmdt - zczc
hmdt: 32
'''.readLines().findAll()

realInput = Input.day21
def lines = realInput

class Day21a_ {

    static trait Node {
        String name
    }

    static class Leaf implements Node {
        long value
    }

    static class Inner implements Node {
        String left
        String right
        String operator
    }
}

long eval(Map<String, Day21a_.Node> bindings, Day21a_.Node node) {
    switch (node) {
        case Leaf:
            return node.value
        case Inner:
            def left = eval(bindings, bindings[node.left])
            def right = eval(bindings, bindings[node.right])

            switch (node.operator) {
                case '+':
                    return left + right
                case '-':
                    return left - right
                case '*':
                    return left * right
                case '/':
                    return left / right
            }
    }
}

List<Day21a_.Node> nodes = lines.collect { line ->
    def (name, value) = line.split(':').collect { it.trim() }
    if (value.isLong()) {
        return new Leaf(name: name, value: value.toLong())
    } else {
        def (left, operator, right) = value.split()
        return new Inner(name: name, left: left, right: right, operator: operator)
    }
}

Map<String, Day21a_.Node> bindings = nodes.collectEntries {
    [(it.name): it]
}

result = eval(bindings, bindings['root'])
assert result == 66174565793494
println result
