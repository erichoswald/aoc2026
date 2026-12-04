package aoc2026

import aoc2026.lib.Day
import aoc2026.lib.Filename
import aoc2026.lib.Part

object Day04 : Day<List<Day04.Barcode>, Int> {
    typealias Barcode = List<Color?>

    const val UNDETERMINED_COLOR_CODE = '?'

    enum class Color {
        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE,
        VIOLET,
        ;

        open fun code(): Char =
            name.lowercase().first()

        companion object {
            fun of(char: Char): Color? =
                when (char) {
                    UNDETERMINED_COLOR_CODE -> null
                    else -> Color.entries["roygbv".indexOf(char)]
                }
        }
    }

    override val day = 4

    override fun parse(lines: List<String>): List<Barcode> =
        lines.map { line -> line.map(Color::of) }

    override fun part1(input: List<Barcode>): Int =
        input.sumOf(::findShortestInstructionLength)

    override fun part2(input: List<Barcode>): Int =
        findShortestInstructionLength(concat(input))

    fun concat(input: List<Barcode>): Barcode =
        input.fold(mutableListOf()) { list, current -> list.also { it.addAll(current) } }

    fun findShortestInstructionLength(barcode: Barcode): Int {
        outer@ for (length in 1..barcode.size) {
            // If `length` is the shortest list of instructions, all colors in range `0 until length` must repeat
            // until the end of the barcode. Try to find a counterexample.
            for (index in 0 until length) {
                var color = barcode[index]
                for (probe in length + index until barcode.size step length) {
                    val probeColor = barcode[probe]
                    if (color != null && probeColor != null && color != probeColor) {
                        // Found an incompatible pair of colors, hypothesis falsified.
                        continue@outer
                    } else {
                        // The first defined color is relevant for all the remaining colors.
                        color = color ?: probeColor
                    }
                }
            }
            return length
        }
        return barcode.size
    }
}

fun main() {
    with(Day04) {
        val sample1 = readInput(Filename.sample(1))
        check(sample1, Part.ONE, 16)

        val input = readInput(Filename.input())
        run(input, Part.ONE)

        val sample2 = readInput(Filename.sample(2))
        check(sample2, Part.TWO, 16)
        run(input, Part.TWO)
    }
}
