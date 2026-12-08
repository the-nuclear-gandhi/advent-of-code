package year26

import core.DayTest

private const val TEST_INPUT = """
    57
    57
    55
    57
    76
    78
    57
    45
    43
    78
    43
    76
    43
    78
    57
    45
    57
    76
    43
    43
    76
""".trimIndent()

class Year26Day1Test : DayTest<List<Int>, Int, Int>(
    Year26Day1::class.java,
    listOf(
        TEST_INPUT to 186276
    ),
    listOf(
        TEST_INPUT to 193050
    )
)
