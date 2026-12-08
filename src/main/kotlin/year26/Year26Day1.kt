package year26

import core.Day
import core.InputConverter.Companion.toInts

class Year26Day1 : Day<List<Int>>(::toInts) {

    override fun part1(input: List<Int>): Int = solve(input) { it.takeLast(3) }

    override fun part2(input: List<Int>): Int = solve(input) { it.take(3) }

    private fun solve(
        input: List<Int>,
        sliceFunction: (List<Map.Entry<Int, List<Int>>>) -> List<Map.Entry<Int, List<Int>>>
    ): Int =
        input.groupBy { it }.entries
            .sortedBy { it.value.size }
            .let { sliceFunction(it) }
            .map { it.key }
            .reduce { acc, i -> acc * i }
}
