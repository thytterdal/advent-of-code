package aoc2026

import common.Challenge
import utils.Direction
import utils.Point
import utils.toGrid

private val aoc2026day4 = object : Challenge(year = 2026, day = 4) {
    override fun silverStar(lines: List<String>): Long {
        return lines.sumOf { line -> line.shortestInstruction() }
    }

    override fun goldStar(lines: List<String>): Long {
        return lines.joinToString("").shortestInstruction()
    }

    private fun String.shortestInstruction(): Long {
        return (1..length).first { size ->
            withIndex()
                .filter { (_, c) -> c != '?' }
                .groupBy({ (i, _) -> i % size }, { (_, c) -> c })
                .all { (_, c) -> c.toSet().size == 1 }
        }.toLong()
    }
}


fun main() = aoc2026day4.run()
