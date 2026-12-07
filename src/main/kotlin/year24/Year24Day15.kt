package year24

import core.Day
import core.InputConverter.Companion.toLineBlocks
import shared.Direction
import shared.Direction.*
import shared.LineBlock
import shared.Point
import shared.PointRange

class Year24Day15 : Day<List<LineBlock>>(::toLineBlocks) {

    override fun part1(input: List<LineBlock>): Int = input.let { [initialMap, instructions] ->
        val map = initialMap.map { it.toCharArray() }.toTypedArray()

        var robotPosition = findRobotPosition(map)

        instructions.flatMap { it.toList() }
            .map(Direction::of)
            .forEach { direction ->
                val nextPosition = robotPosition.nextInDirection(direction)

                val targetPoints = when (map[nextPosition.x][nextPosition.y]) {
                    '.' -> PointRange(nextPosition, robotPosition)
                    'O' -> findEndPoint(map, robotPosition, direction)?.let {
                        PointRange(it, robotPosition)
                    }

                    else -> null
                }

                targetPoints?.let {
                    val _ = it.values.zipWithNext { [previousX, previousY], [nextX, nextY] ->
                        map[previousX][previousY] = map[nextX][nextY]
                        map[nextX][nextY] = '.'
                    }

                    robotPosition = nextPosition
                }
            }


        map.flatMapIndexed { x, array ->
            array.mapIndexed { y, c -> Point(x, y).takeIf { c == 'O' } }.filterNotNull()
        }.sumOf { (x, y) -> x * 100 + y }
    }

    private fun findRobotPosition(map: Array<CharArray>): Point = map.flatMapIndexed { x, array ->
        array.mapIndexed { y, c -> Point(x, y).takeIf { c == '@' } }.filterNotNull()
    }.first()

    private fun findEndPoint(map: Array<CharArray>, start: Point, direction: Direction): Point? {
        var endPoint = start
        while (map[endPoint.x][endPoint.y] != '.' && map[endPoint.x][endPoint.y] != '#') {
            endPoint = endPoint.nextInDirection(direction)
        }

        return endPoint.takeIf { (x, y) -> map[x][y] == '.' }
    }

    override fun part2(input: List<LineBlock>): Int = input.let { [initialMap, instructions] ->
        var map = convertMap(initialMap)
        var robotPosition = findRobotPosition(map)

        instructions.flatMap { it.toList() }
            .map(Direction::of)
            .forEach { direction ->
                val nextPosition = robotPosition.nextInDirection(direction)
                val targetPoints = when (map[nextPosition.x][nextPosition.y]) {
                    '.' -> PointRange(nextPosition, robotPosition)

                    '[', ']' -> when (direction) {
                        LEFT, RIGHT -> findEndPoint(map, robotPosition, direction)?.let {
                            PointRange(it, robotPosition)
                        }

                        UP, DOWN -> {
                            map = moveBoxes(map, nextPosition, direction)
                            PointRange(nextPosition, robotPosition).takeIf { map[nextPosition.x][nextPosition.y] == '.' }
                        }
                    }

                    else -> null
                }

                targetPoints?.let {
                    val _ = it.values.zipWithNext { [originX, originY], [destinationX, destinationY] ->
                        map[originX][originY] = map[destinationX][destinationY]
                        map[destinationX][destinationY] = '.'
                    }

                    robotPosition = nextPosition
                }
            }

        map.flatMapIndexed { x, array ->
            array.mapIndexed { y, c -> Point(x, y).takeIf { c == '[' } }.filterNotNull()
        }.sumOf { (x, y) -> x * 100 + y }
    }

    private fun convertMap(initialMap: List<String>): Array<CharArray> = initialMap.map { s ->
        s.map {
            when (it) {
                'O' -> "[]"
                '@' -> "@."
                else -> "$it$it"
            }
        }
            .joinToString("")
            .toCharArray()
    }.toTypedArray()

    private fun moveBoxes(map: Array<CharArray>, boxPosition: Point, direction: Direction): Array<CharArray> {
        val boxPositionPair = if (map[boxPosition.x][boxPosition.y] == '[') {
            boxPosition to boxPosition.copy(y = boxPosition.y + 1)
        } else {
            boxPosition.copy(y = boxPosition.y - 1) to boxPosition
        }

        return if (isMovable(map, boxPositionPair, direction)) {
            moveBox(map, boxPositionPair, direction)
        } else {
            map
        }
    }

    private fun moveBox(
        map: Array<CharArray>,
        boxPosition: Pair<Point, Point>,
        direction: Direction
    ): Array<CharArray> {
        var updatedMap = map
        val nextPositions = boxPosition.toList().map { it.nextInDirection(direction) }
        nextPositions.forEach {
            updatedMap = when (updatedMap[it.x][it.y]) {
                '[' -> moveBox(map, it to it.copy(y = it.y + 1), direction)
                ']' -> moveBox(map, it.copy(y = it.y - 1) to it, direction)
                else -> updatedMap
            }
        }

        if (nextPositions.all { (x, y) -> updatedMap[x][y] == '.' }) {
            listOf(nextPositions[0] to boxPosition.first, nextPositions[1] to boxPosition.second).forEach { [origin, destination] ->
                updatedMap[origin.x][origin.y] = updatedMap[destination.x][destination.y]
                updatedMap[destination.x][destination.y] = '.'
            }
        }

        return updatedMap
    }

    private fun isMovable(map: Array<CharArray>, boxPosition: Pair<Point, Point>, direction: Direction): Boolean =
        boxPosition.toList().map { it.nextInDirection(direction) }
            .map {
                when (map[it.x][it.y]) {
                    '#' -> false
                    '[' -> isMovable(map, it to it.copy(y = it.y + 1), direction)
                    ']' -> isMovable(map, it.copy(y = it.y - 1) to it, direction)
                    else -> true
                }
            }
            .reduce { acc, b -> acc && b }
}
