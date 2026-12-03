package aoc2026

import aoc2023.day13.pattern
import common.Challenge

private val aoc2026day2 = object : Challenge(year = 2026, day = 2) {
    val pattern = "roygbv"
    val distances = pattern.flatMap { c ->
        pattern.mapNotNull { c2 ->
            val key = "$c$c2"
            if (c == c2) {
                key to 6L
            } else {
                val start = pattern.indexOf(c)
                val end = pattern.indexOf(c2)
                if (start < end) {
                    key to (end - start).toLong()
                } else {
                    key to ((pattern.length - start) + end).toLong()
                }
            }
        }
    }.toMap()

    override fun silverStar(lines: List<String>): Long {
        return lines.first().zipWithNext { a, b -> distances["$a$b"] ?: 0L }.sum() + (distances["r${lines.first().first()}"] ?: 0L)
    }

    override fun goldStar(lines: List<String>): Long {
        val remaining = lines.first().groupingBy { it }.eachCount().toMutableMap()
        var sum = 6L
        var current: Char? = pattern.first()
        while (current != null) {
            val count = (remaining[current] ?: 0) - 1
            remaining.remove(current)

            sum += (count * 6L)
            current = distances.maxDistance(current).entries.sortedByDescending { it.value }.firstOrNull { entry ->
                val candidate = entry.key.last()
                candidate in remaining
            }?.also { sum += it.value }?.key?.last()
        }
        return sum
    }

    private fun Map<String, Long>.maxDistance(start: Char) = filterKeys { it.startsWith(start) }
}


fun main() = aoc2026day2.run()
