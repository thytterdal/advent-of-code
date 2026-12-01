package aoc2026

import common.Challenge

private val aoc2026day1 = object : Challenge(year = 2026, day = 1) {
    override fun silverStar(lines: List<String>): Long {
        return lines
            .occurrences()
            .takeLast(3)
            .fold(1L) { acc, i ->
                acc * i.key.toLong()
            }
    }

    override fun goldStar(lines: List<String>): Long {
        return lines
            .occurrences()
            .take(3)
            .fold(1L) { acc, i ->
                acc * i.key.toLong()
            }
    }

    private fun List<String>.occurrences() = this
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
}


fun main() = aoc2026day1.run()
