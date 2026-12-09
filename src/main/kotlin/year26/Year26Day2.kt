package year26

import core.Day
import core.InputConverter.Companion.trimming

class Year26Day2 : Day<String>(::trimming) {

    companion object {
        private const val WAYPOINTS = "roygbv"
    }

    override fun part1(input: String): Int {
        var distance = 0
        var currentIndex = 0
        for (c in input) {
            val nextIndex = WAYPOINTS.indexOf(c)
            distance += getWaypointDistance(currentIndex, nextIndex)
            currentIndex = nextIndex
        }

        return distance
    }

    override fun part2(input: String): Int {
        var distance = 0
        var currentIndex = 0

        val waypointCounts = IntArray(WAYPOINTS.length) {
            input.count { c -> c == WAYPOINTS[it] }
        }

        var processedWaypoints = waypointCounts.indices.filter { waypointCounts[it] == 0 }
            .map { WAYPOINTS[it] }
            .joinToString("")

        while (processedWaypoints.length < WAYPOINTS.length) {
            distance += WAYPOINTS.length * waypointCounts[currentIndex]
            processedWaypoints += WAYPOINTS[currentIndex]

            if (processedWaypoints.length < WAYPOINTS.length) {
                var nextIndex = (currentIndex - 1).takeUnless { it < 0 } ?: (WAYPOINTS.length - 1)
                while (waypointCounts[nextIndex] == 0) {
                    nextIndex--
                }

                distance += getWaypointDistance(currentIndex, nextIndex)
                waypointCounts[nextIndex]--
                currentIndex = nextIndex
            }
        }

        return distance
    }

    private fun getWaypointDistance(startIndex: Int, endIndex: Int): Int = if (endIndex > startIndex) {
        endIndex - startIndex
    } else {
        WAYPOINTS.length + endIndex - startIndex
    }
}
