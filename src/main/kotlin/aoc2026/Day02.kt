package aoc2026

import aoc2026.lib.*

object Day02 : Day<Day02.Program, Int> {
    enum class Color {
        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE,
        VIOLET,
        ;

        fun code(): Char =
            name.lowercase().first()

        companion object {
            fun of(char: Char): Color =
                Color.entries["roygbv".indexOf(char)]
        }
    }

    typealias Program = List<Color>
    typealias Move = Pair<Color, Color>

    override val day: Int = 2

    private val distanceByMove: Map<Move, Int> =
        sequence {
            for (from in Color.entries) {
                for (to in Color.entries) {
                    val distance = (5 + to.ordinal - from.ordinal) % 6 + 1
                    yield((from to to) to distance)
                }
            }
        }.toMap()

    override fun parse(lines: List<String>): Program =
        lines.first().map(Color::of)

    override fun part1(input: Program): Int =
        (listOf(Color.RED) + input)
            .zipWithNext<Color, Int>(::distance)
            .sum()

    fun distance(from: Color, to: Color): Int =
        distanceByMove.getValue(from to to)
}

fun main() {
    with(Day02) {
        check(parse("obbvb"), Part.ONE, 16)
        check(parse("roygbv"), Part.ONE, 11)
        check(parse("vbgyor"), Part.ONE, 30)
        check(parse("vvvvvv"), Part.ONE, 35)

        val input = readInput(Filename.INPUT_TXT)
        run(input, Part.ONE)
    }
}
