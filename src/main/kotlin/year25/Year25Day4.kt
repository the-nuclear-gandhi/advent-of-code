package year25

import core.Day
import core.InputConverter.Companion.toLines
import shared.Point

class Year25Day4 : Day<List<String>>(::toLines) {

    override fun part1(input: List<String>): Int =
        input.flatMapIndexed { index, s -> s.indices.map { Point(index, it) } }
            .count { input[it.x][it.y] == '@' && isMovable(it, input) }

    override fun part2(input: List<String>): Int =
        input.flatMapIndexed { index, s -> s.indices.map { Point(index, it) } }
            .run {
                val map = input.toMutableList()
                var sum = 0

                do {
                    val movablePoints = this.filter { map[it.x][it.y] == '@' && isMovable(it, map) }
                        .apply {
                            sum += this.size
                            this.forEach { (x, y) -> map[x] = map[x].replaceRange(y, y + 1, "x") }
                        }
                } while (movablePoints.isNotEmpty())

                sum
            }

    private fun isMovable(point: Point, map: List<String>) = point.neighbours(true)
        .filter { (x, y) -> x in map.indices && y in map[x].indices }
        .count { (x, y) -> map[x][y] == '@' } < 4
}
