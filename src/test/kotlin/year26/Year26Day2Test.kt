package year26

import core.DayTest

class Year26Day2Test : DayTest<String, Int, Int>(
    Year26Day2::class.java,
    listOf(
        "obbvb" to 16,
        "roygbv" to 11,
        "vbgyor" to 30,
        "vvvvvv" to 35
    ),
    listOf(
        "rybryb" to 32,
        "vrvbvg" to 33,
        "groovyyoyo" to 55,
        "roygbvroygbvroygbv" to 103
    )
)
