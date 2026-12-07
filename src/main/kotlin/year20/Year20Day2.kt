package year20

import core.Day
import core.InputConverter.Companion.toLines
import shared.toIntList

class Year20Day2 : Day<List<String>>(::toLines) {

    override fun part1(input: List<String>): Int = input.map { PasswordPolicy.fromString(it) }
        .count { (times, letter, password) -> password.count { c -> c == letter } in times }

    override fun part2(input: List<String>): Int = input.map { PasswordPolicy.fromString(it) }
        .count { (times, letter, password) ->
            "${password[times.first - 1]}${password[times.last - 1]}".count { c -> c == letter } == 1
        }

    private data class PasswordPolicy(val times: IntRange, val letter: Char, val password: String) {
        companion object {
            fun fromString(s: String): PasswordPolicy = s.split(" ")
                .let { [entries, letter, password] ->
                    val times = entries.toIntList("-")
                    PasswordPolicy(times[0]..times.last(), letter[0], password)
                }
        }
    }
}
