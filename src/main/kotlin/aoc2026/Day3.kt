package aoc2026

import common.Challenge
import utils.Direction
import utils.Point
import utils.toGrid

private val aoc2026day3 = object : Challenge(year = 2026, day = 3) {
    private val directions = listOf(
        Direction.DownLeft,
        Direction.Down,
        Direction.DownRight,
        Direction.Right,
    )

    override fun silverStar(lines: List<String>): Long {
        val grid = lines.toGrid()
        var count = lines.indices.sumOf { grid.traverse(Point(0, it)) }

        return count
    }

    override fun goldStar(lines: List<String>): Long {
        val grid = lines.toGrid()

        return lines.indices.sumOf { grid.traverseSkewed(Point(0, it), lines.size) }
    }

    private fun Map<Point, Char>.traverseSkewed(start: Point, maxX: Int): Long {
        var sum = 0L
        var pos = start
        while (pos in this) {
            if (this[pos] == '#') {
                (0 until maxX).forEach { distance ->
                    val candidates = this.candidates(pos, distance)
                    candidates.forEach { candidate ->
                        val xDiff = candidate.x - pos.x
                        val yDiff = candidate.y - pos.y

                        val bottomLeft = Point(x = pos.x - yDiff, y = pos.y + xDiff)
                        val bottomRight = Point(x = bottomLeft.x + xDiff, y = bottomLeft.y + yDiff)
                        if (this[bottomLeft]== '#' && this[bottomRight] == '#') { sum++ }
                    }
                }
            }
            pos += Direction.Right
        }

        return sum
    }

    private fun Map<Point, Char>.candidates(start: Point, distance: Int): Set<Point> {
        var pos = start.move(distance, Direction.Right)
        var candidates = mutableSetOf<Point>()
        while (start.x < pos.x) {
            if (pos in this && this[pos] == '#') {
                candidates.add(pos)
            }

            pos += Direction.DownLeft
        }
        return candidates
    }

    private fun Map<Point, Char>.traverse(start: Point): Long {
        var sum = 0L
        var pos = start
        while (pos in this) {
            if (this[pos] == '#') {
                var innerPos = pos + Direction.DownRight
                while (innerPos in this) {
                    if (
                        this[innerPos] == '#'
                        && this[Point(x = pos.x, y = innerPos.y)] == '#'
                        && this[Point(x = innerPos.x, y = pos.y)] == '#'
                    ) {
                        sum++
                    }
                    innerPos += Direction.DownRight
                }
            }
            pos += Direction.Right
        }

        return sum
    }
}


fun main() = aoc2026day3.run()
