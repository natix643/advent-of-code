package aoc.year2024.day02

import aoc.common.expecting
import aoc.year2024.Input

private object Day02a {

    fun isReportSafe(report: IntList): Boolean {
        return report.steps().isSafe()
    }

    val reports = parseReports(Input.day02)

    val result = reports.count {
        isReportSafe(it)
    }
}

fun main() {
    println(Day02a.result.expecting(218))
}
