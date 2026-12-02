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
            val COUNT = entries.size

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
                    val distance = (Color.COUNT - 1 + to.ordinal - from.ordinal) % Color.COUNT + 1
                    yield((from to to) to distance)
                }
            }
        }.toMap()

    private val furthestMovesDescendingByColor: Map<Color, List<Color>> =
        Color.entries.associateWith { from ->
            Color.entries.sortedByDescending { to -> distance(from, to) }
        }

    override fun parse(lines: List<String>): Program =
        lines.first().map(Color::of)

    override fun part1(input: Program): Int =
        (listOf(Color.RED) + input)
            .zipWithNext<Color, Int>(::distance)
            .sum()

    override fun part2(input: Program): Int =
        maximizedDistance(Color.RED, countsByColor(input))

    fun distance(from: Color, to: Color): Int =
        distanceByMove.getValue(from to to)

    fun furthestMovesDescendingByColor(from: Color): List<Color> =
        furthestMovesDescendingByColor.getValue(from)

    fun countsByColor(program: Program): Map<Color, Int> =
        program.fold(mutableMapOf<Color, Int>()) { counts, color ->
            counts.apply {
                counts.compute(color) { _, count -> (count ?: 0) + 1 }
            }
        }.toMap()

    fun maximizedDistance(from: Color, remainingSpans: Map<Color, Int>): Int =
        furthestMovesDescendingByColor(from)
            .firstOrNull(remainingSpans::containsKey)
            ?.let { to ->
                val spanDistance = (remainingSpans.getValue(to) - 1) * distance(to, to)
                distance(from, to) + spanDistance + maximizedDistance(to, remainingSpans - to)
            }
            ?: 0
}

fun main() {
    with(Day02) {
        check(parse("obbvb"), Part.ONE, 16)
        check(parse("roygbv"), Part.ONE, 11)
        check(parse("vbgyor"), Part.ONE, 30)
        check(parse("vvvvvv"), Part.ONE, 35)

        val input = readInput(Filename.INPUT_TXT)
        run(input, Part.ONE)

        check(parse("rybryb"), Part.TWO, 32)
        check(parse("vrvbvg"), Part.TWO, 33)
        check(parse("groovyyoyo"), Part.TWO, 55)
        check(parse("roygbvroygbvroygbv"), Part.TWO, 103)

        run(input, Part.TWO)
    }
}
