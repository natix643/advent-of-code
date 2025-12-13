package aoc.year2022

class Input {

    static List<String> getDay01() { readLines("Day01.txt") }

    static List<String> getDay02() { readLines("Day02.txt") }

    static List<String> getDay03() { readLines("Day03.txt") }

    static List<String> getDay04() { readLines("Day04.txt") }

    static List<String> getDay05() { readLines("Day05.txt") }

    static List<String> getDay06() { readLines("Day06.txt") }

    static List<String> getDay07() { readLines("Day07.txt") }

    static List<String> getDay08() { readLines("Day08.txt") }

    static List<String> getDay09() { readLines("Day09.txt") }

    static List<String> getDay10() { readLines("Day10.txt") }

    static List<String> getDay11() { readLines("Day11.txt") }

    static List<String> getDay12() { readLines("Day12.txt") }

    static List<String> getDay13() { readLines("Day13.txt") }

    static List<String> getDay14() { readLines("Day14.txt") }

    static List<String> getDay20() { readLines("Day20.txt") }

    static List<String> getDay21() { readLines("Day21.txt") }

    private static List<String> readLines(String filename) {
        return Input.getResourceAsStream(filename).withReader {
            it.readLines()
        }
    }
}
