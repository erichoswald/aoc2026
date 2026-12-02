package aoc2026.lib

import aoc2026.lib.Part.*
import kotlin.io.path.*
import kotlin.time.measureTimedValue

interface Day<INPUT, OUTPUT> {
    val day: Int

    fun parse(text: String): INPUT =
        parse(text.split('\n'))

    fun parse(lines: List<String>): INPUT

    fun part1(input: INPUT): OUTPUT =
        TODO("Part 1 not implemented yet")

    fun part2(input: INPUT): OUTPUT =
        TODO("Part 2 not implemented yet")

    fun readInput(name: String): INPUT =
        parse(readLines(name))

    fun readLines(name: String): List<String> =
        Path(String.format("src/main/resources/%02d/%s", day, name))
            .takeIf { it.exists() }
            ?.readLines()
            ?: emptyList()

    fun check(input: INPUT, part: Part, expected: OUTPUT) {
        val result = solve(input, part)
        if (result != expected) {
            println("Test ${part.n}: expected $expected but got $result")
        }
    }

    fun run(input: INPUT, part: Part) {
        val (result, elapsed) = measureTimedValue { solve(input, part) }
        println("Part ${part.n}: $result ($elapsed)")
    }

    fun solve(input: INPUT, part: Part): OUTPUT =
        when (part) {
            ONE -> part1(input)
            TWO -> part2(input)
        }
}
